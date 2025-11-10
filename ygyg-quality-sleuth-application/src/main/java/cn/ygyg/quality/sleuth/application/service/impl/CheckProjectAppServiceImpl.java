package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectAppService;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectItemRuleAppService;
import cn.ygyg.quality.sleuth.application.service.api.ScheduleAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.BatchRelProject;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckPlanCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectNode1Setting;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.trace.client.dto.vo.GoodsBatchNoVo;
import com.github.pagehelper.Page;
import com.google.common.collect.Sets;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.event.Level;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 18:14
 * @menu
 */
@Service
public class CheckProjectAppServiceImpl implements CheckProjectAppService {
    @Autowired
    private SleuthCheckProjectService checkProjectService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private EnterpriseEquipmentService equipmentService;
    @Autowired
    private EnterpriseHandler enterpriseHandler;
    @Resource
    private SleuthCheckPlanService planService;

    @Resource
    private SleuthCheckProjectIotNodeService iotNodeService;

    @Resource
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private SleuthCheckPlanNodeSettingService planNodeSettingService;

    @Resource
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;

    @Resource
    private CheckProjectItemRuleAppService projectItemRuleAppService;

    @Autowired
    private BrainProjectProductionBatchRelService productionBatchRelService;

    @Resource
    private QualityTraceHandler qualityTraceHandler;

    @Resource
    private ScheduleAppService scheduleAppService;

    @Autowired
    private CheckProjectAppService checkProjectAppService;

    @Autowired
    private SleuthCheckProjectAuthorizationService authorizationService;

    @Override
    public PagedResultVo<CheckProjectSearchBo> checkProjectSearch(CheckProjectSearchCmd checkProjectSearchCmd) {
        /**
         * 注意：
         * 如果不通过状态过滤，则不展示已失效的数据
         */
        CheckProjectCmd checkProjectCmd = BeanMapperUtils.copyProperties(checkProjectSearchCmd, CheckProjectCmd.class);
        if (checkProjectSearchCmd.getType() == YesOrNo._1.getCode()) {
            checkProjectCmd.setEid(LocalContext.getEid());
        }
        Page<CheckProjectBo> checkProjectBoPage = checkProjectService.checkProjectSearch(checkProjectCmd);
        if (CollectionUtils.isEmpty(checkProjectBoPage.getResult())) {
            return PageConverter.pagedResult(checkProjectSearchCmd.getPageNum(), checkProjectSearchCmd.getPageSize());
        }
        List<CheckProjectSearchBo> checkProjectSearchBos = BeanMapperUtils.copyProperties(checkProjectBoPage.getResult(), CheckProjectSearchBo.class);
        //通过类目codes获取类目名称全路径
        List<String> codes = checkProjectSearchBos.stream().map(CheckProjectSearchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        //查询已部署生产批次量
        List<Long> projectIds = checkProjectSearchBos.stream().map(CheckProjectSearchBo::getProjectId).collect(Collectors.toList());
        List<DeployCountBo> deployCountBos = new ArrayList<>();
        if (!CollectionUtils.isEmpty(projectIds)) {
            deployCountBos = productionBatchRelService.queryDeployCount(projectIds);
        }
        Map<Long, Integer> deployCountMap = new HashMap<>();
        if (!CollectionUtils.isEmpty(deployCountBos)) {
            deployCountMap = deployCountBos.stream().collect(Collectors.toMap(a -> a.getProjectId(), b -> b.getDeployCount()));
        }
        Map<Long, Integer> finalDeployCountMap = deployCountMap;
        checkProjectSearchBos.stream().forEach(x -> {
            Date date = DateUtil.parseToDate(x.getCreateTime(), DateUtil.FMT_DEFAULT_DATATIME);
            x.setCreateTime(DateUtil.format(date, DateUtil.FMT_DEFAULT_DATATIME));
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();
            if (x.getAchieveParty() == ProjectAchievePartyEnum.CGS.getCode()) {
                x.setAuthStatus(AuthorizationStateEnum.BE_AUTHORIZED.getType());
            }
            if (optFirst.isPresent()) {
                x.setCategoryName(optFirst.get().getCategoryName());
            }
            if (x.getEnterpriseId() != null) {
                x.setEnterpriseName(enterpriseHandler.getEntName(x.getEnterpriseId()));
            }
            x.setDeployCount(finalDeployCountMap.get(x.getProjectId()) == null ? 0 : finalDeployCountMap.get(x.getProjectId()));
        });

        //封装返回
        PagedResultVo<CheckProjectSearchBo> checkPlanSearchBos = new PagedResultVo<>(checkProjectBoPage, checkProjectSearchBos);
        checkPlanSearchBos.setTotal(checkProjectBoPage.getTotal());
        return checkPlanSearchBos;
    }

    @Override
    public EnterpriseEquipmentInfoBo queryEquipmentDetails(Long enterpriseEquipmentId) {
        EnterpriseEquipment equipment = equipmentService.selectById(enterpriseEquipmentId);
        EnterpriseEquipmentInfoBo equipmentInfoBo = BeanMapperUtils.copyProperties(equipment, EnterpriseEquipmentInfoBo.class);
        //日期转换为String
        equipmentInfoBo.setDate(DateUtil.getFormatDate(equipmentInfoBo.getPublishDate(), DateUtils.FMT_DEFAULT_DATA));
        return equipmentInfoBo;
    }


    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public long iotNodeSave(ProjectIotSaveCmd cmd) {
        // 验证实例是否可用，以及对应的锁版本是否可行
        this.checkIotNodeParam(cmd.getIotNodes(), false);
        // 验证当前方案是否可以保存或发布
        SleuthCheckProject project = this.checkProjectAndGet(cmd.getProjectId());
        // 机型接单更新
        this.iotNodeSave_1(cmd);
        // 更新项目版本
        //this.checkProjectService.lockIncr(project.getProjectId(), project.getGlobalLock());
        // 返回值
        return project.getProjectId();
    }

    /**
     * private iot node save
     *
     * @param cmd cmd
     */
    private void iotNodeSave_1(ProjectIotSaveCmd cmd) {
        // 获取旧的节点
        List<SleuthCheckProjectIotNode> oldNodeList = this.iotNodeService.queryIotNodeByProjectId(cmd.getProjectId());
        Map<String, SleuthCheckProjectIotNode> oldNodeMap = Optional.ofNullable(oldNodeList).orElse(Lists.newArrayList())
                .stream().collect(Collectors.toMap(k -> k.getIotNodeId() + "@" + k.getIotNodeLevel(), v -> v));
        // 计算节点
        List<SleuthCheckProjectIotNode> updateList = Lists.newArrayList();
        List<SleuthCheckProjectIotNode> insertList = Lists.newArrayList();
        this.handlerIotNodes(cmd.getIotNodes(), 0L, cmd.getProjectId(), oldNodeMap, updateList, insertList);
        // 删除
        if (!oldNodeMap.isEmpty()) {
            List<SleuthCheckProjectIotNode> delList = oldNodeMap.values().stream()
                    .filter(f -> !f.getIotNodeLevel().equals(ProjectIotNodeLevelEnum.LEVEL_0.getLevel()))
                    .map(iotNode -> {
                        SleuthCheckProjectIotNode del = new SleuthCheckProjectIotNode();
                        del.setIotNodeId(iotNode.getIotNodeId());
                        del.setDeleteFlag(YesOrNo._1.getCode());
                        del.setUpdateByUserId(LocalContext.getUserId());
                        del.setUpdateByEnterpriseId(LocalContext.getEid());
                        return del;
                    }).collect(Collectors.toList());

            if (!delList.isEmpty()) {
                this.iotNodeService.updateList(delList);
            }
        }
        // 修改
        if (!updateList.isEmpty()) this.iotNodeService.updateList(updateList);
        // 新增
        if (!insertList.isEmpty()) this.iotNodeService.insertList(insertList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public long publish(ProjectPublishCmd cmd) {
        // 验证实例是否可用，以及对应的锁版本是否可行
        this.checkIotNodeParam(cmd.getIotNodes(), true);
        // 获取实例
        SleuthCheckProject project = this.checkProjectAndGet(cmd.getProjectId());
        if (cmd.getSource() == YesOrNo._0.getCode() && project.getAchieveParty() != ProjectAchievePartyEnum.CGS.getCode()) {
            checkProjectAuthorization(project.getEnterpriseId());
        }
        // 验证所有二级节点是否设置了setting，22-12-21根据李想需求，删除判断二级节点setting 设置
        /*List<SleuthCheckProjectNodeSetting> settings = this.projectNodeSettingService.listByProjectIdAndLevel(project.getProjectId(), PlanNodeLevelEnum.LEVEL_1.getLevel());
        Optional<SleuthCheckProjectNodeSetting> notSetting = settings.stream()
                .filter(f -> f.getNodeLevel().equals(PlanNodeLevelEnum.LEVEL_1.getLevel()) && f.getNodeType().equals(PlanNodeTypeEnum.LABORATORY.getType()))
                .filter(f -> isNotSetRule(f.getRuleConfig())).findAny();
        if (notSetting.isPresent()) {
            throw new ServiceException("场景下有模块未配置质控规则，请完善规则配置", Level.INFO);
        }*/
        // 获取旧的最大的版本
        List<SleuthCheckProject> allProjectVersion = this.checkProjectService.findByProjectUniqueCode(project.getProjectUniqueCode());
        Optional<SleuthCheckProject> max = allProjectVersion.stream().filter(f -> !f.getProjectId().equals(project.getProjectId())).max(Comparator.comparingInt(SleuthCheckProject::getDataVersion));
        // 如果不为空，则进行版本更新
        if (max.isPresent()) {
            // 跟新旧版本为无效
            this.updateProjectOfState(max.get().getProjectId(), ProjectStateEnum.INVALID);
        }

        // iot设备保存
        this.iotNodeSave_1(cmd);

        // 更新当前实例为发布状态
        this.updateProjectOfState(project.getProjectId(), ProjectStateEnum.VALID);

        // 更新项目版本
        //this.checkProjectService.lockIncr(project.getProjectId(), project.getGlobalLock());

        checkProjectAppService.selectedSave(cmd.getProjectId(), cmd.getSelectedProjectNodeSettingIds(), false, YesOrNo._1.getCode());

        // 调用宋迪方法
        this.projectItemRuleAppService.create(project.getProjectId());

        // 自动创建排产计划关联
        this.projectRelBatch(project);


        // 返回ID
        return project.getProjectId();
    }

    public long publishTest(Long projectId) {

        // 获取实例
        SleuthCheckProject project = this.checkProjectService.selectById(projectId);

        // 获取旧的最大的版本
        List<SleuthCheckProject> allProjectVersion = this.checkProjectService.findByProjectUniqueCode(project.getProjectUniqueCode());
        Optional<SleuthCheckProject> max = allProjectVersion.stream().filter(f -> !f.getProjectId().equals(project.getProjectId())).max(Comparator.comparingInt(SleuthCheckProject::getDataVersion));
        // 如果不为空，则进行版本更新
        if (max.isPresent()) {
            // 跟新旧版本为无效
            this.updateProjectOfState(max.get().getProjectId(), ProjectStateEnum.INVALID);
        }


        // 更新当前实例为发布状态
        this.updateProjectOfState(project.getProjectId(), ProjectStateEnum.VALID);


        // 调用宋迪方法
        this.projectItemRuleAppService.create(project.getProjectId());


        // 返回ID
        return project.getProjectId();
    }


    /**
     * 实例关林批次
     *
     * @param project 项目
     */
    private void projectRelBatch(SleuthCheckProject project) {
        // 调用查询批次信息
        List<GoodsBatchNoVo> batchList = qualityTraceHandler.queryBatchNoList(project.getEnterpriseId(), project.getCategoryUniqueCode());
        // 如果返回不为空，则进行批次关联
        if (!CollectionUtils.isEmpty(batchList)) {
            LocalDateTime minDate = LocalDateTime.now().minusDays(1).with(LocalTime.MAX);
            List<BatchRelProject> batchRelList = batchList.stream().filter(x -> (x.getProductionDate() != null && minDate.isBefore(DateUtils.Date2LocalDateTime(x.getProductionDate()))))
                    .map(x -> new BatchRelProject(x.getGoodsCode(), x.getProductionBatchId(), x.getBatchNo(), x.getProductionDate()))
                    .collect(Collectors.toList());
            // 代用自动关联
            this.scheduleAppService.createBatchRelProjectOfAutomatic(project.getProjectId(), project.getCategoryUniqueCode(), project.getEnterpriseId(), batchRelList, true, null);
        }
    }

    /**
     * 没有设置规则
     *
     * @param ruleConfig 规则配置
     * @return boolean
     */
    private boolean isNotSetRule(String ruleConfig) {
        if (StringUtils.isBlank(ruleConfig)) {
            return true;
        }
        ProjectNode1Setting setting = JsonUtil.toBean(ruleConfig, ProjectNode1Setting.class);
        if (setting == null || CollectionUtils.isEmpty(setting.getSampleNumRules())) {
            return true;
        }
        return false;
    }

    /**
     * 更新项目状态
     *
     * @param projectId 项目id
     */
    private void updateProjectOfState(long projectId, ProjectStateEnum state) {
        SleuthCheckProject update = new SleuthCheckProject();
        update.setProjectId(projectId);
        update.setUpdateByEnterpriseId(LocalContext.getEid());
        update.setUpdateByUserId(LocalContext.getUserId());
        update.setState(state.getCode());
        if (ProjectStateEnum.INVALID.getCode() == state.getCode()) {
            update.setLatestFlag(YesOrNo._0.getCode());
        }
        if (ProjectStateEnum.VALID.getCode() == state.getCode()) {
            update.setLatestFlag(YesOrNo._1.getCode());
            update.setPublishTime(new Date());
        }
        this.checkProjectService.update(update);
    }


    /**
     * 处理iot节点
     * -- 只处理第一层以下的
     *
     * @param nodes      点了点头
     * @param updateList 更新列表
     * @param insertList 插入列表
     */
    private void handlerIotNodes(List<ProjectIotNodeCmd> nodes, Long parentNodeId, Long projectId,
                                 Map<String, SleuthCheckProjectIotNode> oldNodeMap,
                                 List<SleuthCheckProjectIotNode> updateList,
                                 List<SleuthCheckProjectIotNode> insertList) {
        if (CollectionUtils.isEmpty(nodes)) return;
        int index = 0;
        for (ProjectIotNodeCmd node : nodes) {
            if (ProjectIotNodeLevelEnum.LEVEL_0.getLevel() == node.getIotNodeLevel()
                    && oldNodeMap.remove(node.getIotNodeId() + "@" + node.getIotNodeLevel()) == null) {
                throw new ServiceException("当前场景不属于该实例");
            }
            // 处理非第一层的列表
            if (ProjectIotNodeLevelEnum.LEVEL_0.getLevel() != node.getIotNodeLevel()) {
                SleuthCheckProjectIotNode entity = new SleuthCheckProjectIotNode();
                entity.setSortNo(index);
                entity.setUpdateByUserId(LocalContext.getUserId());
                entity.setUpdateByEnterpriseId(LocalContext.getEid());
                // 如果存在，则进行更新
                if (oldNodeMap.remove(node.getIotNodeId() + "@" + node.getIotNodeLevel()) != null) {
                    entity.setIotNodeId(node.getIotNodeId());
                    entity.setBizCode(node.getBizCode());
                    entity.setBizName(node.getBizName());
                    updateList.add(entity);
                } else {
                    BeanMapperUtils.copyProperties(node, entity);
                    entity.setIotNodeId(this.snowflakeHandler.nextId());
                    entity.setIotNodeName(node.getBizName());
                    entity.setPlanNodeId(0L);
                    entity.setParentNodeId(parentNodeId);
                    entity.setProjectId(projectId);
                    entity.setCreateByUserId(LocalContext.getUserId());
                    entity.setCreateByEnterpriseId(LocalContext.getEid());
                    entity.setDeleteFlag(YesOrNo._0.getCode());
                    insertList.add(entity);
                }
                // 赋值父级ID
                this.handlerIotNodes(node.getChildren(), entity.getIotNodeId(), projectId, oldNodeMap, updateList, insertList);
            } else {
                this.handlerIotNodes(node.getChildren(), node.getIotNodeId(), projectId, oldNodeMap, updateList, insertList);
            }
            index++;
        }
    }

    /**
     * 验证实例并返回
     *
     * @param projectId 项目id
     * @return {@link SleuthCheckProject}
     */
    private SleuthCheckProject checkProjectAndGet(Long projectId) {
        SleuthCheckProject project = this.checkProjectService.selectById(projectId);
        if (project == null
                || project.getDeleteFlag().equals(YesOrNo._1.getCode())) {
            throw new ServiceException("当前实例不存在或已被删除");
        }
        if (!project.getState().equals(ProjectStateEnum.PRE_VALID.getCode())) {
            throw new ServiceException("当前实例非待生效状态");
        }
        return project;

    }

    /**
     * 检查物联网节点参数
     *
     * @param nodes    节点
     * @param isCommit 是否是提交
     */
    private void checkIotNodeParam(List<ProjectIotNodeCmd> nodes, boolean isCommit) {
        if (CollectionUtils.isEmpty(nodes)) {
            return;
        }
        Set<String> bizCode = Sets.newHashSet();
        for (ProjectIotNodeCmd node : nodes) {
            if (ProjectIotNodeLevelEnum.LEVEL_0.getLevel() == node.getIotNodeLevel()
                    && (node.getIotNodeId() == null || node.getIotNodeId() == 0)) {
                throw new ServiceException("当前场景节点ID为空", Level.INFO);
            }
            // 验证是否重复
            if (ProjectIotNodeLevelEnum.LEVEL_0.getLevel() != node.getIotNodeLevel()
                    && !bizCode.add(node.getBizCode() + "@" + node.getBizName())) {
                if (ProjectIotNodeLevelEnum.LEVEL_1.getLevel() == node.getIotNodeLevel()) {
                    throw new ServiceException("场景下物联设备重复", Level.INFO);
                }
                if (ProjectIotNodeLevelEnum.LEVEL_2.getLevel() == node.getIotNodeLevel()) {
                    throw new ServiceException("物联设备下实测值重复", Level.INFO);
                }
            }
            if (ProjectIotNodeLevelEnum.LEVEL_0.getLevel() != node.getIotNodeLevel()
                    && (StringUtils.isBlank(node.getBizCode()) || StringUtils.isBlank(node.getBizName()))) {
                throw new ServiceException("物联设备实测值数据不完整，请完善", Level.INFO);
            }

            if (isCommit && ProjectIotNodeLevelEnum.LEVEL_0.getLevel() == node.getIotNodeLevel() && CollectionUtils.isEmpty(node.getChildren())) {
                throw new ServiceException("场景下未配置物联设备，请完善", Level.INFO);
            }
            // 进行递归调用
            this.checkIotNodeParam(node.getChildren(), isCommit);
        }
    }

    @Override
    public List<EnterpriseEquipmentBo> selectEquipmentsByEid(Long eid) {
        List<EnterpriseEquipment> equipments = equipmentService.selectEquipmentsByEid(eid);
        List<EnterpriseEquipmentBo> boList = Lists.newArrayList();
        if (CollectionUtils.isEmpty(equipments)) return boList;
        equipments.forEach(k ->
                boList.add(new EnterpriseEquipmentBo(k.getEnterpriseEquipmentId(), k.getEquipmentCode(), k.getEquipmentName()))
        );
        return boList;
    }

    @Override
    public PagedResultVo<ProjectPlanSearchBo> projectPlanSearch(ProjectPlanSearchCmd projectPlanSearchCmd) {

        Long eid = projectPlanSearchCmd.getEid() == null ? LocalContext.getEid() : projectPlanSearchCmd.getEid();

        CheckPlanCmd checkPlanCmd = BeanMapperUtils.copyProperties(projectPlanSearchCmd, CheckPlanCmd.class);
        checkPlanCmd.setState(PlanStateEnum.VALID.getCode());
        Page<CheckPlanBo> sleuthCheckPlanPage = planService.searchProjectPlanList(checkPlanCmd);
        if (CollectionUtils.isEmpty(sleuthCheckPlanPage.getResult())) {
            return PageConverter.pagedResult(projectPlanSearchCmd.getPageNum(), projectPlanSearchCmd.getPageSize());
        }
        List<ProjectPlanSearchBo> projectPlanSearchBos = BeanMapperUtils.copyProperties(sleuthCheckPlanPage.getResult(), ProjectPlanSearchBo.class);

        //部署供应商数量
        List<String> planUniqueCodes = sleuthCheckPlanPage.getResult().stream().map(CheckPlanBo::getPlanUniqueCode).collect(Collectors.toList());
        List<ProjectPlanBo> projectPlanBos = checkProjectService.querySupplierObject(planUniqueCodes, projectPlanSearchCmd.getAchieveParty());
        Map<String, Integer> countMap = projectPlanBos.stream().collect(Collectors.toMap(a -> a.getPlanUniqueCode(), b -> b.getSupplierCount(), (k1, k2) -> k1));
        //申请状态
        SleuthCheckProject project = new SleuthCheckProject();
        project.setDeleteFlag(YesOrNo._0.getCode());
        //project.setState(ProjectStateEnum.VALID.getCode());
        project.setAchieveParty(projectPlanSearchCmd.getAchieveParty());
        project.setEnterpriseId(eid);
        List<SleuthCheckProject> sleuthCheckProjects = checkProjectService.selectList(project);
        //获取本企业引用的所有方案id(过滤已失效的状态)
        List<String> usedPlanCodes = new ArrayList<>();
        if (!CollectionUtils.isEmpty(sleuthCheckProjects)) {
            usedPlanCodes = sleuthCheckProjects.stream().filter(a -> a.getState() != ProjectStateEnum.INVALID.getCode()).map(SleuthCheckProject::getPlanUniqueCode).distinct().collect(Collectors.toList());
        }
        //通过类目codes获取类目名称全路径
        List<String> codes = projectPlanSearchBos.stream().map(ProjectPlanSearchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);

        //组装数据
        List<String> finalUsedPlanCodes = usedPlanCodes;
        projectPlanSearchBos.stream().forEach(x -> {
            if (countMap.get(x.getPlanUniqueCode()) == null) {
                x.setSupplierCount(YesOrNo._0.getCode());
            } else {
                x.setSupplierCount(countMap.get(x.getPlanUniqueCode()));
            }
            if (finalUsedPlanCodes.contains(x.getPlanUniqueCode())) {
                x.setStatus(YesOrNo._1.getCode());
            } else {
                x.setStatus(YesOrNo._0.getCode());
            }
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();

            if (optFirst.isPresent()) {
                x.setCategoryName(optFirst.get().getCategoryName());
            }
        });

        //封装返回
        PagedResultVo<ProjectPlanSearchBo> checkPlanSearchBos = new PagedResultVo<>(sleuthCheckPlanPage, projectPlanSearchBos);
        checkPlanSearchBos.setTotal(sleuthCheckPlanPage.getTotal());
        return checkPlanSearchBos;
    }

    @Override
    public List<PlanNodeItemBo> queryPlanNodeItems(Long planId) {
        return planNodeSettingService.queryPlanNodeItems(planId);
    }

    @Override
    public ProjectDetailBo queryDetail(Long projectId) {
        SleuthCheckProject sleuthCheckProject = checkProjectService.selectById(projectId);
        ProjectDetailBo bo = BeanMapperUtils.copyProperties(sleuthCheckProject, ProjectDetailBo.class);
        if (bo != null) {
            bo.setEnterpriseName(this.enterpriseHandler.getEntName(bo.getEnterpriseId()));
        }
        return bo;
    }


    @Override
    public List<ProjectQueryBo> projectList(Long eid, String categoryCode) {
        // 获取实例
        SleuthCheckProject query = new SleuthCheckProject();
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setEnterpriseId(eid);
        query.setCategoryUniqueCode(categoryCode);
        query.setState(ProjectStateEnum.VALID.getCode());
        List<SleuthCheckProject> projects = this.checkProjectService.selectList(query);
        if (CollectionUtils.isEmpty(projects)) return Lists.newArrayList();

        // 获取方案
        List<Long> planIds = projects.stream().map(x -> x.getPlanId()).distinct().collect(Collectors.toList());
        List<SleuthCheckPlan> plans = this.planService.selectList(planIds);
        Map<Long, String> planMap = plans.stream().collect(Collectors.toMap(SleuthCheckPlan::getPlanId, SleuthCheckPlan::getPlanName));

        // 转换对象和封装方案名称
        return projects.stream().map(x -> {
            ProjectQueryBo bo = new ProjectQueryBo();
            bo.setProjectId(x.getProjectId());
            bo.setProjectName(x.getProjectName());
            bo.setPlanId(x.getPlanId());
            bo.setPlanName(planMap.get(x.getPlanId()));
            bo.setVersion(x.getDataVersion());
            return bo;
        }).collect(Collectors.toList());
    }

    @Override
    public void selectedSave(Long projectId, List<Long> selectedProjectNodeSettingIds, boolean checkState, Integer source) {
        if (checkState) {
            SleuthCheckProject project = this.checkProjectService.selectById(projectId);
            Assert.isNotNull(project, "当前实例不存在", Level.INFO);
            Assert.isTrue(project.getDeleteFlag().equals(YesOrNo._0.getCode()), "当前实例不存在或已被删除");
            Assert.isNotTrue(!project.getState().equals(ProjectStateEnum.PRE_VALID.getCode()), "当前实例已经发布或失效");
            if (source == YesOrNo._0.getCode() && project.getAchieveParty() != ProjectAchievePartyEnum.CGS.getCode()) {
                checkProjectAuthorization(project.getEnterpriseId());
            }
        }
        if (!CollectionUtils.isEmpty(selectedProjectNodeSettingIds)) {
            projectNodeSettingService.updateSelectedJson(projectId, selectedProjectNodeSettingIds);
        }
        projectNodeSettingService.updateNotSelectedJson(projectId, selectedProjectNodeSettingIds);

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
}
