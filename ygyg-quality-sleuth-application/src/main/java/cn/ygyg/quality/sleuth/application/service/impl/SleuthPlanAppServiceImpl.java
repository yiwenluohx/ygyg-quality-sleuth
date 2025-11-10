package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.UserInfoHandler;
import cn.ygyg.quality.sleuth.application.model.PlanNodeModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanDetailCmd;
import cn.ygyg.quality.sleuth.application.service.api.PlanNodeSettingAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthPlanAppService;
import cn.ygyg.quality.sleuth.common.enums.ProjectAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNode;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 方案app
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/29 15:17
 */
@Service
public class SleuthPlanAppServiceImpl implements SleuthPlanAppService {

    @Autowired
    SleuthCheckPlanService sleuthCheckPlanService;

    @Autowired
    GoodsDataHandler goodsDataHandler;

    @Autowired
    UserInfoHandler userInfoHandler;

    @Autowired
    SleuthCheckPlanNodeService checkPlanNodeService;

    @Autowired
    SleuthCheckPlanNodeSettingService planNodeSettingService;

    @Autowired
    PlanNodeSettingAppService settingAppService;

    @Autowired
    SleuthCheckWarningConfigService configService;

    @Autowired
    private SleuthPlatformStandardService sleuthPlatformStandardService;


    @Override
    @Transactional
    public void disablePlan(Long planId) {
        SleuthCheckPlan checkPlan = sleuthCheckPlanService.selectById(planId);
        if (checkPlan.getState() != PlanStateEnum.VALID.getCode()) {
            throw new ServiceException("方案状态已变更,无法失效");
        }
        SleuthCheckPlan updatePlan = new SleuthCheckPlan();
        updatePlan.setPlanId(checkPlan.getPlanId());
        updatePlan.setState(PlanStateEnum.INVALID.getCode());
        sleuthCheckPlanService.update(updatePlan);
        //删除草稿
        SleuthCheckPlan param = new SleuthCheckPlan();
        param.setPlanUniqueCode(checkPlan.getPlanUniqueCode());
        param.setState(PlanStateEnum.PRE_VALID.getCode());
        param.setDeleteFlag(YesOrNo._0.getCode());
        SleuthCheckPlan plan = sleuthCheckPlanService.selectOne(param);
        if (Objects.nonNull(plan)) {
            SleuthCheckPlan update = new SleuthCheckPlan();
            update.setPlanId(plan.getPlanId());
            update.setDeleteFlag(YesOrNo._1.getCode());
            sleuthCheckPlanService.update(update);
            //移除草稿相关的配置规则
            checkPlanNodeService.removeByPlanId(plan.getPlanId());
            planNodeSettingService.removeByPlanId(plan.getPlanId());
        }

        //移除配置
        configService.removeByPlanNo(checkPlan.getPlanUniqueCode());
    }


    /**
     * 方案详情
     *
     * @param checkPlanDetailCmd
     * @return
     */
    @Override
    public PlanDetailBo viewPlan(CheckPlanDetailCmd checkPlanDetailCmd) {
        if (StringUtils.isEmpty(checkPlanDetailCmd.getPlanUniqueCode()) && checkPlanDetailCmd.getCheckPlanId() == null) {
            throw new ServiceException("入参不能为空");
        }
        PlanDetailBo planDetailBo = new PlanDetailBo();
        SleuthCheckPlan plan = new SleuthCheckPlan();
        plan.setDeleteFlag(YesOrNo._0.getCode());
        plan.setPlanUniqueCode(checkPlanDetailCmd.getPlanUniqueCode());
        plan.setPlanId(checkPlanDetailCmd.getCheckPlanId());
        List<SleuthCheckPlan> sleuthCheckPlans = sleuthCheckPlanService.selectList(plan);
        if (CollectionUtils.isEmpty(sleuthCheckPlans)) {
            throw new ServiceException("没有对应的方案信息");
        }

        if (checkPlanDetailCmd.getCheckPlanId() == null) {
            List<SleuthCheckPlan> planList = sleuthCheckPlans.stream().filter(x -> x.getState() != PlanStateEnum.INVALID.getCode()).collect(Collectors.toList());
            List<SleuthCheckPlan> collect = planList.stream().sorted(Comparator.comparing(SleuthCheckPlan::getState, Comparator.reverseOrder()))
                    .collect(Collectors.toList());
            //如果该方案没有生效和草稿状态，那就是实例跳转过来的，查询最新的失效方案返回
            if (CollectionUtils.isEmpty(collect)) {
                collect = sleuthCheckPlans.stream().filter(x -> x.getLatestFlag() == YesOrNo._1.getCode()).collect(Collectors.toList());
            }
            planDetailBo = detail(collect.get(0));
            //获取更新记录
            List<ChangeRecordBo> changeRecordList = getChangeRecordList(sleuthCheckPlans, YesOrNo._0.getCode());
            planDetailBo.setChangeRecordList(changeRecordList);
            return planDetailBo;
        }
        //获取更新记录
        List<ChangeRecordBo> changeRecordList = getChangeRecordList(sleuthCheckPlans, YesOrNo._1.getCode());
        planDetailBo = detail(sleuthCheckPlans.get(0));
        planDetailBo.setChangeRecordList(changeRecordList);

        return planDetailBo;
    }

    private List<ChangeRecordBo> getChangeRecordList(List<SleuthCheckPlan> sleuthCheckPlans, Integer type) {
        if (type == YesOrNo._1.getCode()) {
            SleuthCheckPlan plan = new SleuthCheckPlan();
            plan.setDeleteFlag(YesOrNo._0.getCode());
            plan.setPlanUniqueCode(sleuthCheckPlans.get(0).getPlanUniqueCode());
            sleuthCheckPlans = sleuthCheckPlanService.selectList(plan);
        }

        List<ChangeRecordBo> changeRecordBos = new ArrayList<>();
        sleuthCheckPlans.forEach(plans -> {
            if (plans.getState() != PlanStateEnum.PRE_VALID.getCode()) {
                ChangeRecordBo changeRecordBo = new ChangeRecordBo();
                String userName = userInfoHandler.getRealName(plans.getCreateByUserId());
                changeRecordBo.setUpdateByUserName(userName);
                changeRecordBo.setTypeName("更新");
                changeRecordBo.setUpdateTime(DateUtil.format(plans.getPublishTime(), DateUtil.FMT_DEFAULT_DATATIME));
                changeRecordBos.add(changeRecordBo);
            }

        });
        List<ChangeRecordBo> collect = changeRecordBos.stream().sorted(Comparator.comparing(ChangeRecordBo::getUpdateTime, Comparator.reverseOrder()))
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(collect)) {
            return collect;
        }
        if (collect.size() == 1) {
            collect.get(0).setTypeName("新建");
        } else {
            collect.get(collect.size() - 1).setTypeName("新建");
        }
        return collect;
    }


    /**
     * 复制方案详情回显
     *
     * @param planNo
     * @return
     */
    @Override
    public PlanDetailBo latestDetail(String planNo) {
        SleuthCheckPlan latestPlan = sleuthCheckPlanService.selectByPlanNo(planNo).stream().filter(x -> x.getLatestFlag() == YesOrNo._1.getCode())
                .filter(x -> x.getState() == PlanStateEnum.VALID.getCode())
                .findAny().orElse(null);
        PlanDetailBo planDetailBo = detail(latestPlan);
        resetData(planDetailBo);
        return planDetailBo;
    }

    @Override
    public PlanBaseInfoBo planBaseInfo(Long planId) {
        SleuthCheckPlan checkPlan = sleuthCheckPlanService.selectById(planId);
        PlanBaseInfoBo planBaseInfoBo = BeanMapperUtils.copyProperties(checkPlan, PlanBaseInfoBo.class);
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(checkPlan.getCategoryUniqueCode());
        if (Objects.nonNull(categoryBaseBo)) {
            planBaseInfoBo.setCategoryName(categoryBaseBo.getCategoryName());
            planBaseInfoBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());
        }
        return planBaseInfoBo;
    }

    @Override
    public PlanInfoBo planInfo(Long planId) {

        PlanInfoBo planInfoBo = new PlanInfoBo();
        SleuthCheckPlan checkPlan = sleuthCheckPlanService.oneByPlanId(planId);
        List<SleuthCheckPlanNode> sleuthCheckPlanNodes = checkPlanNodeService.selectByPlanId(planId);
        List<SleuthCheckPlanNodeSetting> sleuthCheckPlanNodeSettings = planNodeSettingService.settingListByPlanId(planId);
        sleuthCheckPlanNodeSettings.forEach(item -> {
            if (item.getAchieveParty() == null) {
                item.setAchieveParty(ProjectAchievePartyEnum.YGS.getCode());
            }
        });
        planInfoBo.setCheckPlan(checkPlan);
        planInfoBo.setSleuthCheckPlanNodes(sleuthCheckPlanNodes.stream().collect(Collectors.toMap(it -> it.getPlanNodeId(), it -> it, (o1, o2) -> o1)));
        planInfoBo.setSleuthCheckPlanNodeSettings(sleuthCheckPlanNodeSettings.stream().collect(Collectors.toMap(it -> it.getPlanNodeId(), it -> it, (o1, o2) -> o1)));
        return planInfoBo;
    }

    @Override
    public PlanInfoBo planInfo(String planCode, Integer achieveParty) {
        PlanInfoBo planInfoBo = new PlanInfoBo();
        SleuthCheckPlan checkPlan = sleuthCheckPlanService.queryByPlanUniqueCode(planCode);
        List<SleuthCheckPlanNode> sleuthCheckPlanNodes = checkPlanNodeService.selectByPlanId(checkPlan.getPlanId());
        List<SleuthCheckPlanNodeSetting> sleuthCheckPlanNodeSettings = planNodeSettingService.settingListByPlanId(checkPlan.getPlanId());
        sleuthCheckPlanNodeSettings.forEach(item -> {
            if (item.getAchieveParty() == null) {
                item.setAchieveParty(ProjectAchievePartyEnum.YGS.getCode());
            }
        });
        List<SleuthCheckPlanNodeSetting> checkPlanNodeSetting = sleuthCheckPlanNodeSettings.stream().filter(x -> x.getAchieveParty() == achieveParty).collect(Collectors.toList());
        List<Long> planNodeIds = checkPlanNodeSetting.stream().map(x -> x.getPlanNodeId()).collect(Collectors.toList());
        List<Long> nodeIdList = sleuthCheckPlanNodes.stream().filter(x -> planNodeIds.contains(x.getPlanNodeId()))
                .map(x -> Lists.newArrayList(x.getPlanNodeId(), x.getParentNodeId())).flatMap(Collection::stream).distinct().collect(Collectors.toList());
        List<SleuthCheckPlanNode> nodeList = sleuthCheckPlanNodes.stream().filter(x -> nodeIdList.contains(x.getPlanNodeId())).collect(Collectors.toList());

        planInfoBo.setCheckPlan(checkPlan);
        planInfoBo.setSleuthCheckPlanNodes(nodeList.stream().collect(Collectors.toMap(it -> it.getPlanNodeId(), it -> it, (o1, o2) -> o1)));
        planInfoBo.setSleuthCheckPlanNodeSettings(checkPlanNodeSetting.stream().collect(Collectors.toMap(it -> it.getPlanNodeId(), it -> it, (o1, o2) -> o1)));
        return planInfoBo;
    }

    /**
     * 重置节点和节点配置
     *
     * @param planDetailBo
     */
    private void resetData(PlanDetailBo planDetailBo) {
        if (Objects.isNull(planDetailBo)) {
            return;
        }
        List<SleuthCheckPlanNodeSetting> settingList = planNodeSettingService.settingListByPlanId(planDetailBo.getPlanId());
        //换取新的settingId
        Map<Long, Long> nodeIdMapNewSettingId = settingList
                .stream()
                .collect(Collectors.toMap(x -> x.getPlanNodeId(), x -> settingAppService.tempSettingRedis(x), (k1, k2) -> k1));
        planDetailBo.setPlanId(null);
        planDetailBo.setPlanUniqueCode(null);
        planDetailBo.setVersionInfos(null);
        resetNodeIdAndSettingId(planDetailBo.getNodes(), nodeIdMapNewSettingId);
    }

    /**
     * 重置节点id和节点配置id
     *
     * @param nodeModels
     * @param nodeIdMapSettingId
     */
    private void resetNodeIdAndSettingId(List<PlanNodeModel> nodeModels, Map<Long, Long> nodeIdMapSettingId) {
        if (CollectionUtils.isEmpty(nodeModels)) {
            return;
        }
        nodeModels.forEach(item -> {
            item.setPlanNodeSettingId(nodeIdMapSettingId.get(item.getPlanNodeId()));
            item.setPlanNodeId(null);
            resetNodeIdAndSettingId(item.getChildren(), nodeIdMapSettingId);
        });
    }

    private void initCategoryInfo(PlanDetailBo planDetailBo) {
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(planDetailBo.getCategoryUniqueCode());
        if (Objects.isNull(categoryBaseBo)) {
            return;
        }
        List<Long> categoryIds = Arrays.stream(categoryBaseBo.getCategoryIdPath().split("<|>"))
                .map(Long::valueOf).collect(Collectors.toList());
        Map<Long, CategoryBaseBo> categoryIdMapBaseBo = goodsDataHandler.queryPath(planDetailBo.getCategoryUniqueCode())
                .stream().collect(Collectors.toMap(bo -> bo.getCategoryId(), bo -> bo, (k1, k2) -> k1));
        planDetailBo.setCategoryName(categoryBaseBo.getCategoryName());
        planDetailBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());
        List<String> categoryUniqueCodes = categoryIds.stream().map(xid -> categoryIdMapBaseBo.get(xid).getCategoryUniqueCode()).collect(Collectors.toList());
        planDetailBo.setCategoryUniqueCodeList(categoryUniqueCodes);
    }


    private PlanDetailBo detail(SleuthCheckPlan checkPlan) {
        if (Objects.isNull(checkPlan)) {
            return null;
        }
        PlanDetailBo planDetailBo = BeanMapperUtils.copyProperties(checkPlan, PlanDetailBo.class);
        //获取最新的标准名称
        String standardName = getNewStandardName(planDetailBo.getStandardUniqueCode());
        planDetailBo.setStandardName(standardName);
        //类目信息
        initCategoryInfo(planDetailBo);

        String userName = userInfoHandler.getRealName(checkPlan.getUpdateByUserId());
        planDetailBo.setUserName(userName);

        List<SleuthCheckPlanNode> planNodeList = checkPlanNodeService.selectByPlanId(checkPlan.getPlanId());
        List<SleuthCheckPlanNodeSetting> sleuthCheckPlanNodeSettings = planNodeSettingService.settingListByPlanId(checkPlan.getPlanId());
        Map<Long, SleuthCheckPlanNodeSetting> planNodeIdMapSettingId = sleuthCheckPlanNodeSettings.stream().collect(Collectors.toMap(SleuthCheckPlanNodeSetting::getPlanNodeId, a -> a));
        List<PlanNodeModel> nodeModels = covertPlanNode(planNodeList, 0L, PlanNodeLevelEnum.LEVEL_0.getLevel(), planNodeIdMapSettingId);
        planDetailBo.setNodes(nodeModels);
        initPlanVersion(checkPlan.getPlanUniqueCode(), planDetailBo);

        return planDetailBo;
    }

    private String getNewStandardName(String standardUniqueCode) {
        SleuthPlatformStandard param = new SleuthPlatformStandard();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setLatestFlag(YesOrNo._1.getCode());
        param.setState(StandardStateEnum.VALID.getCode());
        param.setPlatformStandardUniqueCode(standardUniqueCode);
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(param);
        return sleuthPlatformStandard.getStandardName();
    }

    /**
     * 方案版本信息
     *
     * @param planNo
     * @param detailBo
     */
    private void initPlanVersion(String planNo, PlanDetailBo detailBo) {
        List<PlanDetailBo.PlanVersionInfo> list = sleuthCheckPlanService.selectByPlanNo(planNo)
                .stream().filter(a -> a.getState() != PlanStateEnum.INVALID.getCode()).sorted(Comparator.comparing(SleuthCheckPlan::getDataVersion).reversed())
                .map(x -> {
                    PlanDetailBo.PlanVersionInfo info = new PlanDetailBo.PlanVersionInfo();
                    info.setPlanId(x.getPlanId());
                    info.setVersion("V" + x.getDataVersion());
                    info.setState(x.getState());
                    info.setLatestFlag(x.getLatestFlag());
                    return info;
                }).collect(Collectors.toList());
        List<PlanDetailBo.PlanVersionInfo> collect = list.stream().sorted(Comparator.comparing(PlanDetailBo.PlanVersionInfo::getState, Comparator.reverseOrder()))
                .collect(Collectors.toList());
        detailBo.setVersionInfos(collect);
    }

    /**
     * 方案节点
     *
     * @param nodes
     * @param parentNodeId
     * @param level
     */
    private List<PlanNodeModel> covertPlanNode(List<SleuthCheckPlanNode> nodes, Long parentNodeId, Integer level, Map<Long, SleuthCheckPlanNodeSetting> nodeIdMapSettingId) {
        if (CollectionUtils.isEmpty(nodes)) {
            return Lists.newArrayList();
        }
        return nodes.stream().filter(x -> x.getNodeLevel() == level)
                .filter(x -> x.getParentNodeId().compareTo(parentNodeId) == 0)
                .sorted(Comparator.comparing(SleuthCheckPlanNode::getSortNo))
                .map(node -> {
                    PlanNodeModel nodeModel = new PlanNodeModel();
                    nodeModel.setPlanNodeId(node.getPlanNodeId());
                    nodeModel.setPlanNodeName(node.getPlanNodeName());
                    nodeModel.setNodeLevel(node.getNodeLevel());
                    nodeModel.setNodeType(node.getNodeType());
                    SleuthCheckPlanNodeSetting sleuthCheckPlanNodeSetting = nodeIdMapSettingId.get(node.getPlanNodeId());
                    nodeModel.setPlanNodeSettingId(sleuthCheckPlanNodeSetting == null ? null : sleuthCheckPlanNodeSetting.getPlanNodeSettingId());
                    //是否必填赋值
                    if (node.getNodeLevel() == PlanNodeLevelEnum.LEVEL_2.getLevel() && Objects.nonNull(sleuthCheckPlanNodeSetting)) {
                        PlanNode2Setting setting2 = JsonUtil.toBean(sleuthCheckPlanNodeSetting.getRuleConfig(), PlanNode2Setting.class);
                        nodeModel.setRequired(setting2.getRequired());

                    }
                    if (node.getNodeLevel() != 0 && Objects.nonNull(sleuthCheckPlanNodeSetting)) {
                        nodeModel.setAchieveParty(sleuthCheckPlanNodeSetting.getAchieveParty());
                    }
                    int nextLevel = level + 1;
                    nodeModel.setChildren(covertPlanNode(nodes, node.getPlanNodeId(), nextLevel, nodeIdMapSettingId));
                    return nodeModel;
                }).filter(Objects::nonNull).collect(Collectors.toList());
    }
}
