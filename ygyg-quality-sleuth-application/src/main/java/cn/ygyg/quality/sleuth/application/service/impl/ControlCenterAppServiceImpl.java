package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.ControlCenterAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.trace.client.dto.param.ProductionPlanCountParam;
import cn.ygyg.quality.trace.client.dto.vo.ProductionPlanCountVo;
import cn.ygyg.quality.trace.client.dto.vo.RawMaterialDubboVo;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 10:53
 * @menu
 */
@Service
public class ControlCenterAppServiceImpl implements ControlCenterAppService {
    @Autowired
    private BrainCheckItemTaskService brainCheckItemTaskService;
    @Autowired
    private BrainProjectProductionBatchRelService brainProjectProductionBatchRelService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private SleuthCheckProjectNodeSettingService checkProjectNodeSettingService;
    @Autowired
    private SleuthCheckProjectService sleuthCheckProjectService;
    @Autowired
    private BrainCheckItemTaskDetailService checkItemTaskDetailService;
    @Autowired
    private SleuthCheckProjectItemRuleService checkProjectItemRuleService;
    @Autowired
    private BrainProjectProductionBatchRelService productionBatchRelService;
    @Autowired
    private QualityTraceHandler qualityTraceHandler;
    @Autowired
    private EnterpriseHandler enterpriseHandler;
    @Autowired
    private QualityTraceHandler traceHandler;


    @Override
    public PagedResultVo<BatchDetailBo> batchDetailQuery(BatchDetailCmd batchDetailCmd) {
        BatchDetailQueryCmd batchDetailQueryCmd = BeanMapperUtils.copyProperties(batchDetailCmd, BatchDetailQueryCmd.class);
        Page<BrainCheckItemTask> batchDetailQuery = brainCheckItemTaskService.batchDetailQuery(batchDetailQueryCmd);
        if (batchDetailQuery.isEmpty()) {
            return PageConverter.pagedResult(batchDetailCmd.getPageNum(), batchDetailCmd.getPageSize());
        }
        //组装数据
        List<BatchDetailBo> batchDetailBos = new ArrayList<>();
        batchDetailQuery.getResult().stream().forEach(x -> {
            BatchDetailBo batchDetailBo = BeanMapperUtils.copyProperties(x, BatchDetailBo.class);
            batchDetailBo.setIotCheckTime(x.getIotCheckTime() == null ? DateUtil.format(x.getCreateTime(), DateUtil.FMT_Y_M_D_HM_POINT) : DateUtil.format(x.getIotCheckTime(), DateUtil.FMT_Y_M_D_HM_POINT));
            ItemComplexStatusEnum parse = ItemComplexStatusEnum.parse(x.getResultCode(), x.getDisposeCode(), x.getDisposeResultType());
            batchDetailBo.setResultCode(parse.getCode());
            batchDetailBos.add(batchDetailBo);
        });
        //封装返回
        PagedResultVo<BatchDetailBo> boPagedResultVo = new PagedResultVo<>(batchDetailQuery, batchDetailBos);
        boPagedResultVo.setTotal(batchDetailQuery.getTotal());
        return boPagedResultVo;
    }

    @Override
    public PagedResultVo<SingleSearchBo> singleSearch(SingleSearchCmd singleSearchCmd) {
        //分页获取数据
        SingleAllSearchCmd singleAllSearchCmd = BeanMapperUtils.copyProperties(singleSearchCmd, SingleAllSearchCmd.class);
        Page<SingleAllSearchBo> brainCheckItemTasks = brainCheckItemTaskService.singleSearch(singleAllSearchCmd);
        if (brainCheckItemTasks.isEmpty()) {
            return PageConverter.pagedResult(singleSearchCmd.getPageNum(), singleSearchCmd.getPageSize());
        }
        //通过类目codes获取类目名称全路径
        List<String> codes = brainCheckItemTasks.stream().map(SingleAllSearchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        List<SingleSearchBo> singleSearchBos = BeanMapperUtils.copyProperties(brainCheckItemTasks.getResult(), SingleSearchBo.class);

        for (SingleSearchBo x : singleSearchBos) {
            if (x.getIotCheckTime() != null) {
                Date date = DateUtil.parseToDate(x.getIotCheckTime(), DateUtil.FMT_Y_M_D_HM_POINT);
                x.setIotCheckTime(DateUtil.format(date, DateUtil.FMT_Y_M_D_HM_POINT));
            } else {
                Date date = DateUtil.parseToDate(x.getCreateTime(), DateUtil.FMT_Y_M_D_HM_POINT);
                x.setIotCheckTime(DateUtil.format(date, DateUtil.FMT_Y_M_D_HM_POINT));
            }
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();
            if (optFirst.isPresent()) {
                x.setCategoryNamePath(optFirst.get().getCategoryNamePath());
            }
        }
        PagedResultVo<SingleSearchBo> resultVo = new PagedResultVo<>(brainCheckItemTasks, singleSearchBos);
        resultVo.setTotal(brainCheckItemTasks.getTotal());
        return resultVo;
    }

    @Override
    public PagedResultVo<SingleDetailBo> singleDetailQuery(SingleDetailCmd singleDetailCmd) {
        SingleDetailSearchCmd singleDetailSearchCmd = BeanMapperUtils.copyProperties(singleDetailCmd, SingleDetailSearchCmd.class);
        Page<SingleDetailResultBo> singleDetailResultBoPage = brainCheckItemTaskService.singleDetailQuery(singleDetailSearchCmd);
        if (singleDetailResultBoPage.isEmpty()) {
            return PageConverter.pagedResult(singleDetailCmd.getPageNum(), singleDetailCmd.getPageSize());
        }
        //通过类目codes获取类目名称全路径
        List<String> codes = singleDetailResultBoPage.stream().map(SingleDetailResultBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        List<Long> projectIds = singleDetailResultBoPage.getResult().stream().map(SingleDetailResultBo::getProjectId).collect(Collectors.toList());
        List<SleuthCheckProject> sleuthCheckProjects = sleuthCheckProjectService.selectList(projectIds);

        singleDetailResultBoPage.getResult().stream().forEach(x -> {
            if (x.getIotCheckTime() != null) {
                Date date = DateUtil.parseToDate(x.getIotCheckTime(), DateUtil.FMT_Y_M_D_HM_POINT);
                x.setIotCheckTime(DateUtil.format(date, DateUtil.FMT_Y_M_D_HM_POINT));
            } else {
                Date date = DateUtil.parseToDate(x.getCreateTime(), DateUtil.FMT_Y_M_D_HM_POINT);
                x.setIotCheckTime(DateUtil.format(date, DateUtil.FMT_Y_M_D_HM_POINT));
            }
            //复合状态
            ItemComplexStatusEnum parse = ItemComplexStatusEnum.parse(x.getResultCode(), x.getDisposeCode(), x.getDisposeResult());
            x.setResultCode(parse.getCode());
            Optional<SleuthCheckProject> firstProject = sleuthCheckProjects.stream().filter(j -> j.getProjectId().equals(x.getProjectId())).findFirst();
            if (firstProject.isPresent()) {
                x.setProjectName(firstProject.get().getProjectName());
            }
            if (!StringUtils.isEmpty(x.getNamePath())) {
                List<String> names = Lists.newArrayList(x.getNamePath().split(","));
                x.setSceneName(names.get(0));
                if (names.size() > 1) {
                    x.setModuleName(names.get(1));
                }
                if (names.size() > 2) {
                    x.setItemName(names.get(2));
                }
            }
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();

            if (optFirst.isPresent()) {
                x.setCategoryNamePath(optFirst.get().getCategoryNamePath());
            }
        });
        List<SingleDetailBo> singleDetailBos = BeanMapperUtils.copyProperties(singleDetailResultBoPage.getResult(), SingleDetailBo.class);
        PagedResultVo<SingleDetailBo> resultVo = new PagedResultVo<>(singleDetailResultBoPage, singleDetailBos);
        resultVo.setTotal(singleDetailResultBoPage.getTotal());
        return resultVo;
    }


    @Override
    public List<ProjectBatchListBo> queryBatchInfo(BatchInfoListCmd cmd) {
        /*********查询排产计划与实例**********/
        BrainProjectProductionBatchRel batchRel = new BrainProjectProductionBatchRel();
        batchRel.setDeleteFlag(YesOrNo._0.getCode());
        batchRel.setProductionBatchId(cmd.getProductionBatchId());
        List<BrainProjectProductionBatchRel> batchRels = brainProjectProductionBatchRelService.selectList(batchRel);
        //判空
        if (CollectionUtils.isEmpty(batchRels)) {
            return Lists.newArrayList();
        }

        //样品数量，不合格数量
        List<SampleCountInfoBo> sampleCountInfoBos = brainCheckItemTaskService.selectSampleCount(cmd.getProductionBatchId(), cmd.getEid());
        Map<Long, SampleCountInfoBo> sampleCountInfoBoMap = sampleCountInfoBos.stream().collect(Collectors.toMap(x -> x.getProjectNodeSettingId(), x -> x));

        //获取实例项ID
        List<Long> projectIds = batchRels.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        //获取实例
        List<SleuthCheckProject> checkProjects = sleuthCheckProjectService.selectList(projectIds);
        Map<Long, SleuthCheckProject> checkProjectMap = checkProjects.stream().collect(Collectors.toMap(x -> x.getProjectId(), x -> x));
        //获取所有影响为批次的实例内容 过滤掉影响范围为 单品 的
        List<SleuthCheckProjectNodeSetting> sleuthCheckProjectNodeSettings = checkProjectNodeSettingService.listByProjectIds(projectIds).stream().filter(x -> x.getNodeScope() != 0).collect(Collectors.toList());
        //以PlanNodeId为key 的map
        List<SleuthCheckProjectNodeSetting> settingListLevel0 = BeanMapperUtils.copyProperties(sleuthCheckProjectNodeSettings.stream().filter(x -> x.getNodeLevel().equals(0)).collect(Collectors.toList()), SleuthCheckProjectNodeSetting.class);

        //过滤 质控项内容 nodelevel = 2
        List<NodeSettingCountBo> settingListLevel2 = BeanMapperUtils.copyProperties(sleuthCheckProjectNodeSettings.stream().filter(x -> x.getNodeLevel().equals(2))
                .filter(a -> a.getCheckNodeType() == CheckNodeTypeEnum.ENN_CODE.getCode()).collect(Collectors.toList()), NodeSettingCountBo.class);

        for (NodeSettingCountBo p : settingListLevel2) {
            //Map判空后 赋值样品数、不合格数
            if (sampleCountInfoBoMap.containsKey(p.getProjectNodeSettingId())) {
                SampleCountInfoBo sampleCountInfoBo = sampleCountInfoBoMap.get(p.getProjectNodeSettingId());
                p.setUnqualifiedCount(sampleCountInfoBo.getBadCount());
                p.setLastDate(sampleCountInfoBo.getLastDate() != null ? DateUtil.getFormatDate(sampleCountInfoBo.getLastDate()) : DateUtil.getFormatDate(sampleCountInfoBo.getCreateTime()));
                p.setCheckCount(sampleCountInfoBo.getSampleCount());
            }
        }
        List<ProjectBatchListBo> batchBoList = new ArrayList<>();

        //场景
        settingListLevel0.stream().forEach(y -> {
            //当前场景下所有模块集合
            List<SleuthCheckProjectNodeSetting> settingListLevel1 = sleuthCheckProjectNodeSettings.stream().filter(a -> a.getParentNodeId().equals(y.getPlanNodeId())).collect(Collectors.toList());
            //模块
            settingListLevel1.stream().forEach(z -> {
                List<NodeSettingCountBo> level2 = BeanMapperUtils.copyProperties(settingListLevel2.stream().filter(a -> a.getParentNodeId().equals(z.getPlanNodeId())).collect(Collectors.toList()), NodeSettingCountBo.class);
                //质检项
                level2.stream().forEach(b -> {
                    ProjectBatchListBo projectBatchListBo = BeanMapperUtils.copyProperties(b, ProjectBatchListBo.class);
                    projectBatchListBo.setProjectName(checkProjectMap.get(y.getProjectId()).getProjectName());
                    projectBatchListBo.setSceneName(y.getNodeName());
                    projectBatchListBo.setModuleName(z.getNodeName());
                    //排序号设置
                    projectBatchListBo.setSceneNo(y.getSortNo());
                    projectBatchListBo.setModuleNo(z.getSortNo());
                    projectBatchListBo.setNodeNo(b.getSortNo());
                    batchBoList.add(projectBatchListBo);
                });
            });
        });

        //排序  场景-->模块-->质检项
        List<ProjectBatchListBo> projectBatchListBos = batchBoList.stream().sorted(
                Comparator.comparing(ProjectBatchListBo::getSceneNo).thenComparing(ProjectBatchListBo::getModuleNo).thenComparing(ProjectBatchListBo::getNodeNo)
        ).collect(Collectors.toList());
        return projectBatchListBos;
    }

    @Override
    public List<ItemInfoBo> itemInfoQuery(Long itemTaskId) {
        //查询质检检测项任务及配置相关信息
        List<ItemInfoBo> itemInfoBoList = this.itemInfo(itemTaskId);
        //查询判定条件
        List<Long> ruleIds = itemInfoBoList.stream().map(ItemInfoBo::getProjectItemRuleId).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(ruleIds)) {
            List<SleuthCheckProjectItemRule> sleuthCheckProjectItemRules = checkProjectItemRuleService.selectList(ruleIds);

            itemInfoBoList.stream().forEach(x -> {
                Optional<SleuthCheckProjectItemRule> optFirst = sleuthCheckProjectItemRules.stream().filter(j -> j.getProjectItemRuleId().equals(x.getProjectItemRuleId())).findFirst();
                if (optFirst.isPresent()) {
                    x.setItemRuleName(optFirst.get().getItemRuleName());
                }
            });
        }
        return itemInfoBoList;
    }

    @Override
    public List<ItemInfoBo> itemInfo(Long itemTaskId) {
        //查询质检检测项任务及配置相关信息
        BrainCheckItemTaskDetail brainCheckItemTaskDetail = new BrainCheckItemTaskDetail();
        brainCheckItemTaskDetail.setItemTaskId(itemTaskId);
        brainCheckItemTaskDetail.setDeleteFlag(YesOrNo._0.getCode());
        List<BrainCheckItemTaskDetail> brainCheckItemTaskDetails = checkItemTaskDetailService.selectList(brainCheckItemTaskDetail);

        List<ItemInfoBo> itemInfoBos = new ArrayList<>();
        brainCheckItemTaskDetails.stream().forEach(x -> {
            ItemInfoBo itemInfoBo = BeanMapperUtils.copyProperties(x, ItemInfoBo.class);
            //获取相关配置信息
            StandardItemSetting setting = null;
            if (!StringUtils.isEmpty(x.getRuleConfig())) {
                ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(x.getRuleConfig(), ProjectItemRuleConfig.class);
                setting = projectItemRuleConfig.getStandardItemSetting();
                if (Objects.nonNull(setting)) {
                    itemInfoBo.setComputeType(setting.getComputeType());
                    itemInfoBo.setStandardType(setting.getStandardType());
                }
                //当时计划对比标准时，展示计划值名称
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.JHvsBZ.name())) {
                    itemInfoBo.setSzValueName(projectItemRuleConfig.getJhValueName());
                } else {
                    itemInfoBo.setSzValueName(projectItemRuleConfig.getSzValueName());
                }
                itemInfoBo.setRuleConditionName(projectItemRuleConfig.getRuleConditionName());
                itemInfoBo.setRuleConditionCode(projectItemRuleConfig.getRuleConditionCode());
                itemInfoBo.setItemName(projectItemRuleConfig.getStandardItemSetting() == null ? "" : projectItemRuleConfig.getStandardItemSetting().getStandardItemName());
                itemInfoBo.setJhValueName(projectItemRuleConfig.getJhValueName());
                itemInfoBo.setWarning(projectItemRuleConfig.getWarning());
            }

            if (Objects.nonNull(setting)) {
                if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
                    if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                        itemInfoBo.setSetting(standardRationSetting);
                    }
                    if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                        itemInfoBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
                    itemInfoBo.setQualitativeSetting(qualitativeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
                    itemInfoBo.setJudgeSetting(judgeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
                    itemInfoBo.setEnumsSetting(enumsSetting);
                }
            }
            itemInfoBos.add(itemInfoBo);
        });
        return itemInfoBos;
    }

    @Override
    public SingleInfoBo singleInfoQuery(String ennCode) {
        BrainCheckItemTask brainCheckItemTask = new BrainCheckItemTask();
        brainCheckItemTask.setEnnCode(ennCode);
        brainCheckItemTask.setDeleteFlag(YesOrNo._0.getCode());
        List<BrainCheckItemTask> brainCheckItemTasks = brainCheckItemTaskService.selectList(brainCheckItemTask);
        if (CollectionUtils.isEmpty(brainCheckItemTasks)) {
            return null;
        }
        BrainCheckItemTask checkItemTask = brainCheckItemTasks.get(0);
        SingleInfoBo singleInfoBo = BeanMapperUtils.copyProperties(checkItemTask, SingleInfoBo.class);
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(singleInfoBo.getCategoryUniqueCode());
        singleInfoBo.setCategoryName(categoryBaseBo.getCategoryName());

        BrainProjectProductionBatchRel query = new BrainProjectProductionBatchRel();
        query.setProductionBatchId(checkItemTask.getProductionBatchId());
        query.setDeleteFlag(YesOrNo._0.getCode());
        List<BrainProjectProductionBatchRel> brainProjectProductionBatchRels = productionBatchRelService.selectList(query);
        if (!CollectionUtils.isEmpty(brainProjectProductionBatchRels)) {
            String format = DateUtil.format(brainProjectProductionBatchRels.get(0).getProductionDate(), DateUtils.FMT_DEFAULT_DATA);
            singleInfoBo.setProductionDate(format);
            List<ProductionPlanCountVo> productionPlanCountVos = traceHandler.queryProductPlans(null, Lists.newArrayList(checkItemTask.getProductionBatchId()));
            if (!CollectionUtils.isEmpty(productionPlanCountVos)) {
                singleInfoBo.setProductionNum(String.valueOf(productionPlanCountVos.get(0).getPlanProductCount() == null ? 0 : productionPlanCountVos.get(0).getPlanProductCount()));
            }
        }

        return singleInfoBo;
    }

    @Override
    public BatchInfoBo productionBatchInfo(BatchInfoListCmd cmd) {
        BrainProjectProductionBatchRel brainProjectProductionBatchRel = new BrainProjectProductionBatchRel();
        brainProjectProductionBatchRel.setProductionBatchId(cmd.getProductionBatchId());
        brainProjectProductionBatchRel.setEnterpriseId(cmd.getEid());
        brainProjectProductionBatchRel.setDeleteFlag(YesOrNo._0.getCode());
        BrainProjectProductionBatchRel batchRelInfo = brainProjectProductionBatchRelService.selectOne(brainProjectProductionBatchRel);
        if (null == batchRelInfo) {
            throw new ServiceException("不存在该批次信息");
        }
        BatchInfoBo batchInfoBo = BeanMapperUtils.copyProperties(batchRelInfo, BatchInfoBo.class);

        List<RawMaterialDubboVo> rawMaterialDubboVos = qualityTraceHandler.queryRawMaterialByBatchIds(Lists.newArrayList(batchRelInfo.getProductionBatchId()));
        //生产日期转换成 字符串 "yyyy-MM-dd HH:mm"
        batchInfoBo.setProDate(DateUtil.format(batchInfoBo.getProductionDate(), DateUtils.FMT_Y_M_D_HM_POINT));
        //设置企业名称
        batchInfoBo.setEnterpriseName(enterpriseHandler.getEntName(cmd.getEid()));
        List<BatchInfoBo.RawInfoBo> rawInfoBos = BeanMapperUtils.copyProperties(rawMaterialDubboVos, BatchInfoBo.RawInfoBo.class);
        batchInfoBo.setRawInfoList(rawInfoBos);
        return batchInfoBo;
    }

    @Override
    public List<HalfCheckItemTaskDetailBo> itemDetailQuery(String recheckCode) {
        BrainCheckItemTask brainCheckItemTask = new BrainCheckItemTask();
        brainCheckItemTask.setRecheckCode(recheckCode);
        brainCheckItemTask.setDeleteFlag(YesOrNo._0.getCode());
        List<BrainCheckItemTask> brainCheckItemTasks = brainCheckItemTaskService.selectList(brainCheckItemTask);
        List<Long> taskIds = brainCheckItemTasks.stream().map(BrainCheckItemTask::getItemTaskId).collect(Collectors.toList());
        List<BrainCheckItemTaskDetail> brainCheckItemTaskDetails = checkItemTaskDetailService.listByTaskIds(taskIds);
        //详情信息根据任务id分组
        Map<Long, List<BrainCheckItemTaskDetail>> taskDetailMap = brainCheckItemTaskDetails.stream().collect(Collectors.groupingBy(BrainCheckItemTaskDetail::getItemTaskId));

        //组装数据
        List<HalfCheckItemTaskDetailBo> allList = new ArrayList<>();
        brainCheckItemTasks.forEach(x -> {
            //组装项信息
            List<BrainCheckItemTaskDetail> itemTaskDetail = taskDetailMap.get(x.getItemTaskId());
            List<HalfCheckItemTaskDetailBo> itemTaskDetailBos = getItemInfo(itemTaskDetail);
            itemTaskDetailBos.forEach(a -> {
                a.setRecheckCount(x.getRecheckCount());
                a.setLastCheckTime(x.getIotCheckTime() == null ? DateUtil.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            });

            allList.addAll(itemTaskDetailBos);
        });
        return allList;

    }

    private List<HalfCheckItemTaskDetailBo> getItemInfo(List<BrainCheckItemTaskDetail> itemTaskDetail) {
        List<HalfCheckItemTaskDetailBo> checkItemTaskDetailBos = new ArrayList<>();
        itemTaskDetail.forEach(item -> {
            HalfCheckItemTaskDetailBo itemInfoBo = BeanMapperUtils.copyProperties(item, HalfCheckItemTaskDetailBo.class);
            itemInfoBo.setDetectSourceType(DetectSourceTypeEnum.parseName(item.getDetectSourceType()));
            itemInfoBo.setHalfItemTaskId(item.getItemTaskId());
            itemInfoBo.setHalfItemTaskDetailId(item.getItemTaskDetailId());
            //获取相关配置信息
            StandardItemSetting setting = null;
            if (!StringUtils.isEmpty(item.getRuleConfig())) {
                ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(item.getRuleConfig(), ProjectItemRuleConfig.class);
                setting = projectItemRuleConfig.getStandardItemSetting();
                if (Objects.nonNull(setting)) {
                    itemInfoBo.setComputeType(setting.getComputeType());
                    itemInfoBo.setStandardType(setting.getStandardType());
                }
                itemInfoBo.setItemName(projectItemRuleConfig.getStandardItemSetting() == null ? "" : projectItemRuleConfig.getStandardItemSetting().getStandardItemName());
                //当时计划对比标准时，展示计划值名称
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.JHvsBZ.name())) {
                    itemInfoBo.setItemName(projectItemRuleConfig.getJhValueName());
                    itemInfoBo.setSzValueName(projectItemRuleConfig.getJhValueName());
                } else {
                    itemInfoBo.setSzValueName(projectItemRuleConfig.getSzValueName());
                }
                //当实测对比标准取实测值名称
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.SCvsBZ.name())) {
                    itemInfoBo.setItemName(projectItemRuleConfig.getSzValueName());
                }
                //当实测对比计划时项名称取值
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.SCvsJH.name())) {
                    itemInfoBo.setItemName(projectItemRuleConfig.getSzValueName());
                }
                itemInfoBo.setRuleConditionName(projectItemRuleConfig.getRuleConditionName());
                itemInfoBo.setRuleConditionCode(projectItemRuleConfig.getRuleConditionCode());
                itemInfoBo.setJhValueName(projectItemRuleConfig.getJhValueName());
                itemInfoBo.setWarning(projectItemRuleConfig.getWarning());
                String standardSourceType = Objects.equals(projectItemRuleConfig.getRuleConditionCode(), PlanNodeItemRuleConditionEnum.SCvsJH.name()) ? "供应商生产计划" : "产品质量标准";
                itemInfoBo.setStandardSourceType(standardSourceType);
            }

            if (Objects.nonNull(setting)) {
                if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
                    if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                        itemInfoBo.setSetting(standardRationSetting);
                    }
                    if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                        itemInfoBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
                    itemInfoBo.setQualitativeSetting(qualitativeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
                    itemInfoBo.setJudgeSetting(judgeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
                    itemInfoBo.setEnumsSetting(enumsSetting);
                }

            }
            checkItemTaskDetailBos.add(itemInfoBo);
        });
        return checkItemTaskDetailBos;
    }

}
