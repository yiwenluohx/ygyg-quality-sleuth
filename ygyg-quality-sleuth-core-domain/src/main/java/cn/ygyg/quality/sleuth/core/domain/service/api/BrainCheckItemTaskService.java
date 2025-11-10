package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import com.github.pagehelper.Page;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * brain_check_item_task
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public interface BrainCheckItemTaskService extends IBaseService<BrainCheckItemTask> {
    /**
     * 批次详情分页
     *
     * @param batchDetailQueryCmd
     * @return
     */
    Page<BrainCheckItemTask> batchDetailQuery(BatchDetailQueryCmd batchDetailQueryCmd);


    List<ProjectItemTaskNodeBo> selectByBatchIdAndEntId(TaskItemQueryCmd queryCmd);

    /**
     * 查询待处理预警
     *
     * @param eid
     * @param projectId
     * @param batchIdList
     * @return
     */
    List<BrainCheckItemTask> queryCheckWarn(Long eid, Long projectId, List<Long> batchIdList);

    /**
     * 单品列表
     *
     * @param singleAllSearchCmd
     * @return
     */
    Page<SingleAllSearchBo> singleSearch(SingleAllSearchCmd singleAllSearchCmd);

    /**
     * 单品详情列表
     *
     * @param singleDetailSearchCmd
     * @return
     */
    Page<SingleDetailResultBo> singleDetailQuery(SingleDetailSearchCmd singleDetailSearchCmd);

    /**
     * 查询批次下 质控项中检测样品总数、不合格数
     *
     * @param productionBatchId,eid
     * @return
     */
    List<SampleCountInfoBo> selectSampleCount(Long productionBatchId,Long eid);

    Page<ItemSampleSearchBo> searchSampleList(ItemSampleSearchCmd searchCmd);

    List<EnterpriseInfoBo> selectAllEnterprise();

    /**
     * 统计批次下各个状态的数量
     * @param param
     * @return
     */
    List<EntBatchResultCountBo> selectByEntIdAndBatchId(ItemTaskCountParam param);

    List<ItemEntBatchCountBo> itemCountByEntIdAndBatchId(ItemTaskCountParam param);

    ItemRelDataBo relData(Long projectId, List<Long> productionBatchIds, Long eId);

    /**
     * 通过排产计划ids查询相关任务信息
     * @param productionBatchIds
     * @return
     */
    List<BrainCheckItemTask> selectTasksByBatchIds(List<Long> productionBatchIds);

    void deleteLogicBatchTask(List<Long> taskId);

    void deleteLogicBatchTaskByUUId(List<String> uuid);

    void updateRecheckCodeUpdateLatest(Set<String> recheckCodeUpdateLatest);

    List<BrainCheckItemTask> wash(int limit);


    Page<ItemDetailErrorInfo> selectByErrorInfo(ItemErrorPageCmd baseCmd);

    List<SleuthCheckItemStatisticsBo> queryStatistics(Date startTime, Date endTime);

    /**
     * 质量异常协同信息-异常概述
     * @param cmd
     * @return
     */
    List<ExceptionSurveyBo> queryGoodsAnomalyCount(QueryAbnormalCountCmd cmd);

    /**x
     * 质量异常协同信息-时间分布
     * @param cmd
     * @return
     */
    List<AnomalyCountByTimeBo> queryAnomalyByTime(ProcessedListCmd cmd);

    /**
     * 成品完检异常数量统计
     * @param param
     * @return
     */
    Long qualityAbnormalTotal(QualityIndexQueryCmd param);

    /**
     * 成品 更新异常处理信息
     * @param cmd
     * @return
     */
    Integer updateAbnormalDisposeInfo(UpdateStatisticsDisposeCmd cmd);

    /**
     * 单品数据分页查询
     * @param startId
     * @param entId
     * @return
     */
    List<BrainCheckItemTask> selectSingleTask(Long startId,Long entId,Long endId);

    /**
     * 根据ennCode 批量查询最新的task
     * @param ennCodes
     * @return
     */
    List<BrainCheckItemTask> selectByEnnCodes(List<String> ennCodes);

    /**
     * 查询指标分布
     * @return
     */
    List<ItemIndexDistributionBo> queryDistributionBo(ItemIndexDistributionCmd cmd);

    /**
     * 查询批次异常商品数
     * @param goodsCountCmd
     * @return
     */
    List<AbnormalGoodsCountBo> batchGoodsAnomalyCount(QualityIndexQueryCmd goodsCountCmd);

    /**
     * 根据disposeInfoId 查询被处理过的任务ID
     * @param disposeInfoId
     * @return
     */
    List<Long> queryTaskIdsByDisposeInfoId(Long disposeInfoId);

     List<Long> queryItemNameInfo(Long enterpriseId, String itemName, Date startTime, Date endTime);


    Date getMaxCheckTimeByItemName(Long enterpriseId, String batchNo, String itemName);

    /**
     * 处理结论修改
     * @param disposeResultType
     * @return
     */
    Integer updateByDisposeInfoId(Integer disposeResultType,Integer disposeResult,Long disposeInfoId);

    /**
     * 查询批次 单品数
     * @param batchIds
     * @param entIds
     * @param categoryUniqueCodes
     * @return
     */
    List<EntBatchProducedCountBo> selectProducedNumByBatchInfo(List<Long> batchIds, List<Long> entIds, List<String> categoryUniqueCodes);
}
