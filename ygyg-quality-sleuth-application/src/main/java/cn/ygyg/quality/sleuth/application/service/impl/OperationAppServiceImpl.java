package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.OperationDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.OperationSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectItemQueryCmd;
import cn.ygyg.quality.sleuth.application.service.api.OperationAppService;
import cn.ygyg.quality.sleuth.common.enums.DetectSourceTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeItemRuleConditionEnum;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.bo.OperationSearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.OperationFirstCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProjectItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import com.github.pagehelper.Page;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 9:54
 * @menu
 */
@Service
public class OperationAppServiceImpl implements OperationAppService {


    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private SleuthCheckProjectService sleuthCheckProjectService;
    @Autowired
    private BrainOperateCheckItemTaskService itemTaskService;
    @Autowired
    private BrainOperateCheckItemTaskDetailService checkItemTaskDetailService;

    @Override
    public PagedResultVo<OperationSearchBo> operationSearch(OperationSearchCmd operationSearchCmd) {
        OperationFirstCmd operationFirstCmd = BeanMapperUtils.copyProperties(operationSearchCmd, OperationFirstCmd.class);
        //处理特殊字符
        if (!StringUtils.isEmpty(operationSearchCmd.getEnnCode())) {
            String ennCode = getEnnCode(operationSearchCmd.getEnnCode());
            operationFirstCmd.setEnnCode(ennCode);
        }
        if (!StringUtils.isEmpty(operationSearchCmd.getBatchNo())) {
            String batchNo = getEnnCode(operationSearchCmd.getBatchNo());
            operationFirstCmd.setBatchNo(batchNo);
        }
        Page<OperationSearchResultBo> operationSearch = itemTaskService.operationSearch(operationFirstCmd);
        if (CollectionUtils.isEmpty(operationSearch)) {
            return PageConverter.pagedResult(operationSearchCmd.getPageNum(), operationSearchCmd.getPageSize());
        }
        List<OperationSearchBo> operationSearchBos = BeanMapperUtils.copyProperties(operationSearch.getResult(), OperationSearchBo.class);
        //获取类目信息
        List<String> CategoryCodes = operationSearchBos.stream().map(OperationSearchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(CategoryCodes);

        //组装数据
        operationSearchBos.stream().forEach(x -> {
            x.setLastCheckTime(DateUtil.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();
            if (optFirst.isPresent()) {
                x.setCategoryName(optFirst.get().getCategoryName());
            }
        });
        return PageConverter.pagedResult(operationSearchBos, operationSearch.getTotal(), operationSearch.getPageNum(), operationSearch.getPageSize());
    }

    @Override
    public List<ProjectItemBo> projectItemQuery(ProjectItemQueryCmd projectItemQueryCmd) {
        //获取列表聚合数据
        ProjectItemCmd projectItemCmd = BeanMapperUtils.copyProperties(projectItemQueryCmd, ProjectItemCmd.class);
        List<BrainOperateCheckItemTask> checkItemTasks = itemTaskService.projectItemQuery(projectItemCmd);
        if (CollectionUtils.isEmpty(checkItemTasks)) {
            return new ArrayList<>();
        }
        List<Long> projectIds = checkItemTasks.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        Map<Long, SleuthCheckProject> projectIdMapInfo = sleuthCheckProjectService.selectList(projectIds)
                .stream().collect(Collectors.toMap(SleuthCheckProject::getProjectId, x -> x, (k1, k2) -> k1));
        //所有检测次数
        projectItemCmd.setResultCode(ItemResultCodeEnum.QUALIFIED.getCode());
        List<BrainOperateCheckItemTask> countList = itemTaskService.projectItemQuery(projectItemCmd);
        Map<String, Integer> countMap = countList.stream().collect(Collectors.toMap(a -> a.getItemName(), b -> b.getRecheckCount()));

        List<ProjectItemBo> projectItemBos = new ArrayList<>();
        checkItemTasks.stream().forEach(item -> {
            ProjectItemBo resultItem = BeanMapperUtils.copyProperties(item, ProjectItemBo.class);
            resultItem.setCheckCount(countMap.get(item.getItemName()));
            resultItem.setLastCheckTime(item.getIotCheckTime() == null ? DateUtil.format(item.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(item.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            resultItem.setDisqualificationCount(item.getRecheckCount());
            SleuthCheckProject checkProject = projectIdMapInfo.get(item.getProjectId());
            if (Objects.nonNull(checkProject)) {
                resultItem.setProjectName(checkProject.getProjectName());
            }
            String[] nodeArray = item.getParentNoteNames().split(",|，");
            if (nodeArray != null && nodeArray.length >= 2) {
                resultItem.setSceneName(nodeArray[0]);
                resultItem.setModelName(nodeArray[1]);
            }
            projectItemBos.add(resultItem);
        });
        return projectItemBos;
    }

    @Override
    public PagedResultVo<OperationItemBo> projectItemInfoSearch(ProjectItemQueryCmd projectItemQueryCmd) {

        ProjectItemCmd projectItemCmd = BeanMapperUtils.copyProperties(projectItemQueryCmd, ProjectItemCmd.class);
        //根据条件查询列表分页数据
        Page<BrainOperateCheckItemTask> operationSearch = itemTaskService.queryTaskList(projectItemCmd);
        if (operationSearch.isEmpty()) {
            return PageConverter.pagedResult(projectItemQueryCmd.getPageNum(), projectItemQueryCmd.getPageSize());
        }
        //查询详情
        List<Long> taskIds = operationSearch.getResult().stream().map(BrainOperateCheckItemTask::getOperateItemTaskId).collect(Collectors.toList());

        List<BrainOperateCheckItemTaskDetail> taskDetails = checkItemTaskDetailService.queryItemDetail(taskIds);
        Map<Long, List<BrainOperateCheckItemTaskDetail>> detailMap = taskDetails.stream().collect(Collectors.groupingBy(BrainOperateCheckItemTaskDetail::getOperateItemTaskId));

        //组装数据
        List<OperationItemBo> operationItemBos = new ArrayList<>();
        for (BrainOperateCheckItemTask task : operationSearch.getResult()) {
            List<BrainOperateCheckItemTaskDetail> operateCheckItemTaskDetails = detailMap.get(task.getOperateItemTaskId());
            if (!CollectionUtils.isEmpty(operateCheckItemTaskDetails)) {

                List<OperationItemBo> operationItemInfo = getOperationItemInfo(operateCheckItemTaskDetails);
                for (OperationItemBo taskDetail : operationItemInfo) {
                    taskDetail.setCheckTime(DateUtil.format(task.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
                    taskDetail.setOrderNumber(task.getRecheckCount());
                }
                operationItemBos.addAll(operationItemInfo);
            }
        }

        return PageConverter.pagedResult(operationItemBos, operationSearch.getTotal(), operationSearch.getPageNum(), operationSearch.getPageSize());

    }

    /**
     * 配置信息数据组装
     *
     * @param itemTaskDetail
     * @return
     */
    private List<OperationItemBo> getOperationItemInfo(List<BrainOperateCheckItemTaskDetail> itemTaskDetail) {
        List<OperationItemBo> itemBoList = new ArrayList<>();
        itemTaskDetail.forEach(item -> {

            OperationItemBo itemInfoBo = BeanMapperUtils.copyProperties(item, OperationItemBo.class);
            itemInfoBo.setDetectSourceType(DetectSourceTypeEnum.parseName(item.getDetectSourceType()));
            //获取相关配置信息
            StandardItemSetting setting = null;
            if (!StringUtils.isEmpty(item.getRuleConfig())) {
                ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(item.getRuleConfig(), ProjectItemRuleConfig.class);
                setting = projectItemRuleConfig.getStandardItemSetting();
                if (Objects.nonNull(setting)) {
                    itemInfoBo.setComputeType(setting.getComputeType());
                    itemInfoBo.setStandardType(setting.getStandardType());
                }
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
            itemBoList.add(itemInfoBo);
        });

        return itemBoList;
    }

    @Override
    public OperationDetailBo queryOperationDetail(OperationDetailCmd operationDetailCmd) {
        List<BrainOperateCheckItemTask> operateCheckItemTasks = itemTaskService.queryItemTaskByBatchNo(operationDetailCmd.getEnterpriseId(), operationDetailCmd.getEnnCode(), operationDetailCmd.getCategoryUniqueCode());

        if (CollectionUtils.isEmpty(operateCheckItemTasks)) {
            return null;
        }
        OperationDetailBo operationDetailBo = BeanMapperUtils.copyProperties(operateCheckItemTasks.get(0), OperationDetailBo.class);
        operationDetailBo.setCategoryName(goodsDataHandler.selectCategoryByUniqueCode(operateCheckItemTasks.get(0).getCategoryUniqueCode()).getCategoryName());

        Map<String, OperationItemTaskListBo> taskListBoMap = new HashMap<>();
        operateCheckItemTasks.forEach(x -> {
            //map中未存在
            if (null == taskListBoMap.get(x.getItemName())) {
                OperationItemTaskListBo operationItemTaskListBo = BeanMapperUtils.copyProperties(x, OperationItemTaskListBo.class);
                operationItemTaskListBo.setLastCheckTime(DateUtils.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));

                //检测数量设置
                operationItemTaskListBo.setCheckCount(1);
                operationItemTaskListBo.setUnusualCount(0);
                if (x.getResultCode().equals(ItemResultCodeEnum.UNQUALIFIED.getCode())) {
                    operationItemTaskListBo.setUnusualCount(1);
                }
                String[] nodeArray = x.getParentNoteNames().split(",|，");
                if (nodeArray != null && nodeArray.length >= 2) {
                    operationItemTaskListBo.setSceneName(nodeArray[0]);
                    operationItemTaskListBo.setModelName(nodeArray[1]);
                }
                taskListBoMap.put(x.getItemName(), operationItemTaskListBo);
                return;
            }

            //map已存在
            taskListBoMap.get(x.getItemName()).setCheckCount(taskListBoMap.get(x.getItemName()).getCheckCount() + 1);
            if (x.getResultCode().equals(ItemResultCodeEnum.UNQUALIFIED.getCode()) || x.getResultCode().equals(ItemResultCodeEnum.INVALID.getCode())) {
                taskListBoMap.get(x.getItemName()).setUnusualCount(taskListBoMap.get(x.getItemName()).getUnusualCount() + 1);
            }
            //最后检测时间
            if (x.getIotCheckTime().after(taskListBoMap.get(x.getItemName()).getIotCheckTime())) {
                taskListBoMap.get(x.getItemName()).setLastCheckTime(DateUtils.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
                taskListBoMap.get(x.getItemName()).setIotCheckTime(x.getIotCheckTime());
                //质控模块和质控场景显示最新质控实例的
                String[] nodeArray = x.getParentNoteNames().split(",|，");
                taskListBoMap.get(x.getItemName()).setSceneName(nodeArray[0]);
                taskListBoMap.get(x.getItemName()).setModelName(nodeArray[1]);
            }
        });
        List<OperationItemTaskListBo> list = taskListBoMap.values().stream().collect(Collectors.toList());
        List<OperationItemTaskListBo> collect = list.stream().sorted(Comparator.comparing(OperationItemTaskListBo::getIotCheckTime).reversed()).collect(Collectors.toList());
        operationDetailBo.setOperationItemTasks(collect);
        return operationDetailBo;
    }

    @Override
    public PagedResultVo<OperationItemBo> detailItemInfoSearch(ProjectItemQueryCmd projectItemQueryCmd) {

        ProjectItemCmd projectItemCmd = BeanMapperUtils.copyProperties(projectItemQueryCmd, ProjectItemCmd.class);
        //根据条件查询列表分页数据
        Page<BrainOperateCheckItemTask> checkItemTasks = itemTaskService.queryTaskDetailList(projectItemCmd);
        if (checkItemTasks.isEmpty()) {
            return PageConverter.pagedResult(projectItemQueryCmd.getPageNum(), projectItemQueryCmd.getPageSize());
        }
        List<BrainOperateCheckItemTask> checkItemTaskList = checkItemTasks.getResult();
        //查询详情
        List<Long> taskIds = checkItemTaskList.stream().map(BrainOperateCheckItemTask::getOperateItemTaskId).collect(Collectors.toList());
        List<BrainOperateCheckItemTaskDetail> itemTaskDetails = itemTaskService.queryItemDetail(taskIds);
        Map<Long, List<BrainOperateCheckItemTaskDetail>> detailMap = itemTaskDetails.stream().collect(Collectors.groupingBy(BrainOperateCheckItemTaskDetail::getOperateItemTaskId));

        //组装数据
        List<OperationItemBo> operationItemBos = new ArrayList<>();
        for (BrainOperateCheckItemTask task : checkItemTaskList) {
            List<BrainOperateCheckItemTaskDetail> operateCheckItemTaskDetails = detailMap.get(task.getOperateItemTaskId());
            List<OperationItemBo> operationItemInfo = getOperationItemInfo(operateCheckItemTaskDetails);
            for (OperationItemBo taskDetail : operationItemInfo) {
                taskDetail.setCheckTime(DateUtil.format(task.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
                taskDetail.setOrderNumber(task.getRecheckCount());
            }
            operationItemBos.addAll(operationItemInfo);
        }

        PagedResultVo<OperationItemBo> resultVo = new PagedResultVo<>();
        resultVo.setTotal(checkItemTasks.getTotal());
        resultVo.setRecords(operationItemBos);
        resultVo.setPageSize(checkItemTasks.getPageSize());
        resultVo.setPageNum(checkItemTasks.getPageNum());
        return resultVo;
    }

    private String getEnnCode(String ennCode) {
        String[] fbsArr = {"\\", "$", "(", ")", "./", "()", ".", "[", "]", "?", "^", "{", "}", "{}", "|"};
        String resultEnnCode = "";
        for (String key : fbsArr) {
            if (ennCode.contains(key)) {
                resultEnnCode = ennCode.replace(key, "\\" + key);
            }
        }
        return StringUtils.isEmpty(resultEnnCode) ? ennCode : resultEnnCode;
    }


}
