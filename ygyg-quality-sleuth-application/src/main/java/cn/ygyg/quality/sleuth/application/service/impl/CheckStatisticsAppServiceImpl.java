package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsDto;
import cn.ygyg.quality.sleuth.application.model.StatisticsItemModel;
import cn.ygyg.quality.sleuth.application.service.api.CheckStatisticsAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckStatisticsService;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 单品统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023 /5/31 17:29
 */
@Service
public class CheckStatisticsAppServiceImpl implements CheckStatisticsAppService {


    private static Logger logger = LoggerFactory.getLogger(CheckStatisticsAppServiceImpl.class);

    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    /**
     * The Sleuth check statistics service.
     */
    @Autowired
    SleuthCheckStatisticsService sleuthCheckStatisticsService;

    @Autowired
    private BrainCheckItemTaskService brainCheckItemTaskService;


    public static Map<Long, Pair<Integer, Integer>> PROJECT_ITEM_COUNT = Maps.newHashMap();


    @Override
    @Transactional
    public void handleCheckStatistics(CheckStatisticsDto checkStatisticsDto) {
        List<Long> taskIds = checkStatisticsDto.getTaskList().stream().map(x -> x.getItemTaskId()).collect(Collectors.toList());
        if (Objects.isNull(checkStatisticsDto)) {
            return;
        }
        logger.info("handleCheckStatistics taskIds:{}", JsonUtil.toJson(taskIds));
        //实例中单品和批次应检的项总数
        Pair<Integer, Integer> ruleListQueryCount = ruleListQueryCount(checkStatisticsDto.getProjectId());
        //推的消息检测完创建时间没有默认去当前系统时间
        checkStatisticsDto.getTaskList().stream().filter(x -> x.getCreateTime() == null).forEach(x -> x.setCreateTime(new Date()));
        //单个轮训处理
        checkStatisticsDto.getTaskList().forEach(item -> handleItemTask(item, ruleListQueryCount));
    }


    /**
     * 处理单品
     * @param itemTask 待处理的task
     * @param ruleListQueryCount 实例下单品和批次质控项数
     */
    public void handleItemTask(BrainCheckItemTask itemTask, Pair<Integer, Integer> ruleListQueryCount) {
        try {
            logger.info("handleItemTask taskId:{}",itemTask.getItemTaskId());
            SleuthCheckStatistics statistics = findBatchStatistics(itemTask.getBatchNo(),
                    itemTask.getCategoryUniqueCode(), itemTask.getProjectId(), itemTask.getEnterpriseId(),itemTask.getEnnCode());
            if (StringUtils.isNoneBlank(itemTask.getEnnCode())) {
                //单品
                if (Objects.isNull(statistics)) {
                    //保存单品统计数据
                    saveSingleStatistics(itemTask, ruleListQueryCount);
                } else {
                    //更新批次统计数据
                    updateSingleStatistics(statistics, itemTask);
                }
                if(itemTask.getScopeType()==PlanNodeSettingScopeEnum.BATCH.getCode()){
                    //ennCode 的项按照批次检，在批次维度也需要处理
                    itemTask.setEnnCode("");
                    handleItemTask(itemTask,ruleListQueryCount);
                }
            } else {
                //批次
                if (Objects.isNull(statistics)) {
                    //保存批次统计数据
                    saveBatchStatistics(itemTask, ruleListQueryCount);
                } else {
                    //更新批次统计数据
                    updateBatchStatistics(statistics, itemTask);
                }
            }
        }catch (Exception e){
            logger.error("handle single statistics error taskId:{}",itemTask.getItemTaskId(),e);
        }
    }


    /**
     * 处理批次统计更新
     *
     * @param checkStatistics
     * @param batchTask
     * @return
     */
    private void updateBatchStatistics(SleuthCheckStatistics checkStatistics, BrainCheckItemTask batchTask) {
        List<BrainCheckItemTask> batchTaskList = Lists.newArrayList(batchTask);
        //最新检测时间
        Date maxDate = batchTask.getCreateTime();
        List<StatisticsItemModel> currentItemModels = itemListCovert(batchTaskList);
        //处理批次检测项
        List<StatisticsItemModel> existsItemModels = JsonUtil.toList(checkStatistics.getExtInfo(), StatisticsItemModel.class);
        currentItemModels.forEach(itemTask -> {
            StatisticsItemModel existsModel = existsItemModels.stream().filter(x -> x.getItemName()
                    .equals(itemTask.getItemName())).findAny().orElse(null);
            if (Objects.isNull(existsModel)) {
                existsItemModels.add(itemTask);
            } else {
                BeanMapperUtils.copyProperties(itemTask, existsModel);
            }
        });
        //已检项是否全部合格
        Boolean unqualified = existsItemModels.stream().anyMatch(x -> ItemComplexStatusEnum.UNQUALIFIEDSTATELIST.contains(x.getStatus()));
        Integer resultStatus = unqualified ? ItemResultCodeEnum.UNQUALIFIED.getCode() : ItemResultCodeEnum.QUALIFIED.getCode();
        //批次项是否已检测完
        int checkStatus = existsItemModels.size() >= checkStatistics.getBatchItemTotalNum() ? 1 : 0;
        //检测项json
        String extString = JsonUtil.toJson(existsItemModels);

        checkStatistics.setCheckTime(maxDate);
        checkStatistics.setExtInfo(extString);
        checkStatistics.setBatchItemCheckedNum(existsItemModels.size());
        checkStatistics.setResultStatus(resultStatus);
        checkStatistics.setCheckStatus(checkStatus);
        checkStatistics.setUpdateTime(new Date());

        sleuthCheckStatisticsService.update(checkStatistics);
    }


    /**
     * 处理单品统计更新
     *
     * @param checkStatistics
     * @param itemTask
     * @return
     */
    private void updateSingleStatistics(SleuthCheckStatistics checkStatistics, BrainCheckItemTask itemTask) {
        //最新检测时间
        Date maxCreateTime = itemTask.getCreateTime();
        //之前已经检测的项
        List<StatisticsItemModel> existsItemModels = JsonUtil.toList(checkStatistics.getExtInfo(), StatisticsItemModel.class);
        //本次检测的项
        List<StatisticsItemModel> currentItemModels = itemListCovert(Lists.newArrayList(itemTask));
        //扩展检测项明细
        currentItemModels.forEach(item -> {
            StatisticsItemModel existsModel = existsItemModels.stream().filter(x -> x.getItemName().equals(item.getItemName())).findAny().orElse(null);
            if (Objects.nonNull(existsModel)) {
                //最新一次的检测结果覆盖之前的
                BeanMapperUtils.copyProperties(item, existsModel);
            } else {
                existsItemModels.add(item);
            }
        });
        //已检单品项个数
        int singleItemCount = (int) existsItemModels.stream().filter(x -> x.getScopeType() == PlanNodeSettingScopeEnum.ENN_CODE.getCode()).count();
        //已检批次项个数
        int batchItemCount = (int) existsItemModels.stream().filter(x -> x.getScopeType() == PlanNodeSettingScopeEnum.BATCH.getCode()).count();
        //已检项是否全部合格
        Boolean unqualified = existsItemModels.stream().filter(x -> x.getScopeType() == PlanNodeSettingScopeEnum.ENN_CODE.getCode())
                .anyMatch(x -> ItemComplexStatusEnum.UNQUALIFIEDSTATELIST.contains(x.getStatus()));
        //当前单品是否合格
        Integer resultStatus = unqualified ? ItemResultCodeEnum.UNQUALIFIED.getCode() : ItemResultCodeEnum.QUALIFIED.getCode();
        //单品是否检测完
        int checkStatus = checkStatistics.getSingleItemTotalNum() <= singleItemCount ? 1 : 0;

        checkStatistics.setCheckStatus(checkStatus);
        checkStatistics.setCheckTime(maxCreateTime);
        checkStatistics.setResultStatus(resultStatus);
        checkStatistics.setSingleItemCheckedNum(singleItemCount);
        checkStatistics.setBatchItemCheckedNum(batchItemCount);
        checkStatistics.setExtInfo(JsonUtil.toJson(existsItemModels));
        checkStatistics.setUpdateTime(new Date());

        sleuthCheckStatisticsService.update(checkStatistics);
    }

    /**
     * 新增单品统计转化
     *
     * @param brainCheckItemTask
     * @param ruleListQueryCount
     * @return
     */
    private void saveSingleStatistics(BrainCheckItemTask brainCheckItemTask, Pair<Integer, Integer> ruleListQueryCount) {
        SleuthCheckStatistics itemStatistics = BeanMapperUtils.copyProperties(brainCheckItemTask, SleuthCheckStatistics.class);
        itemStatistics.setCheckStatisticsId(snowflakeHandler.nextId());
        itemStatistics.setSceneType(SceneTypeEnum.FINISHED_PRODUCT.getCode());
        itemStatistics.setScopeType(PlanNodeSettingScopeEnum.ENN_CODE.getCode());
        //最新一次质控项的创建时间
        itemStatistics.setCheckTime(brainCheckItemTask.getCreateTime());
        itemStatistics.setSingleItemTotalNum(ruleListQueryCount.getKey());
        itemStatistics.setBatchItemTotalNum(ruleListQueryCount.getValue());

        //单品已检测的各个项的结果
        List<StatisticsItemModel> itemModels = itemListCovert(Lists.newArrayList(brainCheckItemTask));
        //单品项是否全部合格
        Boolean unqualified = itemModels.stream().filter(x -> x.getScopeType() == PlanNodeSettingScopeEnum.ENN_CODE.getCode())
                .anyMatch(x -> ItemComplexStatusEnum.UNQUALIFIEDSTATELIST.contains(x.getStatus()));
        Integer resultStatus = unqualified ? ItemResultCodeEnum.UNQUALIFIED.getCode() : ItemResultCodeEnum.QUALIFIED.getCode();
        //单品检测项个数
        int singleItemCount = (int) itemModels.stream().filter(x -> x.getScopeType() == PlanNodeSettingScopeEnum.ENN_CODE.getCode()).count();
        //批次检测项个数
        int batchItemCount = (int) itemModels.stream().filter(x -> x.getScopeType() == PlanNodeSettingScopeEnum.BATCH.getCode()).count();
        //是否检测完
        int checkStatus = itemStatistics.getSingleItemTotalNum() <= singleItemCount ? 1 : 0;

        itemStatistics.setExtInfo(JsonUtil.toJson(itemModels));
        itemStatistics.setResultStatus(resultStatus);
        itemStatistics.setSingleItemCheckedNum(singleItemCount);
        itemStatistics.setBatchItemCheckedNum(batchItemCount);
        itemStatistics.setCheckStatus(checkStatus);
        setCommonField(itemStatistics);
        sleuthCheckStatisticsService.insert(itemStatistics);
    }

    /**
     * 新增批次统计
     *
     * @param itemTask
     * @param ruleListQueryCount
     * @return
     */
    private void saveBatchStatistics(BrainCheckItemTask itemTask, Pair<Integer, Integer> ruleListQueryCount) {
        SleuthCheckStatistics checkStatistics = BeanMapperUtils.copyProperties(itemTask, SleuthCheckStatistics.class);
        checkStatistics.setEnnCode("");
        checkStatistics.setCheckStatisticsId(snowflakeHandler.nextId());
        checkStatistics.setSceneType(SceneTypeEnum.FINISHED_PRODUCT.getCode());
        checkStatistics.setScopeType(PlanNodeSettingScopeEnum.BATCH.getCode());
        //批次已检测的各个项的结果
        List<StatisticsItemModel> batchItemModels = itemListCovert(Lists.newArrayList(itemTask));
        //最新一次质控项的创建时间
        checkStatistics.setCheckTime(itemTask.getCreateTime());
        checkStatistics.setSingleItemTotalNum(0);
        checkStatistics.setSingleItemCheckedNum(0);
        checkStatistics.setBatchItemTotalNum(ruleListQueryCount.getValue());
        checkStatistics.setBatchItemCheckedNum(batchItemModels.size());
        int checkStatus = checkStatistics.getBatchItemTotalNum() <= checkStatistics.getBatchItemCheckedNum() ? 1 : 0;
        checkStatistics.setCheckStatus(checkStatus);

        Boolean unqualified = batchItemModels.stream()
                .anyMatch(x -> ItemComplexStatusEnum.UNQUALIFIEDSTATELIST.contains(x.getStatus()));
        Integer resultStatus = unqualified ? ItemResultCodeEnum.UNQUALIFIED.getCode() : ItemResultCodeEnum.QUALIFIED.getCode();
        checkStatistics.setResultStatus(resultStatus);
        checkStatistics.setExtInfo(JsonUtil.toJson(batchItemModels));

        setCommonField(checkStatistics);
        sleuthCheckStatisticsService.insert(checkStatistics);
    }


    /**
     * 公共字段值设置
     *
     * @param checkStatistics
     */
    private void setCommonField(SleuthCheckStatistics checkStatistics) {
        checkStatistics.setDeleteFlag(YesOrNo._0.getCode());
        checkStatistics.setCreateByUserId(-1L);
        checkStatistics.setCreateByEnterpriseId(-1L);
        checkStatistics.setCreateTime(new Date());
        checkStatistics.setUpdateByUserId(-1L);
        checkStatistics.setUpdateByEnterpriseId(-1L);
        checkStatistics.setUpdateTime(new Date());
    }


    /**
     * 扩展信息转化
     *
     * @param taskList
     * @return
     */
    private List<StatisticsItemModel> itemListCovert(List<BrainCheckItemTask> taskList) {
        return taskList.stream()
                .filter(x -> ItemResultCodeEnum.NOT_CHECK.getCode() != x.getResultCode())
                .collect(Collectors.toMap(item -> item.getItemName(), item -> item,
                        (k1, k2) -> k1.getItemTaskId() > k2.getItemTaskId() ? k1 : k2))
                .entrySet().stream().map(itemEntry -> {
                    BrainCheckItemTask itemTask = itemEntry.getValue();
                    StatisticsItemModel itemModel = new StatisticsItemModel();
                    itemModel.setItemName(itemTask.getItemName());
                    itemModel.setItemTaskId(itemTask.getItemTaskId());
                    //复合状态
                    ItemComplexStatusEnum statusEnum = ItemComplexStatusEnum.parse(itemTask.getResultCode(), itemTask.getDisposeCode(), itemTask.getDisposeResultType());
                    itemModel.setStatus(statusEnum == null ? -1 : statusEnum.getCode());
                    itemModel.setScopeType(itemTask.getScopeType());
                    return itemModel;
                }).collect(Collectors.toList());
    }


    /**
     * 查询实例的单品和批次质控项个数
     *
     * @param projectId
     * @return
     */
    private Pair<Integer, Integer> projectItemCount(Long projectId) {
        Pair<Integer, Integer> pairValue = PROJECT_ITEM_COUNT.get(projectId);
        if (pairValue != null) {
            return pairValue;
        }
        Pair<Integer,Integer> value = ruleListQueryCount(projectId);
        PROJECT_ITEM_COUNT.put(projectId,value);
        return value;
    }

    /**
     * 统计实例中配置的单品和批次检测项
     *
     * @param projectId
     * @return
     */
    private Pair<Integer, Integer> ruleListQueryCount(Long projectId) {
        List<Integer> nodeScopes = Lists.newArrayList(PlanNodeSettingScopeEnum.ENN_CODE.getCode(),
                PlanNodeSettingScopeEnum.BATCH.getCode());

        //查询实例的配置
        SleuthCheckProjectItemRule query = new SleuthCheckProjectItemRule();
        query.setProjectId(projectId);
        query.setCheckNodeType(CheckNodeTypeEnum.ENN_CODE.getCode());
        query.setDeleteFlag(YesOrNo._0.getCode());
        query.setSelectedFlag(0);
        List<SleuthCheckProjectItemRule> ruleList = projectItemRuleService.selectList(query).stream()
                .filter(item -> nodeScopes.contains(item.getNodeScope()))
                .collect(Collectors.toList());

        //单品应检的项总数
        Integer singleItemTotalNum = (int) ruleList.stream().filter(x -> x.getNodeScope()
                .compareTo(PlanNodeSettingScopeEnum.ENN_CODE.getCode()) == 0).map(x -> x.getItemName()).distinct()
                .count();
        //批次应检项总数
        Integer batchItemTotalNum = (int) ruleList.stream().filter(x -> x.getNodeScope().
                compareTo(PlanNodeSettingScopeEnum.BATCH.getCode()) == 0).map(x -> x.getItemName()).distinct()
                .count();

        return Pair.of(singleItemTotalNum, batchItemTotalNum);
    }

    /**
     * 查询企业类目批次的统计数据
     *
     * @param batchNo
     * @param categoryUniqueCode
     * @param projectId
     * @param enterpriseId
     * @return
     */
    private SleuthCheckStatistics findBatchStatistics(String batchNo, String categoryUniqueCode, Long projectId, Long enterpriseId,String ennCode) {
        SleuthCheckStatistics statistics = new SleuthCheckStatistics();
        statistics.setBatchNo(batchNo);
        statistics.setEnterpriseId(enterpriseId);
        statistics.setEnnCode(ennCode);
        int scopeType = StringUtils.isEmpty(ennCode) ? PlanNodeSettingScopeEnum.BATCH.getCode() : PlanNodeSettingScopeEnum.ENN_CODE.getCode();
        statistics.setScopeType(scopeType);
        statistics.setCategoryUniqueCode(categoryUniqueCode);
        statistics.setProjectId(projectId);
        statistics.setDeleteFlag(YesOrNo._0.getCode());
        return sleuthCheckStatisticsService.selectOne(statistics);
    }


    @Override
    public void handleSingleData(Long startId, Long entId,Long endId) {
        if (startId == null || startId <= 0L) {
            return;
        }
        while (true) {
            logger.info("CheckStatisticsAppServiceImpl handleSingleData startId:{},endId:{}", startId,endId);
            List<BrainCheckItemTask> taskList = brainCheckItemTaskService.selectSingleTask(startId, entId,endId);
            if (CollectionUtils.isEmpty(taskList)) {
                logger.info("CheckStatisticsAppServiceImpl handleSingleData end......");
                break;
            }
            //下一次查询的startId
            startId = taskList.get(taskList.size() - 1).getItemTaskId();

            handleBatchTask(taskList);
        }
    }


    @Transactional
    @Override
    public void handleBatchTask(List<BrainCheckItemTask> taskList) {
        taskList.forEach(itemTask -> {
            Pair<Integer, Integer> projectItemCount = projectItemCount(itemTask.getProjectId());
            handleItemTask(itemTask, projectItemCount);
        });
    }


    @Override
    public void clearProjectCacheData(){
        PROJECT_ITEM_COUNT.clear();
    }

    @Override
    public void removeStatistics(Long enterpriseId){
        sleuthCheckStatisticsService.deleteStatisticsData(enterpriseId);
    }
}
