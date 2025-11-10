package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.*;
import cn.ygyg.quality.sleuth.application.model.ContractInfoModel;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.ProjectItemConfigModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectItemRuleAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthPlanAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanLinkedProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.*;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectIotNodeService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import cn.ygyg.user.client.dto.enterprise.vo.EnterpriseIdNameDubboVO;
import com.alibaba.excel.util.StringUtils;
import com.github.pagehelper.Page;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.CollectionUtils;
import com.google.common.collect.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/3 19:33
 */
@Service
public class SleuthProjectAppServiceImpl implements SleuthProjectAppService {


    private static String AGREEMENT_CENTER_LIST_NOTIFY_PC_TODO_URL = "/smartcontract/contractcenter/list?eid=%s&icate=%s";


    private static Logger logger = LoggerFactory.getLogger(SleuthProjectAppServiceImpl.class);

    @Autowired
    private SleuthCheckProjectService sleuthCheckProjectService;

    @Autowired
    private SleuthPlanAppService sleuthPlanAppService;

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;

    @Autowired
    SleuthCheckPlanNodeSettingService planNodeSettingService;

    @Autowired
    private SleuthCheckProjectIotNodeService projectIotNodeService;

    @Autowired
    GoodsDataHandler goodsDataHandler;

    @Autowired
    SleuthCheckPlanService checkPlanService;

    @Autowired
    SleuthCheckPlanNodeService checkPlanNodeService;

    @Autowired
    private CheckProjectAppService checkProjectAppService;

    @Autowired
    private CheckProjectItemRuleAppService checkProjectItemRuleAppService;
    @Autowired
    private SleuthPlatformStandardItemService standardItemService;

    @Resource
    private CustomerHandler customerHandler;

    @Autowired
    private SleuthCheckProjectItemRuleService itemRuleService;
    @Autowired
    private SleuthCheckProjectService checkProjectService;

    @Autowired
    private EnterpriseHandler enterpriseHandler;

    @Autowired
    private SleuthCheckProjectAuthorizationService authorizationService;

    @Autowired
    private ContractHandler contractHandler;

    @Autowired
    private ApolloConfigUtil apolloConfigUtil;

    @Autowired
    private SendStagingMsgHandler sendStagingMsgHandler;

    @Override
    @Transactional
    public void disableProject(Long projectId, Integer type) {
        SleuthCheckProject checkProject = sleuthCheckProjectService.findByProjectId(projectId);
        if (Objects.isNull(checkProject)) {
            throw new ServiceException("没查到对应实例");
        }
        //平台运营商校验权限
        if (type == YesOrNo._0.getCode() && checkProject.getAchieveParty() != ProjectAchievePartyEnum.CGS.getCode()) {
            this.checkProjectAuthorization(checkProject.getEnterpriseId());
        }
        if (checkProject.getState() != ProjectStateEnum.VALID.getCode()) {
            throw new ServiceException("实例状态已变更，无法失效");
        }
        SleuthCheckProject update = new SleuthCheckProject();
        update.setProjectId(checkProject.getProjectId());
        update.setState(ProjectStateEnum.INVALID.getCode());
        sleuthCheckProjectService.update(update);

        checkProjectItemRuleAppService.delete(checkProject.getProjectUniqueCode());
    }

    @Override
    @Transactional
    public void deleteProject(Long projectId, Integer type) {
        SleuthCheckProject checkProject = sleuthCheckProjectService.findByProjectId(projectId);
        if (Objects.isNull(checkProject)) {
            throw new ServiceException("没查到对应实例");
        }
        if (checkProject.getState() != ProjectStateEnum.PRE_VALID.getCode()) {
            throw new ServiceException("实例状态已变更，不能删除");
        }
        //平台运营商校验权限
        if (type == YesOrNo._0.getCode() && checkProject.getAchieveParty() != ProjectAchievePartyEnum.CGS.getCode()) {
            this.checkProjectAuthorization(checkProject.getEnterpriseId());
        }
        SleuthCheckProject update = new SleuthCheckProject();
        update.setProjectId(checkProject.getProjectId());
        update.setDeleteFlag(YesOrNo._1.getCode());
        sleuthCheckProjectService.update(update);

        projectNodeSettingService.deleteByProjectId(projectId);
        projectIotNodeService.deleteByProjectId(projectId);

    }

    @Override
    public void saveConfig(ProjectNodeConfigCmd configCmd) {
        logger.info("save config param:{}", JsonUtil.toJson(configCmd));
        if (CollectionUtils.isEmpty(configCmd.getRuleList())) {
            //支持不配置规则保存
            return;
        }
        SleuthCheckProjectNodeSetting projectNodeSetting = projectNodeSettingService.selectById(configCmd.getProjectNodeSettingId());
        if (Objects.isNull(projectNodeSetting) || projectNodeSetting.getDeleteFlag() == YesOrNo._1.getCode()) {
            throw new ServiceException("节点不存在");
        }
        SleuthCheckPlanNodeSetting sleuthCheckPlanNodeSetting = planNodeSettingService.oneByPlanNodeId(projectNodeSetting.getPlanNodeId());
        if (Objects.isNull(sleuthCheckPlanNodeSetting)) {
            throw new ServiceException("关联方案节点配置没查到");
        }
        List<ProjectItemConfigModel.ItemNodeInfo> itemNodeInfos = configCmd.getRuleList().stream().map(x -> x.getItemNodes()).flatMap(Collection::stream).collect(Collectors.toList());

        Map<Long, List<ProjectItemConfigModel.ItemNodeInfo>> nodeIdMapNodes = itemNodeInfos.stream().collect(Collectors.groupingBy(x -> x.getNodeId()));
        boolean existsSame = nodeIdMapNodes.entrySet().stream().anyMatch(x -> x.getValue().size() > 1);
        if (existsSame) {
            throw new ServiceException("质控项存在重复");
        }
        List<SleuthCheckProjectNodeSetting> nodeSettingList = projectNodeSettingService.selectByProjectIdAndParentNodeId(projectNodeSetting.getProjectId(), projectNodeSetting.getPlanNodeId());
        if (CollectionUtils.isEmpty(nodeSettingList)) {
            logger.info("project third level item query is empty parentNodeId:{}", configCmd.getProjectNodeSettingId());
            throw new ServiceException("实例质控查询异常");
        }
        Set<Long> commitNodeIds = nodeIdMapNodes.keySet();
        List<Long> dbNodeIds = nodeSettingList.stream().map(x -> x.getProjectNodeSettingId()).collect(Collectors.toList());
        if (commitNodeIds.size() != dbNodeIds.size() || !commitNodeIds.containsAll(dbNodeIds)) {
            throw new ServiceException("质控项必须全部配置或质控项已变更，请重新配置");
        }
        configCmd.getRuleList().forEach(item -> item.check());

        PlanNode1Setting planNode1Setting = JsonUtil.toBean(sleuthCheckPlanNodeSetting.getRuleConfig(), PlanNode1Setting.class);
        ProjectNode1Setting node1Setting = new ProjectNode1Setting();
        node1Setting.setAchieveParty(planNode1Setting.getAchieveParty());
        List<SampleNumRule> ruleList = configCmd.getRuleList().stream().map(x -> {
            SampleNumRule numRule = new SampleNumRule();
            numRule.setRuleType(x.getRuleType());
            BigDecimal value = x.getRuleType() == SampleNumTypeRuleEnum.GDS.getType() ? new BigDecimal(x.getConstantValue()) : x.getRuleType() == SampleNumTypeRuleEnum.BL.getType() ? x.getValue() : null;
            numRule.setValue(value);
            if (CollectionUtils.isNotEmpty(x.getLadderNums())) {
                numRule.setLadderNums(BeanMapperUtils.copyProperties(x.getLadderNums(), LadderNum.class));
            }
            List<Long> nodeIds = x.getItemNodes().stream().map(itemNodeInfo -> itemNodeInfo.getNodeId()).collect(Collectors.toList());
            List<String> nodeNames = x.getItemNodes().stream().map(itemNodeInfo -> itemNodeInfo.getNodeName()).collect(Collectors.toList());
            numRule.setNodeId(nodeIds);
            numRule.setNodeName(nodeNames);
            return numRule;
        }).collect(Collectors.toList());
        node1Setting.setSampleNumRules(ruleList);
        projectNodeSetting.setRuleConfig(JsonUtil.toJson(node1Setting));
        projectNodeSettingService.update(projectNodeSetting);
    }


    @Override
    public ProjectPlanDetailBo planDetail(String planUniqueCode) {
        CheckPlanDetailCmd checkPlanDetailCmd = new CheckPlanDetailCmd();
        checkPlanDetailCmd.setPlanUniqueCode(planUniqueCode);
        PlanDetailBo planDetailBo = sleuthPlanAppService.viewPlan(checkPlanDetailCmd);
        if (Objects.isNull(planDetailBo)) {
            return null;
        }
        ProjectPlanDetailBo projectPlanDetailBo = BeanMapperUtils.copyProperties(planDetailBo, ProjectPlanDetailBo.class);
        Integer supplierCount = 0;
        List<ProjectPlanBo> supplierRealCountList = this.sleuthCheckProjectService.querySupplierObjectCount(Lists.newArrayList(planUniqueCode));
        if (CollectionUtils.isNotEmpty(supplierRealCountList)) {
            supplierCount = supplierRealCountList.get(0).getSupplierCount();
        }
        projectPlanDetailBo.setPlanUsedCount(supplierCount);
        return projectPlanDetailBo;
    }


    public void deleteByProjectId(Long projectId) {
        sleuthCheckProjectService.deleteByProjectId(projectId);
        projectNodeSettingService.deleteByProjectId(projectId);
    }

    @Override
    @Transactional
    public Long init(SleuthProjectInitCmd projectInitCmd, int source) {
        logger.info("init Param:{}", JsonUtil.toJson(projectInitCmd));
        // 根据不用的源进行企业ID的判断
        Long eid = source == 0 ? projectInitCmd.getEid() : LocalContext.getEid();

        SleuthCheckProject entity = new SleuthCheckProject();
        entity.setDeleteFlag(YesOrNo._0.getCode());
        entity.setEnterpriseId(eid);
        entity.setProjectName(projectInitCmd.getProjectName());
        List<SleuthCheckProject> projects = this.sleuthCheckProjectService.selectList(entity);
        Optional<SleuthCheckProject> dubNames = projects.stream().filter(f -> !f.getProjectUniqueCode().equals(projectInitCmd.getProjectUniqueCode()))
                .filter(x -> x.getState() != ProjectStateEnum.INVALID.getCode())
                .findAny();
        if (dubNames.isPresent()) {
            throw new ServiceException("当前实例名称已存在，请更换其他名称");
        }
        //平台运营校验授权状态
        if (source == YesOrNo._0.getCode() && projectInitCmd.getAchieveParty() != ProjectAchievePartyEnum.CGS.getCode()) {
            checkProjectAuthorization(eid);
        }
        SleuthCheckProject planProject = sleuthCheckProjectService.findByPlanId(projectInitCmd.getPlanUniqueCode(), eid, projectInitCmd.getAchieveParty());

        //修改
        if (projectInitCmd.getProjectId() != null) {
            SleuthCheckProject project = sleuthCheckProjectService.findByProjectId(projectInitCmd.getProjectId());
            if (project.getState() != ProjectStateEnum.PRE_VALID.getCode()) {
                throw new ServiceException("此实例已发布");
            }
            if (planProject != null && planProject.getState() != ProjectStateEnum.INVALID.getCode() && projectInitCmd.getProjectId().longValue() != planProject.getProjectId().longValue()) {
                throw new ServiceException("此方案已经被使用");
            }

            if (!StringUtils.equals(project.getPlanUniqueCode(), projectInitCmd.getPlanUniqueCode()) || project.getAchieveParty() != projectInitCmd.getAchieveParty() || project.getEnterpriseId().longValue() != eid.longValue()) {
                deleteByProjectId(projectInitCmd.getProjectId());
                return intData(projectInitCmd, eid);
            }
            if (!project.getProjectName().equals(projectInitCmd.getProjectName())) {
                project.setProjectName(projectInitCmd.getProjectName());
                sleuthCheckProjectService.update(project);
            }
            return projectInitCmd.getProjectId();
        }
        //新增
        if (planProject != null && planProject.getState() != ProjectStateEnum.INVALID.getCode()) {
            throw new ServiceException("此方案已经被使用");
        }
        return intData(projectInitCmd, eid);
    }

    @Override
    @Transactional
    public Long shengji(Long projectId, Long planId) {
        SleuthCheckProject project = sleuthCheckProjectService.findByProjectId(projectId);

        Long eid = project.getEnterpriseId();

        //删除草稿
        SleuthCheckProject temp = sleuthCheckProjectService.findTemp(project.getProjectUniqueCode());
        if (temp != null) {
            deleteProject(temp.getProjectId(), null);
        }
        SleuthCheckProject entity = new SleuthCheckProject();
        entity.setDeleteFlag(YesOrNo._0.getCode());
        entity.setEnterpriseId(eid);
        entity.setProjectName(project.getProjectName());


        PlanInfoBo planInfoBo = sleuthPlanAppService.planInfo(planId);
        if (!project.getCategoryUniqueCode().equals(planInfoBo.getCheckPlan().getCategoryUniqueCode())) {
            throw new ServiceException("类目不一致");
        }

        SleuthProjectInitCmd projectInitCmd = new SleuthProjectInitCmd();
        projectInitCmd.setCategoryUniqueCode(project.getCategoryUniqueCode());
        projectInitCmd.setPlanId(planId);
        projectInitCmd.setPlanUniqueCode(planInfoBo.getCheckPlan().getPlanUniqueCode());
        projectInitCmd.setProjectId(project.getProjectId());
        projectInitCmd.setProjectName(project.getProjectName());
        projectInitCmd.setProjectUniqueCode(project.getProjectUniqueCode());
        //新的实例
        Long aLong = intData(projectInitCmd, eid);

        projectNodeSettingService.updateSelectedJsonAll(aLong);

        //发布
        checkProjectAppService.publishTest(aLong);

        //在把实例失效
        SleuthCheckProject sle = new SleuthCheckProject();
        sle.setState(2);
        sle.setProjectId(projectId);
        sleuthCheckProjectService.update(sle);

        return aLong;

    }


    @Override
    @Transactional
    public Long edit(Long projectId, Integer type) {
        SleuthCheckProject project = sleuthCheckProjectService.findByProjectId(projectId);
        if (project.getState() != ProjectStateEnum.VALID.getCode()) {
            if (project.getState() == ProjectStateEnum.PRE_VALID.getCode()) {
                return projectId;
            }
            throw new ServiceException("只有已生效才能编辑");
        }
        if (type == YesOrNo._0.getCode() && project.getAchieveParty() != ProjectAchievePartyEnum.CGS.getCode()) {
            this.checkProjectAuthorization(project.getEnterpriseId());
        }
        List<SleuthCheckProject> projectList = sleuthCheckProjectService.findByProjectUniqueCode(project.getProjectUniqueCode());

        if (projectList.stream().anyMatch(it -> it.getState() == ProjectStateEnum.PRE_VALID.getCode())) {
            throw new ServiceException("1", "已经有草稿了");
        }

        PlanInfoBo planInfoBo = sleuthPlanAppService.planInfo(project.getPlanUniqueCode(), project.getAchieveParty());
        if (planInfoBo.getCheckPlan().getPlanId().equals(project.getPlanId())) {
            List<SleuthCheckProjectNodeSetting> sleuthCheckProjectNodeSettings = projectNodeSettingService.listByProjectId(projectId);

            Long newProjectId = copyNewProject(project, sleuthCheckProjectNodeSettings);

            List<SleuthCheckProjectIotNode> sleuthCheckProjectIotNodes = projectIotNodeService.queryIotNodeByProjectId(projectId);
            copyNewIot(project, sleuthCheckProjectIotNodes, newProjectId);

            return newProjectId;
        }
        return copyAddNewPlanProject(project, planInfoBo);
    }

    private void copyNewIot(SleuthCheckProject project, List<SleuthCheckProjectIotNode> sleuthCheckProjectIotNodes, Long newProjectId) {
        if (CollectionUtils.isEmpty(sleuthCheckProjectIotNodes)) return;
        Map<Long, Long> idOldAndNewReal = Maps.newHashMap();
        sleuthCheckProjectIotNodes.forEach(it -> {
            it.setProjectId(newProjectId);
            it.setCreateByEnterpriseId(LocalContext.getEid());
            it.setCreateByUserId(LocalContext.getUserId());
            it.setUpdateByEnterpriseId(LocalContext.getEid());
            it.setUpdateByUserId(LocalContext.getUserId());
            it.setIotNodeId(this.getNewIdByOldId(idOldAndNewReal, it.getIotNodeId()));
            it.setParentNodeId(this.getNewIdByOldId(idOldAndNewReal, it.getParentNodeId()));
        });
        projectIotNodeService.insertList(sleuthCheckProjectIotNodes);
    }


    /**
     * 通过旧ID获取ID
     *
     * @param idRealMap id地图
     * @param oldId     老id
     * @return {@link Long}
     */
    private Long getNewIdByOldId(Map<Long, Long> idRealMap, Long oldId) {
        // id 映射器为空，则抛异常
        if (idRealMap == null) throw new ServiceException("id real map is null", Level.INFO);
        //  旧id为空或为0，则返回0
        if (oldId == null || oldId == 0) return oldId;
        // 获取新的ID
        Long newId = idRealMap.get(oldId);
        if (newId == null) {
            newId = this.snowflakeHandler.nextId();
            idRealMap.put(oldId, newId);
        }
        return newId;
    }

    @Override
    public ProjectNodeSettingItemBo viewItem(Long projectNodeSettingId) {
        SleuthCheckProjectNodeSetting byProjectNodeSettingId = projectNodeSettingService.findByProjectNodeSettingId(projectNodeSettingId);
        if (byProjectNodeSettingId == null) {
            throw new ServiceException("无此配置Id");
        }
        SleuthCheckProject sleuthCheckProject = checkProjectService.selectById(byProjectNodeSettingId.getProjectId());

        PlanNode2Setting setting2 = JsonUtil.toBean(byProjectNodeSettingId.getRuleConfig(), PlanNode2Setting.class);
        ProjectNodeSettingItemBo bo = new ProjectNodeSettingItemBo();
        //获取最新标准项名称
        List<String> standardItemUniqueCodeList = setting2.getRuleConfigs().stream().filter(a -> a.getStandardItemUniqueCode() != null).map(ItemRuleConfig::getStandardItemUniqueCode).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(standardItemUniqueCodeList)) {
            if (sleuthCheckProject.getState() == ProjectStateEnum.PRE_VALID.getCode()) {
                List<SleuthPlatformStandardItem> standardItemList = standardItemService.selectNewItemList(standardItemUniqueCodeList);
                Map<String, SleuthPlatformStandardItem> itemMap = standardItemList.stream().collect(Collectors.toMap(SleuthPlatformStandardItem::getItemUniqueCode, a -> a));
                setting2.getRuleConfigs().forEach(x -> {
                    SleuthPlatformStandardItem item = itemMap.get(x.getStandardItemUniqueCode());
                    if (Objects.nonNull(item)) {
                        x.setStandardItemName(item.getItemName());
                        x.setStandardItemId(item.getPlatformStandardItemId());
                        List<String> itemGroups = new ArrayList<>();
                        itemGroups.add(item.getItemGroup());
                        itemGroups.add(x.getStandardItemUniqueCode());
                        x.setItemGroup(itemGroups);
                    }
                });
            } else {
                List<ProjectItemRuleConfig> standardItemSettings = getRuleConfig(byProjectNodeSettingId);
                setting2.getRuleConfigs().forEach(x -> {
                    standardItemSettings.forEach(item -> {
                        if (!x.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.SCvsJH.name()) && x.getStandardItemUniqueCode().equals(item.getStandardItemUniqueCode())) {
                            x.setStandardItemName(item.getStandardItemSetting().getStandardItemName());
                            x.setStandardItemId(item.getStandardItemSetting().getPlatformStandardItemId());
                            List<String> itemGroups = new ArrayList<>();
                            itemGroups.add(item.getItemGroup().get(0));
                            itemGroups.add(x.getStandardItemUniqueCode());
                            x.setItemGroup(itemGroups);
                        }
                    });
                });
            }
        }
        //获取模块名称
        SleuthCheckProjectNodeSetting query = new EnterpriseProjectNodeSetting();
        query.setProjectId(byProjectNodeSettingId.getProjectId());
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setPlanNodeId(byProjectNodeSettingId.getParentNodeId());
        query.setNodeLevel(ProjectNodeLevelEnum.LEVEL_1.getLevel());
        SleuthCheckProjectNodeSetting nodeVo = projectNodeSettingService.selectOne(query);

        bo.setModuleName(nodeVo.getNodeName());
        bo.setAchieveParty(sleuthCheckProject.getAchieveParty());
        bo.setItemExtInfos(setting2.getItemExtInfos());
        bo.setCheckNodeType(byProjectNodeSettingId.getCheckNodeType());
        bo.setNodeScope(byProjectNodeSettingId.getNodeScope());
        bo.setItemRuleConfigs(setting2.getRuleConfigs());
        bo.setProjectId(byProjectNodeSettingId.getProjectId());
        bo.setProjectNodeSettingId(projectNodeSettingId);
        bo.setRequired(setting2.getRequired());
        bo.setIotScene(setting2.getIotScene());
        bo.setIotSceneName(setting2.getIotSceneName());
        bo.setDetectSourceType(setting2.getDetectSourceType());
        return bo;
    }

    private List<ProjectItemRuleConfig> getRuleConfig(SleuthCheckProjectNodeSetting byProjectNodeSettingId) {
        SleuthCheckProjectItemRule param = new SleuthCheckProjectItemRule();
        //注掉删除标识兼容失效数据
        //param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectId(byProjectNodeSettingId.getProjectId());
        param.setProjectNodeSettingId(byProjectNodeSettingId.getProjectNodeSettingId());
        List<SleuthCheckProjectItemRule> sleuthCheckProjectItemRules = itemRuleService.selectList(param);
        if (org.springframework.util.CollectionUtils.isEmpty(sleuthCheckProjectItemRules)) {
            return null;
        }
        //获取rule配置的所有数据
        List<ProjectItemRuleConfig> standardItemSettings = new ArrayList<>();
        sleuthCheckProjectItemRules.stream().forEach(x -> {
            ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(x.getRuleConfig(), ProjectItemRuleConfig.class);
            standardItemSettings.add(projectItemRuleConfig);
        });
        return standardItemSettings;
    }

    @Transactional
    public Long copyAddNewPlanProject(SleuthCheckProject project, PlanInfoBo planInfoBo) {
        project.setCreateByEnterpriseId(LocalContext.getEid());
        project.setCreateByUserId(LocalContext.getUserId());
        project.setUpdateByEnterpriseId(LocalContext.getEid());
        project.setUpdateByUserId(LocalContext.getUserId());
        project.setState(ProjectStateEnum.PRE_VALID.getCode());
        project.setPublishTime(null);
        project.setProjectId(snowflakeHandler.nextId());
        project.setPlanId(planInfoBo.getCheckPlan().getPlanId());
        project.setDataVersion(project.getDataVersion() + 1);
        sleuthCheckProjectService.insert(project);

        ArrayList<SleuthCheckProjectNodeSetting> insertSetting = Lists.newArrayList();
        planInfoBo.getSleuthCheckPlanNodes().forEach((planNodeId, planNode) -> {

            SleuthCheckPlanNodeSetting planNodeSetting = planInfoBo.getSleuthCheckPlanNodeSettings().get(planNodeId);
            SleuthCheckProjectNodeSetting sleuthCheckProjectNodeSetting = new SleuthCheckProjectNodeSetting();
            sleuthCheckProjectNodeSetting.setProjectNodeSettingId(snowflakeHandler.nextId());
            sleuthCheckProjectNodeSetting.setProjectId(project.getProjectId());
            sleuthCheckProjectNodeSetting.setPlanId(project.getPlanId());
            sleuthCheckProjectNodeSetting.setPlanNodeId(planNode.getPlanNodeId());

            sleuthCheckProjectNodeSetting.setNodeType(planNode.getNodeType());
            sleuthCheckProjectNodeSetting.setParentNodeId(planNode.getParentNodeId());
            sleuthCheckProjectNodeSetting.setNodeLevel(planNode.getNodeLevel());
            if (planNode.getNodeLevel() == PlanNodeLevelEnum.LEVEL_0.getLevel()) {
                sleuthCheckProjectNodeSetting.setPlanNodeSettingId(0L);
                sleuthCheckProjectNodeSetting.setNodeScope(PlanNodeSettingScopeEnum.NON.getCode());
                sleuthCheckProjectNodeSetting.setCheckNodeType(-1);
            } else {
                sleuthCheckProjectNodeSetting.setPlanNodeSettingId(planNodeSetting.getPlanNodeSettingId());
                sleuthCheckProjectNodeSetting.setNodeScope(planNodeSetting.getNodeScope());
                sleuthCheckProjectNodeSetting.setCheckNodeType(planNodeSetting.getCheckNodeType());
                if (planNodeSetting.getNodeLevel() == PlanNodeLevelEnum.LEVEL_2.getLevel()) {
                    sleuthCheckProjectNodeSetting.setRuleConfig(planNodeSetting.getRuleConfig());
                } else {
                    sleuthCheckProjectNodeSetting.setRuleConfig(planNodeSetting.getRuleConfig());
                }
            }
            sleuthCheckProjectNodeSetting.setSortNo(planNode.getSortNo());
            sleuthCheckProjectNodeSetting.setNodeName(planNode.getPlanNodeName());
            sleuthCheckProjectNodeSetting.setDeleteFlag(YesOrNo._0.getCode());
            sleuthCheckProjectNodeSetting.setCreateByEnterpriseId(LocalContext.getEid());
            sleuthCheckProjectNodeSetting.setCreateByUserId(LocalContext.getUserId());
            sleuthCheckProjectNodeSetting.setUpdateByEnterpriseId(LocalContext.getEid());
            sleuthCheckProjectNodeSetting.setUpdateByUserId(LocalContext.getUserId());
            insertSetting.add(sleuthCheckProjectNodeSetting);

        });
        projectNodeSettingService.insertList(insertSetting);
        initIotSceneNode(project.getPlanId(), project.getProjectId());
        return project.getProjectId();


    }

    @Transactional
    public Long copyNewProject(SleuthCheckProject project, List<SleuthCheckProjectNodeSetting> sleuthCheckProjectNodeSettings) {
        project.setCreateByEnterpriseId(LocalContext.getEid());
        project.setCreateByUserId(LocalContext.getUserId());
        project.setUpdateByEnterpriseId(LocalContext.getEid());
        project.setUpdateByUserId(LocalContext.getUserId());
        project.setState(ProjectStateEnum.PRE_VALID.getCode());
        project.setPublishTime(null);
        project.setProjectId(snowflakeHandler.nextId());
        project.setDataVersion(project.getDataVersion() + 1);
        sleuthCheckProjectService.insert(project);

        // 新旧ID映射
        Map<Long, Long> idOldAndNewReal = Maps.newHashMap();


        sleuthCheckProjectNodeSettings.forEach(it -> {
            it.setCreateByEnterpriseId(LocalContext.getEid());
            it.setCreateByUserId(LocalContext.getUserId());
            it.setUpdateByEnterpriseId(LocalContext.getEid());
            it.setUpdateByUserId(LocalContext.getUserId());
            it.setProjectId(project.getProjectId());
            // 进行新旧ID映射
            it.setProjectNodeSettingId(this.getNewIdByOldId(idOldAndNewReal, it.getProjectNodeSettingId()));

            // 如果是模块层级，需要进行配置反序列化，更新对应的质控项id
            if (it.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_1.getLevel())) {
                ProjectNode1Setting setting = JsonUtil.toBean(it.getRuleConfig(), ProjectNode1Setting.class);
                if (setting != null && CollectionUtils.isNotEmpty(setting.getSampleNumRules())) {
                    setting.getSampleNumRules().forEach(rule -> {
                        if (CollectionUtils.isNotEmpty(rule.getNodeId())) {
                            List<Long> nodeIds = rule.getNodeId().stream().map(settingId -> this.getNewIdByOldId(idOldAndNewReal, settingId)).collect(Collectors.toList());
                            rule.setNodeId(nodeIds);
                        }
                    });
                    it.setRuleConfig(JsonUtil.toJson(setting));
                }
            }
        });

        projectNodeSettingService.insertList(sleuthCheckProjectNodeSettings);
        return project.getProjectId();
    }

    @Transactional
    public Long intData(SleuthProjectInitCmd projectInitCmd, Long eid) {

        PlanInfoBo planInfoBo = sleuthPlanAppService.planInfo(projectInitCmd.getPlanId());
        if (planInfoBo.getCheckPlan().getState() != PlanStateEnum.VALID.getCode()) {
            throw new ServiceException("方案状态异常", Level.INFO);
        }

        List<SleuthCheckPlanNodeSetting> nodeSettingList = planInfoBo.getSleuthCheckPlanNodeSettings().values().stream()
                .filter(item -> item.getAchieveParty().compareTo(projectInitCmd.getAchieveParty()) == 0)
                .collect(Collectors.toList());


        List<Long> planNodeIds = nodeSettingList.stream().map(x -> x.getPlanNodeId()).collect(Collectors.toList());
        List<Long> nodeIdList = planInfoBo.getSleuthCheckPlanNodes().values().stream().filter(x -> planNodeIds.contains(x.getPlanNodeId()))
                .map(x -> Lists.newArrayList(x.getPlanNodeId(), x.getParentNodeId())).flatMap(Collection::stream).distinct().collect(Collectors.toList());
        List<SleuthCheckPlanNode> nodeList = planInfoBo.getSleuthCheckPlanNodes().values().stream().filter(x -> nodeIdList.contains(x.getPlanNodeId())).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(nodeSettingList) || CollectionUtils.isEmpty(nodeList)) {
            String desc = ProjectAchievePartyEnum.parseCode(projectInitCmd.getAchieveParty());
            throw new ServiceException("缺少" + desc + "配置", Level.INFO);
        }
        planInfoBo.setSleuthCheckPlanNodes(nodeList.stream().collect(Collectors.toMap(x -> x.getPlanNodeId(), x -> x, (k1, k2) -> k1)));
        planInfoBo.setSleuthCheckPlanNodeSettings(nodeSettingList.stream().collect(Collectors.toMap(y -> y.getPlanNodeId(), y -> y, (k1, k2) -> k1)));

        SleuthCheckProject sleuthCheckProject = new SleuthCheckProject();
        sleuthCheckProject.setProjectId(snowflakeHandler.nextId());
        sleuthCheckProject.setProjectUniqueCode(snowflakeHandler.nextId() + "");
        sleuthCheckProject.setPlanId(projectInitCmd.getPlanId());
        sleuthCheckProject.setPlanUniqueCode(projectInitCmd.getPlanUniqueCode());
        sleuthCheckProject.setCategoryUniqueCode(projectInitCmd.getCategoryUniqueCode());
        sleuthCheckProject.setProjectName(projectInitCmd.getProjectName());
        sleuthCheckProject.setEnterpriseId(eid);
        sleuthCheckProject.setDataVersion(1);
        sleuthCheckProject.setLatestFlag(YesOrNo._1.getCode());
        sleuthCheckProject.setState(ProjectStateEnum.PRE_VALID.getCode());
        sleuthCheckProject.setDeleteFlag(YesOrNo._0.getCode());
        sleuthCheckProject.setGlobalLock(0);
        sleuthCheckProject.setAchieveParty(projectInitCmd.getAchieveParty());
        sleuthCheckProject.setCreateByEnterpriseId(LocalContext.getEid());
        sleuthCheckProject.setCreateByUserId(LocalContext.getUserId());
        sleuthCheckProject.setUpdateByEnterpriseId(LocalContext.getEid());
        sleuthCheckProject.setUpdateByUserId(LocalContext.getUserId());
        sleuthCheckProjectService.insert(sleuthCheckProject);


        ArrayList<SleuthCheckProjectNodeSetting> insertSetting = Lists.newArrayList();
        planInfoBo.getSleuthCheckPlanNodes().forEach((planNodeId, planNode) -> {

            SleuthCheckPlanNodeSetting planNodeSetting = planInfoBo.getSleuthCheckPlanNodeSettings().get(planNodeId);
            //只初始化实施方相关模块
            SleuthCheckProjectNodeSetting sleuthCheckProjectNodeSetting = new SleuthCheckProjectNodeSetting();
            sleuthCheckProjectNodeSetting.setProjectNodeSettingId(snowflakeHandler.nextId());
            sleuthCheckProjectNodeSetting.setProjectId(sleuthCheckProject.getProjectId());
            sleuthCheckProjectNodeSetting.setPlanId(sleuthCheckProject.getPlanId());
            sleuthCheckProjectNodeSetting.setPlanNodeId(planNode.getPlanNodeId());

            sleuthCheckProjectNodeSetting.setNodeType(planNode.getNodeType());
            sleuthCheckProjectNodeSetting.setParentNodeId(planNode.getParentNodeId());
            sleuthCheckProjectNodeSetting.setNodeLevel(planNode.getNodeLevel());
            if (planNode.getNodeLevel() == PlanNodeLevelEnum.LEVEL_0.getLevel()) {
                sleuthCheckProjectNodeSetting.setPlanNodeSettingId(0L);
                sleuthCheckProjectNodeSetting.setNodeScope(PlanNodeSettingScopeEnum.NON.getCode());
                sleuthCheckProjectNodeSetting.setCheckNodeType(-1);
            } else {
                sleuthCheckProjectNodeSetting.setPlanNodeSettingId(planNodeSetting.getPlanNodeSettingId());
                sleuthCheckProjectNodeSetting.setNodeScope(planNodeSetting.getNodeScope());
                sleuthCheckProjectNodeSetting.setCheckNodeType(planNodeSetting.getCheckNodeType());
                if (planNodeSetting.getNodeLevel() == PlanNodeLevelEnum.LEVEL_2.getLevel()) {
                    sleuthCheckProjectNodeSetting.setRuleConfig(planNodeSetting.getRuleConfig());
                } else {
                    sleuthCheckProjectNodeSetting.setRuleConfig(planNodeSetting.getRuleConfig());
                }
            }
            sleuthCheckProjectNodeSetting.setSortNo(planNode.getSortNo());
            sleuthCheckProjectNodeSetting.setNodeName(planNode.getPlanNodeName());
            sleuthCheckProjectNodeSetting.setDeleteFlag(YesOrNo._0.getCode());
            sleuthCheckProjectNodeSetting.setCreateByEnterpriseId(LocalContext.getEid());
            sleuthCheckProjectNodeSetting.setCreateByUserId(LocalContext.getUserId());
            sleuthCheckProjectNodeSetting.setUpdateByEnterpriseId(LocalContext.getEid());
            sleuthCheckProjectNodeSetting.setUpdateByUserId(LocalContext.getUserId());
            insertSetting.add(sleuthCheckProjectNodeSetting);
        });
        projectNodeSettingService.insertList(insertSetting);
        initIotSceneNode(projectInitCmd.getPlanId(), sleuthCheckProject.getProjectId());

        return sleuthCheckProject.getProjectId();
    }


    @Override
    public ProjectInfoBo getProjectInfo(ProjectDetailCmd projectDetailCmd) {
        SleuthCheckProject checkProject = sleuthCheckProjectService.findByProjectId(projectDetailCmd.getProjectId());
        if (Objects.isNull(checkProject)) {
            throw new ServiceException("没查到对应实例");
        }
        ProjectInfoBo projectInfoBo = BeanMapperUtils.copyProperties(checkProject, ProjectInfoBo.class);
        //查询配置质控规则
        List<SleuthCheckProjectNodeSetting> projectNodeSettingList = projectNodeSettingService.listByProjectId(projectDetailCmd.getProjectId());
        //先封装场景
        List<ProjectInfoBo.CheckConfigInfo> configInfoList = BeanMapperUtils.copyProperties(projectNodeSettingList.stream().filter(x ->
                PlanNodeLevelEnum.LEVEL_0.getLevel() == x.getNodeLevel()).collect(Collectors.toList()), ProjectInfoBo.CheckConfigInfo.class);
        //设置质控规则子集
        setChildrenSetting(projectNodeSettingList, configInfoList, projectDetailCmd.getUserType());
        projectInfoBo.setCheckConfigInfoList(configInfoList);
        //再查询物联设备节点
        List<SleuthCheckProjectIotNode> iotNodeList = projectIotNodeService.queryIotNodeByProjectId(projectDetailCmd.getProjectId());
        //先封装场景
        List<ProjectInfoBo.IotInfo> iotInfoList = BeanMapperUtils.copyProperties(iotNodeList.stream().filter(x ->
                PlanNodeLevelEnum.LEVEL_0.getLevel() == x.getIotNodeLevel()).collect(Collectors.toList()), ProjectInfoBo.IotInfo.class);
        //再封装子集
        setChildrenIot(iotNodeList, iotInfoList);
        projectInfoBo.setIotInfoList(iotInfoList);
        //放入类目名称
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(projectInfoBo.getCategoryUniqueCode());
        if (categoryBaseBo != null) {
            projectInfoBo.setCategoryName(categoryBaseBo.getCategoryName());
        }
        //放入方案名称+版本
        List<SleuthCheckPlan> sleuthCheckPlans = checkPlanService.selectLatestList(checkProject.getPlanUniqueCode());
        if (!CollectionUtils.isEmpty(sleuthCheckPlans)) {
            projectInfoBo.setPlanName(sleuthCheckPlans.get(0).getPlanName());
            projectInfoBo.setPlanVersion(sleuthCheckPlans.get(0).getDataVersion());
        }

        //放入所有实例版本信息
        List<SleuthCheckProject> checkProjectList = sleuthCheckProjectService.findByProjectUniqueCode(checkProject.getProjectUniqueCode());
        //过滤待生效的
        List<SleuthCheckProject> checkProjects = checkProjectList.stream().sorted(Comparator.comparing(SleuthCheckProject::getDataVersion).reversed())
                .filter(x -> ProjectStateEnum.PRE_VALID.getCode() != x.getState()).collect(Collectors.toList());
        List<ProjectInfoBo.ProjectVersionInfo> versionInfoList = BeanMapperUtils.copyProperties(checkProjects, ProjectInfoBo.ProjectVersionInfo.class);
        projectInfoBo.setProjectVersionInfoList(versionInfoList);
        projectInfoBo.setEnterpriseName(this.customerHandler.entName(checkProject.getEnterpriseId()));

        //查询是否已授权
        SleuthCheckProjectAuthorization resultAuthorization = authorizationService.selectAuthByEid(checkProject.getEnterpriseId());
        if ((Objects.nonNull(resultAuthorization) && resultAuthorization.getAuthStatus() == AuthorizationStateEnum.BE_AUTHORIZED.getType())
                || checkProject.getAchieveParty() == ProjectAchievePartyEnum.CGS.getCode()) {
            projectInfoBo.setAuthStatus(YesOrNo._1.getCode());
        } else {
            projectInfoBo.setAuthStatus(YesOrNo._0.getCode());
        }
        return projectInfoBo;
    }

    /**
     * 设置子集物联信息
     *
     * @param iotNodeList
     * @param iotInfoList
     */
    private void setChildrenIot(List<SleuthCheckProjectIotNode> iotNodeList, List<ProjectInfoBo.IotInfo> iotInfoList) {
        iotInfoList.forEach(x -> {
            List<SleuthCheckProjectIotNode> iotNodes = iotNodeList.stream().filter(s ->
                    x.getIotNodeId().equals(s.getParentNodeId())).collect(Collectors.toList());
            if (CollectionUtils.isNotEmpty(iotNodes)) {
                x.setChildren(BeanMapperUtils.copyProperties(iotNodes, ProjectInfoBo.IotInfo.class));
                setChildrenIot(iotNodeList, x.getChildren());
            }
        });
    }

    /**
     * 设置子集质控规则
     *
     * @param projectNodeSettingList
     * @param configInfoList
     */
    private void setChildrenSetting(List<SleuthCheckProjectNodeSetting> projectNodeSettingList, List<ProjectInfoBo.CheckConfigInfo> configInfoList, Integer type) {
        configInfoList.forEach(x -> {
            List<SleuthCheckProjectNodeSetting> childrenList = projectNodeSettingList.stream().filter(s ->
                    x.getPlanNodeId().equals(s.getParentNodeId())).collect(Collectors.toList());

            if (CollectionUtils.isNotEmpty(childrenList)) {
                x.setChildren(BeanMapperUtils.copyProperties(childrenList, ProjectInfoBo.CheckConfigInfo.class));
                x.getChildren().forEach(s -> {
                    if (s.getNodeLevel() == ProjectNodeLevelEnum.LEVEL_2.getLevel()) {
                        ProjectNode2Setting ruleConfig = JsonUtil.toBean(s.getRuleConfig(), ProjectNode2Setting.class);
                        s.setRequired(ruleConfig.getRequired());
                        s.setSelected(ruleConfig.getSelected());
                    }
                    ProjectNode1Setting node1Setting = JsonUtil.toBean(s.getRuleConfig(), ProjectNode1Setting.class);
                    if (node1Setting != null && CollectionUtils.isNotEmpty(node1Setting.getSampleNumRules())) {
                        s.setRuleConfig(String.valueOf(YesOrNo._1.getCode()));
                    } else if (node1Setting != null && CollectionUtils.isEmpty(node1Setting.getSampleNumRules())) {
                        s.setRuleConfig(String.valueOf(YesOrNo._0.getCode()));
                    }
                });
                setChildrenSetting(projectNodeSettingList, x.getChildren(), type);
            }
        });
    }

    @Override
    public CheckRuleInfoBo getCheckConfig(Long projectNodeSettingId) {
        SleuthCheckProjectNodeSetting nodeSetting = projectNodeSettingService.selectById(projectNodeSettingId);
        if (nodeSetting == null || !nodeSetting.getDeleteFlag().equals(YesOrNo._0.getCode())) {
            throw new ServiceException("没查到对应节点设置");
        }
        CheckRuleInfoBo ruleInfoBo = BeanMapperUtils.copyProperties(nodeSetting, CheckRuleInfoBo.class);
        //查询节点下质控项
        List<SleuthCheckProjectNodeSetting> nodeSettings = projectNodeSettingService.selectByProjectIdAndParentNodeId(nodeSetting.getProjectId(), nodeSetting.getPlanNodeId());
        if (CollectionUtils.isNotEmpty(nodeSettings)) {
            List<CheckRuleInfoBo.CheckItemInfo> itemInfos = BeanMapperUtils.copyProperties(nodeSettings, CheckRuleInfoBo.CheckItemInfo.class);
            ruleInfoBo.setCheckItemInfoList(itemInfos);
        }
        String ruleConfig = nodeSetting.getRuleConfig();
        if (org.apache.commons.lang3.StringUtils.isNotBlank(ruleConfig)) {
            ProjectNode1Setting node1Setting = JsonUtil.toBean(ruleConfig, ProjectNode1Setting.class);
            node1Setting.setAchieveParty(PlanNodeAchievePartyEnum.getDesc(node1Setting.getAchieveParty()));
            ruleInfoBo.setProjectNode1Setting(node1Setting);
            //放入可勾选的质控项
            if (ruleInfoBo.getProjectNode1Setting() != null
                    && CollectionUtils.isNotEmpty(ruleInfoBo.getProjectNode1Setting().getSampleNumRules())) {
                List<CheckRuleInfoBo.CheckItemInfo> checkItemInfoList = Lists.newArrayList();
                ruleInfoBo.getProjectNode1Setting().getSampleNumRules().forEach(x -> {
                    x.getNodeId().forEach(y -> {
                        CheckRuleInfoBo.CheckItemInfo checkItemInfo = new CheckRuleInfoBo.CheckItemInfo();
                        //匹配成settingId
                        checkItemInfo.setProjectNodeSettingId(y);
                        checkItemInfoList.add(checkItemInfo);
                    });
                });
                ruleInfoBo.setSelectCheckItemInfoList(checkItemInfoList);
            }
        }
        return ruleInfoBo;
    }

    @Override
    @Transactional
    public void initIotSceneNode(Long planId, Long projectId) {
        Long eid = LocalContext.getEid();
        Long userId = LocalContext.getUserId();
        //根据方案id查询实测场景
        List<SleuthCheckPlanNode> checkPlanNodeList = checkPlanNodeService.queryNodeByLevelAndType(planId, PlanNodeLevelEnum.LEVEL_0, null);
        List<SleuthCheckProjectIotNode> checkProjectIotNodeList = Lists.newArrayList();
        checkPlanNodeList.forEach(x -> {
            SleuthCheckProjectIotNode projectIotNode = new SleuthCheckProjectIotNode();
            projectIotNode.setIotNodeId(snowflakeHandler.nextId());
            projectIotNode.setProjectId(projectId);
            projectIotNode.setPlanNodeId(x.getPlanNodeId());
            projectIotNode.setSortNo(x.getSortNo());
            projectIotNode.setIotNodeLevel(ProjectIotNodeLevelEnum.LEVEL_0.getLevel());
            projectIotNode.setIotNodeName(x.getPlanNodeName());
            projectIotNode.setBizCode(String.valueOf(x.getPlanNodeId()));
            projectIotNode.setBizName(x.getPlanNodeName());
            projectIotNode.setParentNodeId(0L);
            projectIotNode.setDeleteFlag(YesOrNo._0.getCode());
            projectIotNode.setCreateByUserId(userId);
            projectIotNode.setUpdateByUserId(userId);
            projectIotNode.setCreateByEnterpriseId(eid);
            projectIotNode.setUpdateByEnterpriseId(eid);
            checkProjectIotNodeList.add(projectIotNode);
        });
        if (CollectionUtils.isNotEmpty(checkProjectIotNodeList)) {
            projectIotNodeService.insertList(checkProjectIotNodeList);
        }
    }

    public ProjectTreeBo queryProjectSettingInfo(Long projectNodeSettingId) {
        SleuthCheckProjectNodeSetting sleuthCheckProjectNodeSetting = projectNodeSettingService.selectById(projectNodeSettingId);
        if (null == sleuthCheckProjectNodeSetting) {
            throw new ServiceException("不存在该质控项");
        }
        //查询该实例
        SleuthCheckProject sleuthCheckProject = sleuthCheckProjectService.selectById(sleuthCheckProjectNodeSetting.getProjectId());
        //实例下所有信息
        List<SleuthCheckProjectNodeSetting> settings = projectNodeSettingService.listByProjectId(sleuthCheckProject.getProjectId());
        //先确定场景
        List<ProjectTreeBo.ProjectNodeSettingBo> bos = BeanMapperUtils.copyProperties(settings.stream().filter(x -> x.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_0.getLevel())).collect(Collectors.toList()), ProjectTreeBo.ProjectNodeSettingBo.class);

        setProjectNodeSettingBo(settings, bos);
        //封装
        ProjectTreeBo projectTreeBo = new ProjectTreeBo();
        projectTreeBo.setProjectId(sleuthCheckProject.getProjectId());
        projectTreeBo.setProjectName(sleuthCheckProject.getProjectName());
        projectTreeBo.setProjectNodeSettings(bos);
        return projectTreeBo;
    }

    private void setProjectNodeSettingBo(List<SleuthCheckProjectNodeSetting> settings, List<ProjectTreeBo.ProjectNodeSettingBo> bos) {
        for (ProjectTreeBo.ProjectNodeSettingBo b : bos) {
            List<SleuthCheckProjectNodeSetting> list = settings.stream().filter(x -> x.getParentNodeId().equals(b.getPlanNodeId())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(list)) {
                List<ProjectTreeBo.ProjectNodeSettingBo> projectNodeSettingBos = BeanMapperUtils.copyProperties(list, ProjectTreeBo.ProjectNodeSettingBo.class);
                b.setChildren(projectNodeSettingBos);
                setProjectNodeSettingBo(settings, projectNodeSettingBos);
            }
        }
    }


    public List<String> queryProjectPathName(Long projectNodeSettingId) {
        ProjectPathBo projectPathBo = queryProjectPath(projectNodeSettingId);
        List<String> names = Lists.newArrayList();
        recursionGet(projectPathBo.getProjectNodeSettings(), names);
        return names;
    }

    public void recursionGet(ProjectPathBo.ProjectNodeSettingBo projectNodeSetting, List<String> names) {
        names.add(projectNodeSetting.getNodeName());
        if (projectNodeSetting.getChildren() != null) {
            recursionGet(projectNodeSetting.getChildren(), names);
        }
    }


    @Override
    public ProjectPathBo queryProjectPath(Long projectNodeSettingId) {
        //质控项节点
        SleuthCheckProjectNodeSetting nodeSetting2 = projectNodeSettingService.selectById(projectNodeSettingId);
        if (null == nodeSetting2) {
            throw new ServiceException("不存在该质控项");
        }
        //模块节点
        SleuthCheckProjectNodeSetting nodeSetting1 = queryProjectNodeSetting(nodeSetting2);
        //场景节点
        SleuthCheckProjectNodeSetting nodeSetting0 = queryProjectNodeSetting(nodeSetting1);
        //实例信息
        SleuthCheckProject sleuthCheckProject = sleuthCheckProjectService.selectById(nodeSetting2.getProjectId());
        //封装返回
        ProjectPathBo projectBo = BeanMapperUtils.copyProperties(sleuthCheckProject, ProjectPathBo.class);
        ProjectPathBo.ProjectNodeSettingBo projectNodeSettingBo0 = BeanMapperUtils.copyProperties(nodeSetting0, ProjectPathBo.ProjectNodeSettingBo.class);

        ProjectPathBo.ProjectNodeSettingBo projectNodeSettingBo1 = BeanMapperUtils.copyProperties(nodeSetting1, ProjectPathBo.ProjectNodeSettingBo.class);
        projectNodeSettingBo0.setChildren(projectNodeSettingBo1);
        ProjectPathBo.ProjectNodeSettingBo projectNodeSettingBo2 = BeanMapperUtils.copyProperties(nodeSetting2, ProjectPathBo.ProjectNodeSettingBo.class);
        projectNodeSettingBo1.setChildren(projectNodeSettingBo2);

        projectBo.setProjectNodeSettings(projectNodeSettingBo0);
        return projectBo;
    }

    @Override
    public List<ProjectModuleInfoBo> queryProjectInfo(Long project) {
        //查询实例下场景数据
        EnterpriseProjectNodeSetting query = new EnterpriseProjectNodeSetting();
        query.setProjectId(project);
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setNodeLevel(ProjectNodeLevelEnum.LEVEL_0.getLevel());
        List<SleuthCheckProjectNodeSetting> sleuthCheckProjectNodeSettings = projectNodeSettingService.selectList(query, "sort_no");
        if (CollectionUtils.isEmpty(sleuthCheckProjectNodeSettings)) {
            throw new ServiceException("该实例没有节点信息");
        }
        //根据场景顺序获取模块数据
        List<SleuthCheckProjectNodeSetting> collectModule = new ArrayList<>();
        for (SleuthCheckProjectNodeSetting scene : sleuthCheckProjectNodeSettings) {
            EnterpriseProjectNodeSetting param = new EnterpriseProjectNodeSetting();
            param.setProjectId(project);
            param.setDeleteFlag(YesOrNo._0.getCode());
            param.setNodeLevel(ProjectNodeLevelEnum.LEVEL_1.getLevel());
            param.setParentNodeId(scene.getPlanNodeId());
            List<SleuthCheckProjectNodeSetting> modules = projectNodeSettingService.selectList(param, "sort_no");
            if (CollectionUtils.isEmpty(modules)) {
                continue;
            }
            collectModule.addAll(modules);
        }
        List<ProjectModuleInfoBo> projectModuleInfoBos = BeanMapperUtils.copyProperties(collectModule, ProjectModuleInfoBo.class);
        //获取所有项数据
        for (ProjectModuleInfoBo module : projectModuleInfoBos) {
            EnterpriseProjectNodeSetting settingParam = new EnterpriseProjectNodeSetting();
            settingParam.setProjectId(project);
            settingParam.setDeleteFlag(YesOrNo._0.getCode());
            settingParam.setNodeLevel(ProjectNodeLevelEnum.LEVEL_2.getLevel());
            settingParam.setParentNodeId(module.getPlanNodeId());
            List<SleuthCheckProjectNodeSetting> items = projectNodeSettingService.selectList(settingParam, "sort_no");
            if (CollectionUtils.isEmpty(items)) {
                continue;
            }

            List<ProjectItemInfoBo> projectItemInfoBos = new ArrayList<>();
            for (SleuthCheckProjectNodeSetting item : items) {

                if (!StringUtils.isEmpty(item.getRuleConfig())) {
                    PlanNode2Setting planNode2Setting = JsonUtil.toBean(item.getRuleConfig(), PlanNode2Setting.class);
                    List<String> ruleConditionCodeMap = planNode2Setting.getRuleConfigs().stream().map(ItemRuleConfig::getRuleConditionCode).collect(Collectors.toList());
                    //过滤没有实测值的项数据
                    if (!ruleConditionCodeMap.contains(PlanNodeItemRuleConditionEnum.SCvsBZ.name()) && !ruleConditionCodeMap.contains(PlanNodeItemRuleConditionEnum.SCvsJH.name())) {
                        continue;
                    }
                    //获取所有实测值
                    List<String> szValueNameList = planNode2Setting.getRuleConfigs().stream().map(ItemRuleConfig::getSzValueName).collect(Collectors.toList());
                    ProjectItemInfoBo projectItemInfoBo = BeanMapperUtils.copyProperties(item, ProjectItemInfoBo.class);
                    projectItemInfoBo.setSzValueNameList(szValueNameList);
                    projectItemInfoBo.setConditionCode(String.valueOf(item.getProjectNodeSettingId()));
                    projectItemInfoBos.add(projectItemInfoBo);
                }
            }
            module.setProjectItemInfoLists(projectItemInfoBos);
        }

        return projectModuleInfoBos;
    }

    //查询父级 节点信息
    private SleuthCheckProjectNodeSetting queryProjectNodeSetting(SleuthCheckProjectNodeSetting param) {
        SleuthCheckProjectNodeSetting nodeSetting = new SleuthCheckProjectNodeSetting();
        nodeSetting.setDeleteFlag(YesOrNo._0.getCode());
        nodeSetting.setProjectId(param.getProjectId());
        nodeSetting.setPlanNodeId(param.getParentNodeId());
        return projectNodeSettingService.selectOne(nodeSetting);
    }


    /**
     * 查询已生效和已失效的实例
     *
     * @param projectCmd
     * @return
     */
    @Override
    public PagedResultVo<LinkedProjectInfoBo> linkedProject(PlanLinkedProjectCmd projectCmd) {
        projectCmd.setStateList(Lists.newArrayList(ProjectStateEnum.VALID.getCode(), ProjectStateEnum.INVALID.getCode()));
        Page<SleuthCheckProject> projectPage = sleuthCheckProjectService.pageList(projectCmd);
        if (projectPage.isEmpty()) {
            return new PagedResultVo<>(projectPage, Lists.newArrayList());
        }
        List<Long> enterpriseIds = projectPage.getResult().stream().map(x -> x.getEnterpriseId()).distinct().collect(Collectors.toList());
        Map<Long, String> enterpriseIdMapName = enterpriseHandler.queryEnterpriseInfoByIds(enterpriseIds).stream().collect(Collectors.toMap(item -> item.getEnterpriseId(), item -> item.getEnterpriseName(), (k1, k2) -> k1));
        Map<Long, Integer> entIdMapStatus = authorizationService.selectByEntIds(enterpriseIds)
                .stream().collect(Collectors.toMap(x -> x.getEnterpriseId(), x -> x.getAuthStatus(), (k1, k2) -> k1));
        List<LinkedProjectInfoBo> infoBoList = projectPage.getResult().stream().map(item -> {
            LinkedProjectInfoBo projectInfoBo = BeanMapperUtils.copyProperties(item, LinkedProjectInfoBo.class);
            projectInfoBo.setEnterpriseName(enterpriseIdMapName.getOrDefault(item.getEnterpriseId(), ""));
            Boolean authed = entIdMapStatus.getOrDefault(item.getEnterpriseId(), -1) == AuthorizationStateEnum.BE_AUTHORIZED.getType();
            projectInfoBo.setAuthed(authed);
            return projectInfoBo;
        }).collect(Collectors.toList());

        PagedResultVo<LinkedProjectInfoBo> pagedResultVo = new PagedResultVo(projectPage, infoBoList);
        return pagedResultVo;
    }


    private void invalidProject(Long projectId) {
        SleuthCheckProject update = new SleuthCheckProject();
        update.setState(ProjectStateEnum.INVALID.getCode());
        update.setProjectId(projectId);
        sleuthCheckProjectService.update(update);
    }

    /**
     * 方案关联实例列表，
     * 实例reset
     *
     * @param projectHandleCmd
     */
    @Override
    @Transactional
    public void autoCreateProject(ProjectHandleCmd projectHandleCmd) {
        logger.info("autoCreateProject param:{}", JsonUtil.toJson(projectHandleCmd));
        if (CollectionUtils.isEmpty(projectHandleCmd.getProjectInfos())) {
            return;
        }
        Boolean flag = projectHandleCmd.getProjectInfos().stream().anyMatch(x -> x.getProjectId() == null || StringUtils.isEmpty(x.getProjectUniqueCode()) || x.getEnterpriseId() == null);
        if (flag) {
            throw new ServiceException("实例参数不全", Level.INFO);
        }
        SleuthCheckPlan checkPlan = checkPlanService.oneByPlanId(projectHandleCmd.getPlanId());
        if (Objects.isNull(checkPlan)) {
            throw new ServiceException("方案查询异常", Level.INFO);
        }
        if (checkPlan.getState() != PlanStateEnum.VALID.getCode()) {
            throw new ServiceException("方案不是已生效状态", Level.INFO);
        }
        List<String> projectCodes = projectHandleCmd.getProjectInfos().stream().map(x -> x.getProjectUniqueCode())
                .collect(Collectors.toList());
        List<Long> entIds = projectHandleCmd.getProjectInfos().stream().map(x -> x.getEnterpriseId()).collect(Collectors.toList());
        List<Long> selectProjectIds = projectHandleCmd.getProjectInfos().stream().map(x -> x.getProjectId()).collect(Collectors.toList());

        SleuthCheckProject queryParam = new SleuthCheckProject();
        queryParam.setPlanUniqueCode(checkPlan.getPlanUniqueCode());
        queryParam.setCategoryUniqueCode(checkPlan.getCategoryUniqueCode());
        queryParam.setDeleteFlag(YesOrNo._0.getCode());
        queryParam.setAchieveParty(ProjectAchievePartyEnum.YGS.getCode());

        List<SleuthCheckProject> queryList = sleuthCheckProjectService.selectList(queryParam);
        //删除供应商草稿状态的实例
        List<Long> preValidIds = queryList.stream().filter(x -> x.getState() == ProjectStateEnum.PRE_VALID.getCode())
                .filter(x -> entIds.contains(x.getEnterpriseId()))
                .map(x -> x.getProjectId()).collect(Collectors.toList());
        sleuthCheckProjectService.deleteByProjectIds(preValidIds);

        List<SleuthCheckProject> projectList = queryList.stream()
                .filter(x -> x.getState() == ProjectStateEnum.VALID.getCode() || x.getState() == ProjectStateEnum.INVALID.getCode())
                .filter(x -> entIds.contains(x.getEnterpriseId()))
                .filter(x -> projectCodes.contains(x.getProjectUniqueCode()))
                .collect(Collectors.groupingBy(x -> String.valueOf(x.getEnterpriseId())))
                .entrySet()
                .stream()
                .map(itemEntry -> itemEntry.getValue().stream().sorted(Comparator.comparing(SleuthCheckProject::getPublishTime).reversed()).findFirst().orElse(null))
                .collect(Collectors.toList());

        //选中的企业下的其他实例
        Map<String, Set<String>> entIdOtherProjectCodes = queryList.stream()
                .filter(x -> x.getState() == ProjectStateEnum.VALID.getCode())
                .filter(x -> entIds.contains(x.getEnterpriseId()))
                .filter(x -> !projectCodes.contains(x.getProjectUniqueCode()))
                .collect(Collectors.groupingBy(item -> String.valueOf(item.getEnterpriseId()), Collectors.mapping(item -> item.getProjectUniqueCode(), Collectors.toSet())));

        projectList.forEach(itemProject -> {
            if (itemProject.getState() == ProjectStateEnum.VALID.getCode()) {
                //生效的变成失效
                invalidProject(itemProject.getProjectId());
            }
            String key = String.valueOf(itemProject.getEnterpriseId());
            Boolean otherProjectFlag = entIdOtherProjectCodes.containsKey(key) && !entIdOtherProjectCodes.get(key).contains(itemProject.getProjectUniqueCode());
            if (otherProjectFlag) {
                logger.info("itemProject not need create new project:{}", JsonUtil.toJson(itemProject));
                return;
            }
            //只同步供应商的数据
            SleuthProjectInitCmd projectInitCmd = new SleuthProjectInitCmd();
            projectInitCmd.setCategoryUniqueCode(itemProject.getCategoryUniqueCode());
            projectInitCmd.setPlanId(checkPlan.getPlanId());
            projectInitCmd.setPlanUniqueCode(checkPlan.getPlanUniqueCode());
            projectInitCmd.setProjectName(itemProject.getProjectName());
            projectInitCmd.setAchieveParty(ProjectAchievePartyEnum.YGS.getCode());
            //新的实例
            Long newProjectId = intData(projectInitCmd, itemProject.getEnterpriseId());

            handleNewProjectItemSelected(itemProject.getProjectId(), newProjectId);

            checkProjectAppService.publishTest(newProjectId);
        });

    }

    /**
     * 删除企业下和当前实例不是统一code的名称相同的草稿实例
     *
     * @param project
     */
    private void deleteOtherProject(SleuthCheckProject project) {
        SleuthCheckProject otherProject = new SleuthCheckProject();
        otherProject.setProjectName(project.getProjectName());
        otherProject.setEnterpriseId(project.getEnterpriseId());
        otherProject.setCategoryUniqueCode(project.getCategoryUniqueCode());
        otherProject.setState(ProjectStateEnum.PRE_VALID.getCode());
        otherProject.setDeleteFlag(YesOrNo._0.getCode());
        SleuthCheckProject queryProject = sleuthCheckProjectService.selectOne(otherProject);
        if (Objects.nonNull(queryProject) && !queryProject.getProjectUniqueCode().equals(project.getProjectUniqueCode())) {
            deleteProject(queryProject.getProjectId(), null);
        }
    }

    /**
     * 处理实例质检项是否必检
     *
     * @param preProjectId
     * @param curProjectId
     */
    private void handleNewProjectItemSelected(Long preProjectId, Long curProjectId) {
        List<SleuthCheckProjectNodeSetting> settingList = projectNodeSettingService.selectNodeListByProjectIds(Lists.newArrayList(preProjectId, curProjectId))
                .stream().filter(x -> x.getNodeLevel() == ProjectNodeLevelEnum.LEVEL_2.getLevel()).collect(Collectors.toList());
        //之前实例中节点选检信息
        Map<String, ProjectNode2Setting> preProjectNodeMap = settingList.stream().filter(x -> x.getProjectId().compareTo(preProjectId) == 0)
                .collect(Collectors.toMap(item -> item.getNodeName(), item -> JsonUtil.toBean(item.getRuleConfig(), ProjectNode2Setting.class), (k1, k2) -> k1));

        List<SleuthCheckProjectNodeSetting> curProjectNodeList = settingList.stream().filter(item -> item.getProjectId().compareTo(curProjectId) == 0).collect(Collectors.toList());

        List<SleuthCheckProjectNodeSetting> updateList = curProjectNodeList.stream().map(node -> {
            //老实例的节点配置
            ProjectNode2Setting preNode2Setting = preProjectNodeMap.get(node.getNodeName());
            //当前节点的配置
            ProjectNode2Setting updateSetting = JsonUtil.toBean(node.getRuleConfig(), ProjectNode2Setting.class);
            SleuthCheckProjectNodeSetting update = new SleuthCheckProjectNodeSetting();
            update.setProjectNodeSettingId(node.getProjectNodeSettingId());
            if (Objects.nonNull(preNode2Setting)) {
                //新实例的节点配置
                Integer selected1 = preNode2Setting.getSelected() == 0 ? 0 : (updateSetting.getRequired() == 0 ? 0 : 1);
                updateSetting.setSelected(selected1);
                update.setRuleConfig(JsonUtil.toJson(updateSetting));
            } else {
                //
                Integer selected = updateSetting.getRequired() == 0 ? 0 : 1;
                updateSetting.setSelected(selected);
                update.setRuleConfig(JsonUtil.toJson(updateSetting));
            }
            return update;
        }).filter(Objects::nonNull).collect(Collectors.toList());

        if (CollectionUtils.isEmpty(updateList)) {
            return;
        }

        projectNodeSettingService.updateList(updateList);
    }


    private void checkProjectAuthorization(Long eid) {
        SleuthCheckProjectAuthorization authorization = new SleuthCheckProjectAuthorization();
        authorization.setDeleteFlag(YesOrNo._0.getCode());
        authorization.setEnterpriseId(eid);
        SleuthCheckProjectAuthorization resultAuthorization = authorizationService.selectOne(authorization);
        if (Objects.isNull(resultAuthorization)) {
            throw new ServiceException("该企业未授权");
        }
        if (resultAuthorization.getAuthStatus() == AuthorizationStateEnum.Under_AUTHORIZED.getType()) {
            throw new ServiceException("该企业授权状态在申请中");
        }
    }


    @Override
    public Long enterpriseAuth(EnterpriseInfoModel infoModel, Boolean specialFlag) {
        if (Objects.isNull(infoModel)) {
            return 0L;
        }
        Map<String, SleuthCheckProjectAuthorization> entIdMapAuthInfo = authorizationService.selectByEntIds(Lists.newArrayList(infoModel.getEnterpriseId()))
                .stream().collect(Collectors.toMap(x -> String.valueOf(x.getEnterpriseId()), x -> x, (k1, k2) -> k1));
        if (entIdMapAuthInfo.containsKey(String.valueOf(infoModel.getEnterpriseId()))) {
            throw new ServiceException(infoModel.getEnterpriseName() + "已完成或已发起签署，无法重复发起", Level.INFO);
        }
        ContractInfoModel contractInfoModel = contractHandler.createGelContract(infoModel.getEnterpriseId(), infoModel.getEnterpriseName(), specialFlag);
        if (Objects.isNull(contractInfoModel)) {
            throw new ServiceException("合同签署失败", Level.INFO);
        }

        SleuthCheckProjectAuthorization authorization = new SleuthCheckProjectAuthorization();
        authorization.setProjectAuthorizationId(snowflakeHandler.nextId());
        authorization.setEnterpriseId(infoModel.getEnterpriseId());
        authorization.setAuthStatus(AuthorizationStateEnum.Under_AUTHORIZED.getType());
        authorization.setContractId(contractInfoModel.getContractId());
        authorization.setContractCode(contractInfoModel.getContractCode());
        authorization.setContractName(contractInfoModel.getContractName());
        authorization.setContractCategory(0L);
        authorization.setDeleteFlag(YesOrNo._0.getCode());

        authorizationService.insert(authorization);
        //发送待办
        notify(infoModel.getEnterpriseId(), authorization.getProjectAuthorizationId());
        return authorization.getProjectAuthorizationId();
    }

    /**
     * 发送代办
     *
     * @param eid
     * @param serviceId
     */
    private void notify(Long eid, Long serviceId) {
        Integer identity = 1;
        String notifyUrl = apolloConfigUtil.getPcHostAddress() + String.format(AGREEMENT_CENTER_LIST_NOTIFY_PC_TODO_URL, eid, identity);
        try {
            logger.info("notify url:{}", notifyUrl);
            sendStagingMsgHandler.sendAuthProject(eid, notifyUrl, serviceId);
        } catch (Exception e) {
            logger.info("notify fail", e);
        }
    }


    @Override
    public List<EnterpriseInfoModel> queryAuthEnterpriseInfo() {
        SleuthCheckProjectAuthorization param = new SleuthCheckProjectAuthorization();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setAuthStatus(AuthStatusEnum.AUTHORIZE.getCode());
        List<SleuthCheckProjectAuthorization> authorizations = authorizationService.selectList(param);
        if (CollectionUtils.isEmpty(authorizations)) {
            return Lists.newArrayList();
        }
        //获取已授权企业ID
        List<Long> eids = authorizations.stream().map(x -> x.getEnterpriseId()).collect(Collectors.toList());
        //根据企业ID查询企业相关信息
        List<EnterpriseIdNameDubboVO> enterpriseIdNameDubboVOS = enterpriseHandler.queryEnterpriseInfoByIds(eids);
        List<EnterpriseInfoModel> enterpriseInfoModels = BeanMapperUtils.copyProperties(enterpriseIdNameDubboVOS, EnterpriseInfoModel.class);
        return enterpriseInfoModels;
    }
}
