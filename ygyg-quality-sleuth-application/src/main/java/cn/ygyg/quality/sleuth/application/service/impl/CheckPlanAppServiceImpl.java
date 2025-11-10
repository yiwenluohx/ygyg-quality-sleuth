package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.eventlocal.event.WarnConfigChangeEvent;
import cn.ygyg.quality.sleuth.application.handler.AuthHandler;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.SettingScopeModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckPlanAppService;
import cn.ygyg.quality.sleuth.application.service.api.PlanNodeSettingAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardItemInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckPlanCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

import static cn.ygyg.quality.sleuth.common.util.LambdaUtil.distinctByKey;


/**
 * 质检方案APP Service
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/29 15:24
 * @menu 质检方案APP Service
 */
@Service
public class CheckPlanAppServiceImpl implements CheckPlanAppService {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(CheckPlanAppServiceImpl.class);


    @Resource
    private SnowflakeHandler snowflakeHandler;

    @Resource
    private SleuthCheckPlanService planService;

    @Resource
    private SleuthPlatformStandardService standardService;

    @Resource
    private SleuthCheckPlanNodeSettingService planNodeSettingService;

    @Resource
    private PlanNodeSettingAppService planNodeSettingAppService;

    @Resource
    private SleuthCheckPlanNodeService planNodeService;

    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private SleuthPlatformStandardItemService platformStandardItemService;
    @Autowired
    private AuthHandler authHandler;
    @Autowired
    private SleuthCheckProjectService checkProjectService;
    @Resource
    private ApplicationEventPublisher applicationEventPublisher;
    @Autowired
    private SleuthPlatformStandardItemModifyLogService standardItemModifyLogService;

    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SleuthCheckPlan saveOrCommit(CheckPlanSaveOrCommitCmd cmd, boolean isCommit) {
        // 验证参数 # 验证节点中的 名称、等级、类型、名称是否重复
        this.checkNodsParam(cmd.getNodes(), Sets.newHashSet(), isCommit);
        // 获取所有方案版本，如果为空，则代表新创建的方案
        List<SleuthCheckPlan> allPlanList = this.findAllPlanList(cmd.getPlanUniqueCode());
        // 获取最大的版本号
        Optional<SleuthCheckPlan> maxPlan = allPlanList.stream().max(Comparator.comparingInt(SleuthCheckPlan::getDataVersion));
        // 判断是否存最大版本，如果不存在则证明，则证明需要创建新的方案
        boolean isCreatePlan = !maxPlan.isPresent();

        // 如果创建新方案，判断名称
        if (isCreatePlan) {
            // 验证名称重复
            this.checkRepeatName(cmd.getPlanName(), null);
        }

        // 非创建新的方案
        if (!isCreatePlan) {
            //验证当前方案是否有效，且是否存在已经待发布的版本
            this.checkPlanValid(allPlanList, null);
        }
        // 类目验证
        this.checkCategory(cmd.getCategoryUniqueCode());
        // 验证标准，是否有效
        SleuthPlatformStandard standard = this.standardCheckAndGet(cmd.getStandardUniqueCode());
        // 获取创建数据
        // 方案编码
        String planCode = isCreatePlan ? String.valueOf(this.snowflakeHandler.nextId()) : maxPlan.get().getPlanUniqueCode();
        // 数据版本号
        int dateVersion = isCreatePlan ? 1 : maxPlan.get().getDataVersion() + 1;
        // 构建方案参数
        SleuthCheckPlan plan = this.buildInsertSaveOrEditPlan(cmd, planCode, standard.getStandardName(), standard.getPlatformStandardUniqueCode(), dateVersion, isCommit);

        //如果是提交，且就版本不为空，进行更新上一个版本
        if (isCommit && maxPlan.isPresent()) {
            this.updatePrevVersionInvalid(maxPlan.get().getPlanId());
        }

        // 计算node节点
        List<SleuthCheckPlanNode> updateNodes = Lists.newArrayList();
        List<SleuthCheckPlanNode> insertNodes = Lists.newArrayList();
        this.handlerNodes(cmd.getNodes(), plan.getPlanId(), 0L, Maps.newHashMap(), updateNodes, insertNodes, true);
        //校验节点配置
        //verifySettingConfig(plan.getPlanId());
        // 更新节点
        if (!CollectionUtils.isEmpty(updateNodes)) {
            this.planNodeService.updateList(updateNodes);
        }
        // 新增节点
        if (!CollectionUtils.isEmpty(insertNodes)) {
            this.planNodeService.insertList(insertNodes);
        }

        // 处理setting scope
        this.handlerSettingScope(cmd.getNodes());

        // 如果是发布，则进行预警的删除事件发送
        if (isCommit) {
            this.applicationEventPublisher.publishEvent(new WarnConfigChangeEvent(this, plan.getPlanId(), plan.getPlanUniqueCode()));
        }
        // 添加主理人
        authHandler.addUserRoleOnDataByNonDirector(Long.valueOf(plan.getPlanUniqueCode()), LocalContext.getUserId(), LocalContext.getFunctionCode(), LocalContext.getUserId(), LocalContext.getEid());
        return plan;
    }

    /**
     * 方案提交的时候校验是否配置了
     * @param planId
     */
    private void verifySettingConfig(Long planId){
        Boolean flag = planNodeSettingService.settingListByPlanId(planId)
                .stream().anyMatch(x->x.getAchieveParty().compareTo(ProjectAchievePartyEnum.YGS.getCode())==0);
        if(!flag){
            throw new ServiceException("方案缺少供应商配置");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public SleuthCheckPlan editSaveOrCommit(CheckPlanEditSaveOrCommitCmd cmd, boolean isCommit) {
        // 验证参数 # 验证节点中的 名称、等级、类型、名称是否重复
        this.checkNodsParam(cmd.getNodes(), Sets.newHashSet(), isCommit);
        // 获取对应的方案
        SleuthCheckPlan plan = this.planService.selectById(cmd.getPlanId());
        if (plan == null) {
            throw new ServiceException("当前方案版本不存在", Level.INFO);
        }
        // 验证是否可以编辑
        if (!plan.getGlobalLock().equals(cmd.getGlobalLock())) {
            throw new ServiceException("当前方案版本已经更新，请求刷新页面", Level.INFO);
        }
        // 验证状态
        if (!plan.getState().equals(PlanStateEnum.PRE_VALID.getCode())) {
            throw new ServiceException("当前方案版本已经发布请忽再编辑", Level.INFO);
        }
        // 验证标准，是否有效
        SleuthPlatformStandard standard = this.standardCheckAndGet(cmd.getStandardUniqueCode());
        // 获取所有方案
        List<SleuthCheckPlan> allPlanList = this.findAllPlanList(plan.getPlanUniqueCode());
        // 获取除自己本身之外最大的版本
        Optional<SleuthCheckPlan> oldMaxPlan = allPlanList.stream().filter(f -> !f.getPlanId().equals(plan.getPlanId())).max(Comparator.comparingInt(SleuthCheckPlan::getDataVersion));

        // 如果没有旧的版本，则认为是第一个版本，可以允许进行名称和类目保存
        boolean onlyPreValid = !oldMaxPlan.isPresent();

        if (onlyPreValid) {
            this.checkRepeatName(cmd.getPlanName(), cmd.getPlanId());
        }
        // 传入的标准和原来标准不一样，则需要删除所有配置项
        if (!cmd.getStandardUniqueCode().equals(plan.getStandardUniqueCode())) {
            this.planNodeSettingService.deleteByPlanId(plan.getPlanId(), PlanNodeLevelEnum.LEVEL_2, LocalContext.getUserId(), LocalContext.getEid());
        }
        // 类目验证
        this.checkCategory(cmd.getCategoryUniqueCode());

        // 更新方案内容
        this.buildUpdateSaveOrEditPlan(cmd, standard.getStandardName(), standard.getPlatformStandardUniqueCode(), plan.getGlobalLock() + 1, isCommit, onlyPreValid);

        //如果是提交，且就版本不为空，进行更新上一个版本
        if (isCommit && oldMaxPlan.isPresent()) {
            this.updatePrevVersionInvalid(oldMaxPlan.get().getPlanId());
        }

        // 获取所有已经添加的节点
        SleuthCheckPlanNode nodeQuery = new SleuthCheckPlanNode();
        nodeQuery.setPlanId(plan.getPlanId());
        nodeQuery.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckPlanNode> oldNodes = this.planNodeService.selectList(nodeQuery);
        // 转换成map
        Map<String, SleuthCheckPlanNode> oldNodeMap = oldNodes.stream().collect(Collectors.toMap(k -> k.getPlanNodeId() + "@" + k.getNodeLevel(), v -> v));
        // 计算node节点
        List<SleuthCheckPlanNode> updateNodes = Lists.newArrayList();
        List<SleuthCheckPlanNode> insertNodes = Lists.newArrayList();
        this.handlerNodes(cmd.getNodes(), plan.getPlanId(), 0L, oldNodeMap, updateNodes, insertNodes, false);

        //校验节点配置
        //verifySettingConfig(cmd.getPlanId());
        // 删除节点
        if (!oldNodeMap.isEmpty()) {
            List<SleuthCheckPlanNode> delNodes = oldNodeMap.values().stream().map(node -> {
                SleuthCheckPlanNode del = new SleuthCheckPlanNode();
                del.setPlanNodeId(node.getPlanNodeId());
                del.setDeleteFlag(YesOrNo._1.getCode());
                del.setUpdateByUserId(LocalContext.getUserId());
                del.setUpdateByEnterpriseId(LocalContext.getEid());
                return del;
            }).collect(Collectors.toList());
            this.planNodeService.updateList(delNodes);
        }
        // 更新节点
        if (!CollectionUtils.isEmpty(updateNodes)) {
            this.planNodeService.updateList(updateNodes);
        }
        // 新增节点
        if (!CollectionUtils.isEmpty(insertNodes)) {
            this.planNodeService.insertList(insertNodes);
        }

        // 处理setting scope checkNodeType
        this.handlerSettingScope(cmd.getNodes());

        // 如果是发布，则进行预警的删除事件发送
        if (isCommit) {
            this.applicationEventPublisher.publishEvent(new WarnConfigChangeEvent(this, plan.getPlanId(), plan.getPlanUniqueCode()));
        }

        return plan;
    }

    /**
     * 处理更新setting scope
     * 该接口的入参，必须已经经过 {@link #handlerNodes(List, Long, Long, Map, List, List, boolean) handlerNodes} 处理过的
     * 否则将会报错
     *
     * @param nodes 节点列表
     */
    private void handlerSettingScope(List<CheckPlanNodeCmd> nodes) {
        if (CollectionUtils.isEmpty(nodes)) return;
        // 进行计算
        List<SettingScopeModel> settings = Lists.newArrayList();
        this.handlerSettingScope_1(nodes, settings);
        // 处理setting
        if (!settings.isEmpty()) {
            Map<Integer, List<Long>> settingMap = settings.stream().collect(Collectors.groupingBy(SettingScopeModel::getScope, Collectors.mapping(SettingScopeModel::getSettingId, Collectors.toList())));
            settingMap.forEach((k, v) -> {
                this.planNodeSettingService.updateLevel3nodeScope(v, k);
            });

            Map<Integer, List<Long>> settingTypeMap = settings.stream().collect(Collectors.groupingBy(SettingScopeModel::getCheckNodeType, Collectors.mapping(SettingScopeModel::getSettingId, Collectors.toList())));
            settingTypeMap.forEach((k, v) -> {
                this.planNodeSettingService.updateLevel3nodeType(v, k);
            });
            //update achieveParty
            Map<Integer, List<Long>> achievePartyMap = settings.stream()
                    .filter(x->x.getAchieveParty()!=null)
                    .collect(Collectors.groupingBy(SettingScopeModel::getAchieveParty, Collectors.mapping(SettingScopeModel::getSettingId, Collectors.toList())));
            achievePartyMap.forEach((k, v) -> this.planNodeSettingService.updateLevel3AchieveParty(v, k));

        }
    }

    /**
     * 禁止调用
     *
     * @param nodes    节点
     * @param settings 设置
     */
    private void handlerSettingScope_1(List<CheckPlanNodeCmd> nodes, List<SettingScopeModel> settings) {
        if (CollectionUtils.isEmpty(nodes)) return;
        // 进行计算
        for (CheckPlanNodeCmd node : nodes) {
            // 如果自己的不为空则使用自己的
            Integer sp = node.getScope();
            Integer checkNodeType = node.getCheckNodeType();
            Integer achieveParty = node.getAchieveParty();
            if (sp != null) {
                settings.add(new SettingScopeModel(sp, node.getPlanNodeSettingId(),checkNodeType,achieveParty));
                // 计算下一层的
                if (!CollectionUtils.isEmpty(node.getChildren())) {
                    for (CheckPlanNodeCmd n1 : node.getChildren()) {
                        n1.setScope(sp);
                        n1.setCheckNodeType(checkNodeType);
                        n1.setAchieveParty(achieveParty);
                    }
                }
            }



            this.handlerSettingScope_1(node.getChildren(), settings);
        }
    }

    /**
     * 检查类别
     *
     * @param categoryUniqueCode 一类独特代码
     */
    private void checkCategory(String categoryUniqueCode) {
        CategoryBaseBo category = this.goodsDataHandler.selectCategoryByUniqueCode(categoryUniqueCode);
        if (category == null || category.getCategoryLevel() != 4) {
            throw new ServiceException("当前类目无效", Level.INFO);
        }
    }

    /**
     * 处理节点
     *
     * @param nodeList    节点
     * @param oldNodeMap  旧节点图
     * @param updateNodes 更新节点
     * @param insertNodes 插入节点
     * @param isAdd       是否新增
     */
    private void handlerNodes(List<CheckPlanNodeCmd> nodeList, Long planId, Long parentNodeId,
                              Map<String, SleuthCheckPlanNode> oldNodeMap,
                              List<SleuthCheckPlanNode> updateNodes,
                              List<SleuthCheckPlanNode> insertNodes, boolean isAdd) {
        if (CollectionUtils.isEmpty(nodeList)) {
            return;
        }
        int index = 0;
        for (CheckPlanNodeCmd node : nodeList) {
            SleuthCheckPlanNode entity = new SleuthCheckPlanNode();
            entity.setSortNo(index);
            entity.setParentNodeId(parentNodeId);
            entity.setUpdateByUserId(LocalContext.getUserId());
            entity.setUpdateByEnterpriseId(LocalContext.getEid());
            // 如果不为空，则代表存在
            if (oldNodeMap.remove(node.getPlanNodeId() + "@" + node.getNodeLevel()) != null) {
                entity.setPlanNodeId(node.getPlanNodeId());
                entity.setPlanNodeName(node.getPlanNodeName());
                updateNodes.add(entity);
            } else { // 新增
                BeanMapperUtils.copyProperties(node, entity);
                entity.setPlanNodeId(this.snowflakeHandler.nextId());
                entity.setPlanId(planId);
                entity.setNodeType(entity.getNodeType() == null ? 0 : entity.getNodeType());
                entity.setCreateByUserId(LocalContext.getUserId());
                entity.setCreateByEnterpriseId(LocalContext.getEid());
                entity.setDeleteFlag(YesOrNo._0.getCode());
                insertNodes.add(entity);
            }
            // 调用setting进行设置(宋迪提供)
            if (node.getPlanNodeSettingId() != null && node.getPlanNodeSettingId() != 0) {
                SleuthCheckPlanNodeSetting setting = this.planNodeSettingAppService.addItemSetting(node.getPlanNodeSettingId(), isAdd, node.getPlanNodeName(), node.getNodeLevel(), planId, entity.getPlanNodeId());
                if (setting != null) {
                    node.setPlanNodeSettingId(setting.getPlanNodeSettingId());
                    node.setScope(setting.getNodeScope());
                    node.setCheckNodeType(setting.getCheckNodeType());
                }
            }
            // 递归调用
            this.handlerNodes(node.getChildren(), planId, entity.getPlanNodeId(), oldNodeMap, updateNodes, insertNodes, isAdd);
            // 排序加一
            index++;
        }
    }


    /**
     * 更新:版本无效
     *
     * @param planId 计划id
     */
    private void updatePrevVersionInvalid(Long planId) {
        SleuthCheckPlan update = new SleuthCheckPlan();
        update.setPlanId(planId);
        update.setLatestFlag(YesOrNo._0.getCode());
        update.setState(PlanStateEnum.INVALID.getCode());
        if (this.planService.update(update) != 1) {
            throw new ServiceException("更新旧版本数据异常", Level.INFO);
        }
    }

    /**
     * 建立保存或编辑计划
     *
     * @param cmd          cmd
     * @param standardName 标准名称
     * @param standardCode standardCode
     * @param isCommit     是提交
     * @param globalLock   全局锁
     * @return {@link SleuthCheckPlan}
     */
    private SleuthCheckPlan buildUpdateSaveOrEditPlan(CheckPlanEditSaveOrCommitCmd cmd, String standardName, String standardCode, int globalLock, boolean isCommit, boolean onlyPreValid) {
        SleuthCheckPlan plan = BeanMapperUtils.copyProperties(cmd, SleuthCheckPlan.class);
        plan.setStandardName(standardName);
        plan.setStandardUniqueCode(standardCode);
        plan.setStandardId(cmd.getStandardId());
        plan.setGlobalLock(globalLock);

        // 将名称和类目置空
        if (!onlyPreValid) {
            plan.setPlanName(null);
            plan.setPlanUniqueCode(null);
        }

        if (isCommit) {
            plan.setPublishTime(new Date());
            plan.setLatestFlag(YesOrNo._1.getCode());
            plan.setState(PlanStateEnum.VALID.getCode());
        }
        plan.setTemplateId(cmd.getTemplateId() == null ? 0 : cmd.getTemplateId());
        plan.setUpdateByUserId(LocalContext.getUserId());
        plan.setUpdateByEnterpriseId(LocalContext.getEid());
        // 方案数据更新
        this.planService.update(plan);
        return plan;
    }

    /**
     * 建立保存或编辑计划
     *
     * @param cmd          cmd
     * @param planCode     计划代码
     * @param standardName 标准名称
     * @param isCommit     是提交
     * @param standardCode 标准代码
     * @param dateVersion  版本日期
     * @return {@link SleuthCheckPlan}
     */
    private SleuthCheckPlan buildInsertSaveOrEditPlan(CheckPlanSaveOrCommitCmd cmd, String planCode, String standardName, String standardCode, int dateVersion, boolean isCommit) {
        SleuthCheckPlan plan = BeanMapperUtils.copyProperties(cmd, SleuthCheckPlan.class);
        plan.setPlanUniqueCode(planCode);
        plan.setStandardName(standardName);
        plan.setStandardUniqueCode(standardCode);
        plan.setPlanId(this.snowflakeHandler.nextId());
        if (isCommit) {
            plan.setPublishTime(new Date());
            plan.setState(PlanStateEnum.VALID.getCode());
        } else {
            plan.setState(PlanStateEnum.PRE_VALID.getCode());
        }
        plan.setLatestFlag(YesOrNo._1.getCode());
        plan.setDataVersion(dateVersion);
        plan.setGlobalLock(0);
        // 用户和企业
        plan.setCreateByUserId(LocalContext.getUserId());
        plan.setCreateByEnterpriseId(LocalContext.getEid());
        plan.setUpdateByUserId(LocalContext.getUserId());
        plan.setUpdateByEnterpriseId(LocalContext.getEid());
        // 方案数据插入
        this.planService.insert(plan);
        return plan;
    }

    /**
     * 验证标准是否存在，并返回标准名称
     *
     * @param standardCode 标准Code
     * @return {@link String}
     */
    private SleuthPlatformStandard standardCheckAndGet(String standardCode) {
        SleuthPlatformStandard standard = this.standardService.selectValidOne(standardCode);
        if (standard == null) {
            throw new ServiceException("当前标准已失效或不存在");
        }
        return standard;
    }

    /**
     * 验证方案是否有效，验证是否存在待编辑版本
     *
     * @param plans 计划
     */
    private void checkPlanValid(List<SleuthCheckPlan> plans, Long ownPlanId) {
        // 获取所有有效的列表
        Optional<SleuthCheckPlan> first = plans.stream()
                .filter(f -> PlanStateEnum.validList.get().contains(f.getState()))
                .sorted(Comparator.comparingInt(SleuthCheckPlan::getDataVersion).reversed()).findFirst();
        // 如果没有存在有效的，则抛出方案失效
        if (!first.isPresent()) {
            throw new ServiceException("当前方案已失效", Level.INFO);
        }
        // 获取第一个
        SleuthCheckPlan plan = first.get();
        // 如果第一个不等自己ID，且已经存在待生效版本，则抛出有新的版本
        if (!plan.getPlanId().equals(ownPlanId) && plan.getState().equals(PlanStateEnum.PRE_VALID.getCode())) {
            throw new ServiceException("当前方案已有待生效的版本，请编辑待生效版本");
        }
    }

    /**
     * 找到所有计划列表
     *
     * @param planUniqueCode 计划独特代码
     * @return {@link List}<{@link SleuthCheckPlan}>
     */
    private List<SleuthCheckPlan> findAllPlanList(String planUniqueCode) {
        if (StringUtils.isBlank(planUniqueCode)) return Lists.newArrayList();
        SleuthCheckPlan entity = new SleuthCheckPlan();
        entity.setDeleteFlag(YesOrNo._0.getCode());
        entity.setPlanUniqueCode(planUniqueCode);
        return this.planService.selectList(entity);
    }

    /**
     * 检查重复名称
     *
     * @param name 名字
     */
    private void checkRepeatName(String name, Long excludePlanId) {
        SleuthCheckPlan entity = new SleuthCheckPlan();
        entity.setDeleteFlag(YesOrNo._0.getCode());
        entity.setPlanName(name);
        List<SleuthCheckPlan> plans = this.planService.selectList(entity);
        Optional<SleuthCheckPlan> any = plans.stream()
                .filter(a -> a.getState() != PlanStateEnum.INVALID.getCode())
                .filter(f -> !f.getPlanId().equals(excludePlanId)).findAny();
        if (any.isPresent()) {
            throw new ServiceException("方案名称[" + name + "]，已经存在，请更换其他名称");
        }


    }

    /**
     * 验证节点中的 名称、等级、类型、名称是否重复、是否进行了配置
     *
     * @param nodes 节点
     */
    private void checkNodsParam(List<CheckPlanNodeCmd> nodes, Set<String> itemNameSet, boolean isCommit) {
        if (CollectionUtils.isEmpty(nodes)) {
            return;
        }
        Set<String> names = Sets.newHashSet();
        nodes.forEach(n -> {
            if (StringUtils.isBlank(n.getPlanNodeName())) {
                if (n.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_0.getLevel())) {
                    throw new ServiceException("存在场景名称为空", Level.INFO);
                }
                if (n.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_1.getLevel())) {
                    throw new ServiceException("存在模块名称为空", Level.INFO);
                }
                if (n.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_2.getLevel())) {
                    throw new ServiceException("存在质控项名称为空", Level.INFO);
                }

            }
            if (n.getNodeLevel() == null || !PlanNodeLevelEnum.allLevel.get().contains(n.getNodeLevel())) {
                throw new ServiceException("节点等级为空或未识别的等级", Level.INFO);
            }

            if (PlanNodeLevelEnum.LEVEL_2.getLevel() != n.getNodeLevel() && !names.add(n.getPlanNodeName())) {
                throw new ServiceException("节点名称存在重复", Level.INFO);
            }
            if (PlanNodeLevelEnum.LEVEL_2.getLevel() == n.getNodeLevel() && !itemNameSet.add(n.getPlanNodeName())) {
                throw new ServiceException("质控项名称存在重复", Level.INFO);
            }

            if (PlanNodeLevelEnum.LEVEL_1.getLevel() == n.getNodeLevel() && (n.getNodeLevel() == null || !PlanNodeTypeEnum.allType.get().contains(n.getNodeType()))) {
                throw new ServiceException("节点类型为空或未识别的类型", Level.INFO);
            }
            if (isCommit && PlanNodeLevelEnum.LEVEL_2.getLevel() != n.getNodeLevel() && CollectionUtils.isEmpty(n.getChildren())) {
                if (n.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_0.getLevel())) {
                    throw new ServiceException("场景下模块不能为空", Level.INFO);
                }
                throw new ServiceException("质控项不能为空", Level.INFO);
            }
            if (isCommit && PlanNodeLevelEnum.settingLevel.get().contains(n.getNodeLevel()) && (n.getPlanNodeSettingId() == null || n.getPlanNodeSettingId() == 0)) {
                if (n.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_1.getLevel())) {
                    throw new ServiceException("请完成实验验证/实时监测模块配置", Level.INFO);
                }
                throw new ServiceException("请完成质控项配置", Level.INFO);
            }
            if (!n.getPlanNodeName().matches("[a-zA-Z0-9_\u4e00-\u9fa5]+$")) {
                throw new ServiceException("名称格式：汉字，字母，数字，下划线", Level.INFO);
            }

            this.checkNodsParam(n.getChildren(), itemNameSet, isCommit);
        });


    }

    @Override
    public PlanCheckEditBo checkEdit(String planUniqueCode) {
        SleuthCheckPlan entity = new SleuthCheckPlan();
        entity.setPlanUniqueCode(planUniqueCode);
        entity.setDeleteFlag(YesOrNo._0.getCode());
        //entity.setCreateByEnterpriseId(LocalContext.getEid());
        List<SleuthCheckPlan> plans = this.planService.selectList(entity);
        Optional<SleuthCheckPlan> maxPlan = plans.stream().filter(f -> PlanStateEnum.validList.get().contains(f.getState())).sorted(Comparator.comparingInt(SleuthCheckPlan::getDataVersion).reversed()).findFirst();
        if (!maxPlan.isPresent()) {
            throw new ServiceException("当前方案已失效或编码不存在");
        }
        SleuthCheckPlan plan = maxPlan.get();

        int state = plan.getState().equals(PlanStateEnum.VALID.getCode()) ?
                1 : (plans.size() > 1 ? 2 : plan.getState());

        return new PlanCheckEditBo(plan.getPlanId(), state);
    }

    @Override
    public PagedResultVo<CheckPlanSearchBo> searchCheckPlanList(CheckPlanSearchCmd checkPlanSearchCmd) {
        CheckPlanCmd checkPlanCmd = BeanMapperUtils.copyProperties(checkPlanSearchCmd, CheckPlanCmd.class);
        //查询列表
        if (StringUtils.isNotBlank(checkPlanSearchCmd.getPlanName()) && checkPlanSearchCmd.getPlanName().equals("_")) {
            checkPlanCmd.setPlanName(checkPlanSearchCmd.getPlanName().replaceAll("_", "/_"));
        }
        Page<CheckPlanBo> sleuthCheckPlanPage = planService.searchCheckPlanList(checkPlanCmd);
        if (CollectionUtils.isEmpty(sleuthCheckPlanPage.getResult())) {
            return PageConverter.pagedResult(checkPlanSearchCmd.getPageNum(), checkPlanSearchCmd.getPageSize());
        }
        List<CheckPlanSearchBo> checkPlanSearchBos = BeanMapperUtils.copyProperties(sleuthCheckPlanPage.getResult(), CheckPlanSearchBo.class);
        //通过类目codes获取类目名称全路径
        List<String> codes = checkPlanSearchBos.stream().map(CheckPlanSearchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        //获取供应商实例数
        List<String> planCodes = checkPlanSearchBos.stream().map(CheckPlanSearchBo::getPlanUniqueCode).collect(Collectors.toList());
        List<ProjectPlanBo> projectPlanBos = checkProjectService.querySupplierObjectCount(planCodes);
        Map<String, Integer> supplierCountMap = projectPlanBos.stream().collect(Collectors.toMap(a -> a.getPlanUniqueCode(), b -> b.getSupplierCount()));
        //获取合计指标项
        List<String> standardUniqueCodeList = sleuthCheckPlanPage.getResult().stream().map(CheckPlanBo::getStandardUniqueCode).collect(Collectors.toList());
        List<CheckPlanBo> allItemCount = getAllItemCount(standardUniqueCodeList);
        Map<String, Integer> allItemCountMap = allItemCount.stream().collect(Collectors.toMap(a -> a.getStandardUniqueCode(), b -> b.getAllItemCount()));
        //查询 质控项数，组装数据
        checkPlanSearchBos.forEach(s -> {
            if (s.getState() == PlanStateEnum.PRE_VALID.getCode()) {
                Date date = DateUtil.parseToDate(s.getCreateTime(), DateUtil.FMT_DEFAULT_DATATIME);
                s.setPublishTime(DateUtil.format(date, DateUtil.FMT_DEFAULT_DATATIME));
            } else {
                if (StringUtils.isNotBlank(s.getPublishTime())) {
                    Date date = DateUtil.parseToDate(s.getPublishTime(), DateUtil.FMT_DEFAULT_DATATIME);
                    s.setPublishTime(DateUtil.format(date, DateUtil.FMT_DEFAULT_DATATIME));

                }
            }
            s.setSupplierInstanceCount(supplierCountMap.get(s.getPlanUniqueCode()) == null ? 0 : supplierCountMap.get(s.getPlanUniqueCode()));
            //截取第一个字符
            if (!StringUtils.isEmpty(s.getBizTagName())) {
                s.setBizTagName(s.getBizTagName().substring(0, 1));
            }

            Integer itemCount = getItemCount(s.getPlanId());
            //指标项数量
            s.setItemCount(itemCount);
            Integer allCount = allItemCountMap.get(s.getStandardUniqueCode());
            s.setAllItemCount(allCount);
            Integer count = queryCheckItemCount(s.getPlanId());
            s.setCheckItemCount(count);
            //获取最新方案下的模块数
            Integer moduleCount = getModuleCount(s.getPlanUniqueCode());
            s.setModuleCount(moduleCount);
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(s.getCategoryUniqueCode())).findFirst();
            //截取3-4级类目名称
            if (optFirst.isPresent()) {
                String categoryNamePath = optFirst.get().getCategoryNamePath();
                int index = categoryNamePath.indexOf("<");
                if (index > 1) {
                    index = categoryNamePath.indexOf("<", index + 1);
                } else {
                    index = categoryNamePath.indexOf(">");
                    index = categoryNamePath.indexOf(">", index + 1);
                }

                s.setCategoryNamePath(categoryNamePath.substring(index + 1));
            }
        });
        //封装返回
        PagedResultVo<CheckPlanSearchBo> checkFileSearchVOPagedResultVo = new PagedResultVo<>(sleuthCheckPlanPage, checkPlanSearchBos);
        checkFileSearchVOPagedResultVo.setTotal(sleuthCheckPlanPage.getTotal());
        return checkFileSearchVOPagedResultVo;
    }

    private List<CheckPlanBo> getAllItemCount(List<String> standardUniqueCodeList) {
        List<CheckPlanBo> checkPlanBos = standardService.planItemCount(standardUniqueCodeList);
        return checkPlanBos;
    }


    /**
     * 获取方案模块数量
     *
     * @param planId
     * @return
     */
    private Integer queryCheckItemCount(Long planId) {
        SleuthCheckPlanNode param = new SleuthCheckPlanNode();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setPlanId(planId);
        param.setNodeLevel(PlanNodeLevelEnum.LEVEL_2.getLevel());
        List<SleuthCheckPlanNode> sleuthCheckPlanNodes = planNodeService.selectList(param);
        return sleuthCheckPlanNodes.size();
    }

    /**
     * 获取方案下指标项数量
     *
     * @param planId
     * @return
     */
    private Integer getItemCount(Long planId) {
        SleuthCheckPlanNodeSetting query = new SleuthCheckPlanNodeSetting();
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setPlanId(planId);
        query.setNodeLevel(PlanNodeLevelEnum.LEVEL_2.getLevel());
        List<SleuthCheckPlanNodeSetting> sleuthCheckPlanNodeSettings = planNodeSettingService.selectList(query);
        Integer count = 0;
        //统计所有质控项的数据
        List<ItemRuleConfig> ruleConfigList = new ArrayList<>();
        List<ItemRuleConfig> collect = new ArrayList<>();
        if (!CollectionUtils.isEmpty(sleuthCheckPlanNodeSettings)) {
            for (SleuthCheckPlanNodeSetting x : sleuthCheckPlanNodeSettings) {
                if (!StringUtils.isEmpty(x.getRuleConfig())) {
                    PlanNode2Setting ruleConfigs = JsonUtil.toBean(x.getRuleConfig(), PlanNode2Setting.class);
                    if (!CollectionUtils.isEmpty(ruleConfigs.getRuleConfigs())) {
                        ruleConfigList.addAll(ruleConfigs.getRuleConfigs());
//                        ruleConfigList = ruleConfigs.getRuleConfigs().stream()
//                                .filter(a -> a.getStandardItemId() != null)
//                                .filter(distinctByKey(b -> b.getStandardItemId())).collect(Collectors.toList());
                    }
                    // count = count + ruleConfigList.size();
                }
            }
            collect = ruleConfigList.stream()
                    .filter(a -> StringUtils.isNotEmpty(a.getStandardItemUniqueCode()))
                    .filter(distinctByKey(b -> b.getStandardItemUniqueCode())).collect(Collectors.toList());

        }
        return collect.size();
    }


    @Override
    public List<StandardItemGroupBo> queryStandardItemList(String standardUniqueCode) {
        //根据code查询当前有效的标准id
        SleuthPlatformStandard standard = new SleuthPlatformStandard();
        standard.setDeleteFlag(YesOrNo._0.getCode());
        standard.setState(StandardStateEnum.VALID.getCode());
        standard.setLatestFlag(YesOrNo._1.getCode());
        standard.setPlatformStandardUniqueCode(standardUniqueCode);
        List<SleuthPlatformStandard> sleuthPlatformStandards = standardService.selectList(standard);
        //通过标准id去查询对应的标准项
        SleuthPlatformStandardItem query = new SleuthPlatformStandardItem();
        query.setPlatformStandardId(sleuthPlatformStandards.get(0).getPlatformStandardId());
        query.setDeleteFlag(YesOrNo._0.getCode());
        List<StandardItemInfoBo> standardItemInfoBos = platformStandardItemService.queryStandardItemList(query);
        List<StandardItemGroupBo> standardItemGroupBos = new ArrayList<>();
        if (CollectionUtils.isEmpty(standardItemInfoBos)) {
            return standardItemGroupBos;
        }

        //根据项分组名称分组
        Map<String, List<StandardItemInfoBo>> itemGroupMap = standardItemInfoBos.stream()
                .collect(Collectors.groupingBy(StandardItemInfoBo::getItemGroup));

        for (String key : itemGroupMap.keySet()) {
            StandardItemGroupBo standardItemGroupBo = new StandardItemGroupBo();
            standardItemGroupBo.setItemGroup(key);
            List<StandardItemBo> standardItemVoList = BeanMapperUtils.copyProperties(itemGroupMap.get(key), StandardItemBo.class);
            standardItemGroupBo.setStandardItemVoList(standardItemVoList);
            standardItemGroupBos.add(standardItemGroupBo);
        }
        return standardItemGroupBos;
    }

    @Override
    public void deletePlan(Long planId) {
        if (planService.deleteLogicById(planId) == 0) {
            Assert.throwException("删除失败");
        }
    }

    @Override
    public List<StandardChangeHintBo> standardChangeHint(StandardChangeHintCmd standardChangeHintCmd) {
        SleuthPlatformStandardItemModifyLog param = new SleuthPlatformStandardItemModifyLog();
        param.setPlatformStandardUniqueCode(standardChangeHintCmd.getStandardUniqueCode());
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setReadFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandardItemModifyLog> logs = standardItemModifyLogService.selectList(param);
        if (CollectionUtils.isEmpty(logs)) {
            return new ArrayList<>();
        }
        //获取最新的标准id
        Optional<SleuthPlatformStandardItemModifyLog> first = logs.stream().sorted(Comparator.comparing(SleuthPlatformStandardItemModifyLog::getCreateTime).reversed()).findFirst();
        //该方案与标准变更日志的创建时间对比
        SleuthCheckPlan plan = planService.oneByPlanId(standardChangeHintCmd.getPlanId());
        SleuthPlatformStandardItemModifyLog itemModifyLog = standardItemModifyLogService.selectById(first.get().getModifyLogId());
        if (plan.getCreateTime().getTime() > itemModifyLog.getCreateTime().getTime()) {
            return new ArrayList<>();
        }
        //获取所有最新的变更过的标准 修改类型倒叙排序
        List<SleuthPlatformStandardItemModifyLog> collect = logs.stream().filter(x -> x.getPlatformStandardId().equals(first.get().getPlatformStandardId())).collect(Collectors.toList());
        List<SleuthPlatformStandardItemModifyLog> sortLogList = collect.stream().sorted(Comparator.comparing(SleuthPlatformStandardItemModifyLog::getModifyType).reversed()).collect(Collectors.toList());
        List<StandardChangeHintBo> standardChangeHintBos = new ArrayList<>();
        sortLogList.forEach(x -> {
            StandardChangeHintBo standardChangeHintBo = JsonUtil.toBean(x.getLogInfo(), StandardChangeHintBo.class);
            standardChangeHintBo.setModifyTypeName(ModifyTypeEnum.parseCode(x.getModifyType()));
            standardChangeHintBo.setUpdateTime(DateUtil.format(first.get().getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
            //标准项为定量时
            if (standardChangeHintBo.getTarget().getStandardType().equals(StandardTypeEnum.RATION.getType())) {
                //值域类型为'通用标准'时
                if (standardChangeHintBo.getTarget().getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())) {
                    StandardRationSetting standardRationSetting = JsonUtil.toBean(standardChangeHintBo.getTarget().getStandardItemDetail(), StandardRationSetting.class);
                    standardChangeHintBo.setStandardRationSetting(standardRationSetting);
                }
                //值域类型为'属性'时
                if (standardChangeHintBo.getTarget().getComputeType().equals(ComputeTypeEnum.ATTR.getCode())) {
                    //设置类目路径名称
                    AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(standardChangeHintBo.getTarget().getStandardItemDetail(), AttrSetRationSetting.class);
                    standardChangeHintBo.setAttrSetRationSetting(attrSetRationSetting);
                }
            }
            //标准值为定性时
            if (standardChangeHintBo.getTarget().getStandardType().equals(StandardTypeEnum.PROPERTY.getType())) {
                QualitativeSetting qualitativeSetting = JsonUtil.toBean(standardChangeHintBo.getTarget().getStandardItemDetail(), QualitativeSetting.class);
                standardChangeHintBo.setQualitativeSetting(qualitativeSetting);
            }
            //标准值为枚举时
            if (standardChangeHintBo.getTarget().getStandardType().equals(StandardTypeEnum.ENUMS.getType())) {
                EnumsSetting enumsSetting = JsonUtil.toBean(standardChangeHintBo.getTarget().getStandardItemDetail(), EnumsSetting.class);
                standardChangeHintBo.setEnumsSetting(enumsSetting);
            }
            //标准值为判断时
            if (standardChangeHintBo.getTarget().getStandardType().equals(StandardTypeEnum.YES_NO.getType())) {
                JudgeSetting judgeSetting = JsonUtil.toBean(standardChangeHintBo.getTarget().getStandardItemDetail(), JudgeSetting.class);
                standardChangeHintBo.setJudgeSetting(judgeSetting);
            }

            standardChangeHintBos.add(standardChangeHintBo);
        });

        return standardChangeHintBos;
    }

    @Override
    @Transactional
    public Boolean updateLogReadFlag(String platformStandardUniqueCode) {
        SleuthPlatformStandardItemModifyLog param = new SleuthPlatformStandardItemModifyLog();
        param.setPlatformStandardUniqueCode(platformStandardUniqueCode);
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setReadFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandardItemModifyLog> logs = standardItemModifyLogService.selectList(param);
        if (!CollectionUtils.isEmpty(logs)) {
            List<Long> modifyLogIdList = logs.stream().map(SleuthPlatformStandardItemModifyLog::getModifyLogId).collect(Collectors.toList());
            standardItemModifyLogService.updateLogReadFlag(modifyLogIdList);

        }
        return true;
    }

    private Integer getModuleCount(String planUniqueCode) {
        //根据方案code获取最新的生效的方案id
        SleuthCheckPlan param = new SleuthCheckPlan();
        param.setLatestFlag(YesOrNo._1.getCode());
        param.setPlanUniqueCode(planUniqueCode);
        param.setState(PlanStateEnum.VALID.getCode());
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckPlan> sleuthCheckPlans = planService.selectList(param);
        //如果该方案code没有有效的方案就查询草稿再统计模块数
        if (CollectionUtils.isEmpty(sleuthCheckPlans)) {
            param.setState(PlanStateEnum.PRE_VALID.getCode());
            sleuthCheckPlans = planService.selectList(param);
        }
        //根据最新的方案id查询模块数
        SleuthCheckPlanNode sleuthCheckPlanNode = new SleuthCheckPlanNode();
        sleuthCheckPlanNode.setPlanId(sleuthCheckPlans.get(0).getPlanId());
        sleuthCheckPlanNode.setNodeLevel(YesOrNo._1.getCode());
        sleuthCheckPlanNode.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckPlanNode> sleuthCheckPlanNodes = planNodeService.selectList(sleuthCheckPlanNode);
        return sleuthCheckPlanNodes.size();
    }
}
