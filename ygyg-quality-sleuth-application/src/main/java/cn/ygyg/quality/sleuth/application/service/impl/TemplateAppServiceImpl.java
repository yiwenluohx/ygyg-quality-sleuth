package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.cmd.ScTemplateCreateOrEditCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ScTemplateNodeCreateCmd;
import cn.ygyg.quality.sleuth.application.service.api.TemplateAppService;
import cn.ygyg.quality.sleuth.common.enums.TemplateNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.TemplateNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.TemplateStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplate;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateCategoryRel;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateNode;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.IndustryTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.TemplateDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndustryTemplateQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanTemplateQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckTemplateCategoryRelService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckTemplateNodeService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckTemplateService;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 13:42
 * @menu
 */
@Service
public class TemplateAppServiceImpl implements TemplateAppService {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(TemplateAppServiceImpl.class);

    @Resource
    private SleuthCheckTemplateService templateService;

    @Resource
    private SleuthCheckTemplateCategoryRelService relService;

    @Resource
    private SleuthCheckTemplateNodeService templateNodeService;

    @Resource
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createOrEdit(ScTemplateCreateOrEditCmd cmd, TemplateStateEnum state) {
        // 验证参数 # 验证节点中的 名称、等级、类型、名称是否重复
        this.nodeCheckCmd(cmd.getNodes());
        // 验证模明名称不能重复
        this.templateNameCheck(cmd.getTemplateName(), cmd.getTemplateId());
        // 构件模板内容
        SleuthCheckTemplate sct = this.buildTemplate(cmd, state);
        if (cmd.isCreate() && this.templateService.insert(sct) == null) {
            throw new ServiceException("创建失败", Level.INFO);
        }
        if (!cmd.isCreate() && this.templateService.updateNotDel(sct) == 0) {
            throw new ServiceException("模板已被更新, 请返回列表页面", Level.INFO);
        }
        Long tid = sct.getTemplateId();
        // 处理类目关联关系
        this.categoryRealAdd(cmd.getCategoryUniqueCodes(), tid);
        // 查询原来节点
        SleuthCheckTemplateNode findNode = new SleuthCheckTemplateNode();
        findNode.setTemplateId(tid);
        findNode.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckTemplateNode> oldNodes = this.templateNodeService.selectList(findNode);
        // 转换成map
        Map<String, SleuthCheckTemplateNode> oldNodeMap = oldNodes.stream().collect(Collectors.toMap(k -> k.getTemplateNodeId() + "@" + k.getNodeLevel(), v -> v));

        // 需要更新的node
        List<SleuthCheckTemplateNode> updateNodes = Lists.newArrayList();
        List<SleuthCheckTemplateNode> insertNodes = Lists.newArrayList();
        // 递归处理
        this.handlerNodes(cmd.getNodes(), tid, 0L, oldNodeMap, updateNodes, insertNodes);

        // 删除、修改、新增
        if (!oldNodeMap.isEmpty()) {
            List<SleuthCheckTemplateNode> delNodes = oldNodeMap.values().stream().map(node -> {
                SleuthCheckTemplateNode del = new SleuthCheckTemplateNode();
                del.setTemplateNodeId(node.getTemplateNodeId());
                del.setDeleteFlag(YesOrNo._1.getCode());
                del.setUpdateByUserId(LocalContext.getUserId());
                del.setUpdateByEnterpriseId(LocalContext.getEid());
                return del;
            }).collect(Collectors.toList());
            this.templateNodeService.updateList(delNodes);
        }
        if (!updateNodes.isEmpty()) {
            this.templateNodeService.updateList(updateNodes);
        }
        if (!insertNodes.isEmpty()) {
            this.templateNodeService.insertList(insertNodes);
        }
        return tid;
    }

    /**
     * 模板名称检查
     *
     * @param name 名字
     * @param tid  tid
     */
    private void templateNameCheck(String name, Long tid) {
        SleuthCheckTemplate entity = new SleuthCheckTemplate();
        entity.setTemplateName(name);
        entity.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckTemplate> sctList = this.templateService.selectList(entity);
        Optional<SleuthCheckTemplate> first = sctList.stream().filter(f -> !f.getTemplateId().equals(tid)).findFirst();
        if (first.isPresent()) {
            throw new ServiceException("模板名称[" + name + "]已经存在，请更换其他名称", Level.INFO);
        }
    }


    /**
     * 处理节点
     *
     * @param nodeList    节点
     * @param oldNodeMap  旧节点图
     * @param updateNodes 更新节点
     * @param insertNodes 插入节点
     */
    private void handlerNodes(List<ScTemplateNodeCreateCmd> nodeList, Long tid, Long parentNodeId, Map<String, SleuthCheckTemplateNode> oldNodeMap,
                              List<SleuthCheckTemplateNode> updateNodes, List<SleuthCheckTemplateNode> insertNodes) {
        if (CollectionUtils.isEmpty(nodeList)) {
            return;
        }
        int index = 0;
        for (ScTemplateNodeCreateCmd node : nodeList) {
            SleuthCheckTemplateNode entity = new SleuthCheckTemplateNode();
            entity.setUpdateByUserId(LocalContext.getUserId());
            entity.setUpdateByEnterpriseId(LocalContext.getEid());
            entity.setSortNo(index);
            entity.setParentNodeId(parentNodeId);
            // 如果不为空，则代表存在
            if (oldNodeMap.remove(node.getTemplateNodeId() + "@" + node.getNodeLevel()) != null) {
                entity.setTemplateNodeId(node.getTemplateNodeId());
                entity.setTemplateNodeName(node.getTemplateNodeName());
                updateNodes.add(entity);
            } else { // 新增
                BeanMapperUtils.copyProperties(node, entity);
                entity.setTemplateNodeId(this.snowflakeHandler.nextId());
                entity.setCreateByUserId(LocalContext.getUserId());
                entity.setCreateByEnterpriseId(LocalContext.getEid());
                entity.setDeleteFlag(YesOrNo._0.getCode());
                entity.setTemplateId(tid);
                entity.setNodeType(entity.getNodeType() == null ? 0 : entity.getNodeType());
                insertNodes.add(entity);
            }
            // 递归调用
            this.handlerNodes(node.getChildren(), tid, entity.getTemplateNodeId(), oldNodeMap, updateNodes, insertNodes);
            // 排序加一
            index++;
        }
    }

    /**
     * 增加类目
     *
     * @param categoryUniqueCodes 类目唯一编码集合
     * @param tid                 模板ID
     */
    private void categoryRealAdd(List<String> categoryUniqueCodes, Long tid) {
        if (CollectionUtils.isEmpty(categoryUniqueCodes)) {
            return;
        }
        // 删除
        this.categoryRealDel(tid);
        List<SleuthCheckTemplateCategoryRel> addList = categoryUniqueCodes.stream().map(c -> {
            SleuthCheckTemplateCategoryRel entity = new SleuthCheckTemplateCategoryRel();
            entity.setTemplateCategoryRelId(this.snowflakeHandler.nextId());
            entity.setTemplateId(tid);
            entity.setCategoryUniqueCode(c);
            entity.setDeleteFlag(YesOrNo._0.getCode());
            entity.setCreateByUserId(LocalContext.getUserId());
            entity.setCreateByEnterpriseId(LocalContext.getEid());
            entity.setUpdateByUserId(LocalContext.getUserId());
            entity.setUpdateByEnterpriseId(LocalContext.getEid());
            entity.setDeleteFlag(YesOrNo._0.getCode());
            return entity;
        }).collect(Collectors.toList());

        // 新增
        this.relService.insertList(addList);
    }

    /**
     * 类目关联删除
     *
     * @param tid tid
     */
    private void categoryRealDel(Long tid) {
        // 获取所有类目关联
        SleuthCheckTemplateCategoryRel entity = new SleuthCheckTemplateCategoryRel();
        entity.setTemplateId(tid);
        entity.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckTemplateCategoryRel> delList = this.relService.selectList(entity);
        if (CollectionUtils.isEmpty(delList)) {
            return;
        }
        List<SleuthCheckTemplateCategoryRel> updates = delList.stream().map(d -> {
            SleuthCheckTemplateCategoryRel update = new SleuthCheckTemplateCategoryRel();
            update.setTemplateCategoryRelId(d.getTemplateCategoryRelId());
            update.setDeleteFlag(YesOrNo._1.getCode());
            update.setUpdateByUserId(LocalContext.getUserId());
            update.setUpdateByEnterpriseId(LocalContext.getEid());
            return update;
        }).collect(Collectors.toList());
        // 批量更新删除
        this.relService.updateList(updates);
    }

    /**
     * 构建模板内容
     *
     * @param cmd cmd
     * @return {@link SleuthCheckTemplate}
     */
    private SleuthCheckTemplate buildTemplate(ScTemplateCreateOrEditCmd cmd, TemplateStateEnum state) {
        SleuthCheckTemplate sct = BeanMapperUtils.copyProperties(cmd, SleuthCheckTemplate.class);
        // 判断是否是创建
        if (cmd.isCreate()) {
            sct.setTemplateId(snowflakeHandler.nextId());
            sct.setCreateByUserId(LocalContext.getUserId());
            sct.setCreateByEnterpriseId(LocalContext.getEid());
        }
        sct.setState(state.getState());
        sct.setUpdateByUserId(LocalContext.getUserId());
        sct.setUpdateByEnterpriseId(LocalContext.getEid());
        return sct;
    }

    /**
     * 验证节点中的
     * - 验证节点中的 名称、等级、类型、名称是否重复
     *
     * @param nodes 节点
     */
    private void nodeCheckCmd(List<ScTemplateNodeCreateCmd> nodes) {
        if (CollectionUtils.isEmpty(nodes)) {
            return;
        }
        Set<String> names = Sets.newHashSet();
        nodes.forEach(n -> {
            if (StringUtils.isBlank(n.getTemplateNodeName())) {
                throw new ServiceException("节点名称存在为空", Level.INFO);
            }
            if (!names.add(n.getTemplateNodeName())) {
                throw new ServiceException("节点名称存在重复", Level.INFO);
            }
            if (n.getNodeLevel() == null || !TemplateNodeLevelEnum.allLevel.get().contains(n.getNodeLevel())) {
                throw new ServiceException("节点等级为空或未识别的等级", Level.INFO);
            }
            if (TemplateNodeLevelEnum.LEVEL_1.getLevel() == n.getNodeLevel()
                    && (n.getNodeLevel() == null || !TemplateNodeTypeEnum.allType.get().contains(n.getNodeType()))) {
                throw new ServiceException("节点类型为空或未识别的类型", Level.INFO);
            }
            if (!n.getTemplateNodeName().matches("[a-zA-Z0-9_\u4e00-\u9fa5]+$")) {
                throw new ServiceException("名称格式：汉字，字母，数字，下划线", Level.INFO);
            }
            if (!CollectionUtils.isEmpty(n.getChildren())) {
                this.nodeCheckCmd(n.getChildren());
            }
        });
    }

    @Override
    public Page<IndustryTemplateQueryBo> queryTempWithPage(IndustryTemplateQueryCmd cmd) {
        Page<IndustryTemplateQueryBo> queryBos = templateService.queryTempWithPage(cmd);
        if (!queryBos.isEmpty()) {
            List<Long> tempIds = queryBos.getResult().stream().map(IndustryTemplateQueryBo::getTemplateId).collect(Collectors.toList());
            //根据模板tempIds集合查询类目唯一code
            List<SleuthCheckTemplateCategoryRel> categroyRels = relService.getCategroyRelByTemplateIds(tempIds);
            if (CollectionUtils.isEmpty(categroyRels)) return queryBos;
            //通过类目codes获取类目名称
            List<CategoryBaseBo> categoryBaseBos = this.getCategoryBase(categroyRels);
            queryBos.getResult().forEach(k -> {
                k.setStateText(TemplateStateEnum.PUSH.getState() == k.getState().intValue() ? "已生效" : "待生效");
                List<SleuthCheckTemplateCategoryRel> categoryRels = categroyRels.stream().filter(j -> j.getTemplateId().equals(k.getTemplateId())).collect(Collectors.toList());
                if (!CollectionUtils.isEmpty(categoryRels)) {
                    List<String> uniqueCodeList = categoryRels.stream().map(SleuthCheckTemplateCategoryRel::getCategoryUniqueCode).collect(Collectors.toList());
                    List<CategoryBaseBo> baseBos = categoryBaseBos.stream().filter(i -> uniqueCodeList.contains(i.getCategoryUniqueCode())).collect(Collectors.toList());
                    k.setCategoryNames(baseBos.stream().map(CategoryBaseBo::getCategoryName).collect(Collectors.joining(",")));
                }
            });
        }
        return queryBos;
    }

    @Override
    public TemplateDetailBo getTemplateDetail(Long templateId) {
        SleuthCheckTemplate template = templateService.selectById(templateId);
        if (template == null) throw new ServiceException("该质控模版不存在", Level.INFO);
        TemplateDetailBo detailBo = BeanMapperUtils.copyProperties(template, TemplateDetailBo.class);
        detailBo.setStateText(TemplateStateEnum.PUSH.getState() == template.getState().intValue() ? "已生效" : "待生效");
        //根据模板tempIds集合查询类目唯一code
        List<SleuthCheckTemplateCategoryRel> categroyRels = relService.getCategroyRelByTemplateIds(Lists.newArrayList(detailBo.getTemplateId()));
        if (!CollectionUtils.isEmpty(categroyRels)) {
            List<CategoryBaseBo> baseBos = this.getCategoryBase(categroyRels);
            detailBo.setCategoryUniqueCodes(baseBos.stream().map(CategoryBaseBo::getCategoryUniqueCode).collect(Collectors.toList()));
            detailBo.setCategoryNames(baseBos.stream().map(CategoryBaseBo::getCategoryName).collect(Collectors.toList()));
        }
        List<SleuthCheckTemplateNode> templateNodes = templateNodeService.getTemplateNodesByTemplateId(detailBo.getTemplateId());
        List<TemplateDetailBo.TemplateNode> nodes = this.getTemplateNo(templateNodes, TemplateNodeLevelEnum.LEVEL_0.getLevel(), 0L);
        detailBo.setNodes(nodes);
        return detailBo;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public void delete(Long templateId) {
        SleuthCheckTemplate template = templateService.selectById(templateId);
        if (template == null) throw new ServiceException("该质控模版不存在", Level.INFO);
        List<SleuthCheckTemplateNode> templateNodes = templateNodeService.getTemplateNodesByTemplateId(templateId);
        if (!CollectionUtils.isEmpty(templateNodes))
            templateNodeService.deleteLogicById(templateNodes.stream().map(SleuthCheckTemplateNode::getTemplateNodeId).collect(Collectors.toList()));
        List<SleuthCheckTemplateCategoryRel> templateCategoryRels = relService.getCategroyRelByTemplateIds(Lists.newArrayList(template.getTemplateId()));
        if (!CollectionUtils.isEmpty(templateCategoryRels))
            relService.deleteLogicById(templateCategoryRels.stream().map(SleuthCheckTemplateCategoryRel::getTemplateCategoryRelId).collect(Collectors.toList()));
        templateService.deleteLogicById(templateId);
    }

    @Override
    public List<PlanTemplateQueryBo> queryTemplateNoPage(PlanTemplateQueryCmd cmd, Integer limit) {
        cmd.setPageNum(YesOrNo._1.getCode());
        cmd.setPageSize(limit);
        IndustryTemplateQueryCmd queryCmd = BeanMapperUtils.copyProperties(cmd, IndustryTemplateQueryCmd.class);
        queryCmd.setState(YesOrNo._1.getCode());
        Page<IndustryTemplateQueryBo> queryBos = templateService.queryTempWithPage(queryCmd);
        List<PlanTemplateQueryBo> resQueryBos = Lists.newArrayList();
        if (queryBos.isEmpty()) return resQueryBos;
        return BeanMapperUtils.copyProperties(queryBos.getResult(), PlanTemplateQueryBo.class);
    }


    /**
     * 根据质控模版id集合获取相关联类目信息
     *
     * @param categroyRels
     * @return
     */
    private List<CategoryBaseBo> getCategoryBase(List<SleuthCheckTemplateCategoryRel> categroyRels) {
        List<String> unionCodes = categroyRels.stream().map(SleuthCheckTemplateCategoryRel::getCategoryUniqueCode).collect(Collectors.toList());
        //通过类目codes获取类目名称
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(unionCodes);
        return categoryBaseBos;
    }

    /**
     * 递归处理模板配置
     *
     * @param templateNodes
     * @param nodeLevel
     * @param parentNodeId
     * @return
     */
    private List<TemplateDetailBo.TemplateNode> getTemplateNo(List<SleuthCheckTemplateNode> templateNodes, int nodeLevel, Long parentNodeId) {
        List<TemplateDetailBo.TemplateNode> nodes = Lists.newArrayList();
        if (CollectionUtils.isEmpty(templateNodes)) return nodes;
        List<SleuthCheckTemplateNode> levelNodes = templateNodes.stream().filter(k -> parentNodeId.equals(k.getParentNodeId()) && nodeLevel == k.getNodeLevel().intValue())
                .sorted(Comparator.comparingInt(s -> s.getSortNo()))
                .collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(levelNodes)) {
            levelNodes.forEach(k -> {
                TemplateDetailBo.TemplateNode templateNode = BeanMapperUtils.copyProperties(k, TemplateDetailBo.TemplateNode.class);
                List<TemplateDetailBo.TemplateNode> templateNos = getTemplateNo(templateNodes, TemplateNodeLevelEnum.LEVEL_1.getLevel(), k.getTemplateNodeId());
                templateNode.setChildren(CollectionUtils.isEmpty(templateNos) ? Lists.newArrayList() : BeanMapperUtils.copyProperties(templateNos, TemplateDetailBo.TemplateNode.class));
                nodes.add(templateNode);
            });
        }
        return nodes;
    }
}
