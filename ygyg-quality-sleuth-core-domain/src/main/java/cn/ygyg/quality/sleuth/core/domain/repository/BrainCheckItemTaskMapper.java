package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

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
public interface BrainCheckItemTaskMapper extends Mapper<BrainCheckItemTask> {
    /**
     * 查询单品列表
     *
     * @param query
     * @return
     */
    Page<SingleAllSearchBo> singleSearch(SingleAllSearchCmd query);


    List<ProjectItemTaskNodeBo> selectListByParam(TaskItemQueryCmd queryCmd);

    /**
     * 单品详情列表
     *
     * @param query
     * @return
     */
    Page<SingleDetailResultBo> singleDetailQuery(SingleDetailSearchCmd query);

    /**
     * 查询质控项下 样品总数，样品不合格数
     *
     * @param productionBatchId,goodsCode
     * @return
     */
    List<SampleCountInfoBo> selectSampleCount(@Param("productionBatchId") Long productionBatchId, @Param("eid") Long eid);
    /**
     * 当enncode为空时  查询不合格数量
     * @param productionBatchId
     * @param eid
     * @return
     */
    List<SampleCountInfoBo> enncodeBadCount(@Param("productionBatchId") Long productionBatchId, @Param("eid") Long eid);
    /**
     * 当enncode不为空时 查询不合格数（适用于复检）
     * @param productionBatchId
     * @param eid
     * @return
     */
    List<SampleCountInfoBo> batchBadCount(@Param("productionBatchId") Long productionBatchId, @Param("eid") Long eid);

    /**
     * 查询质控项不合格对应的样品列表
     *
     * @param sampleSearchCmd
     * @return
     */
    Page<ItemSampleSearchBo> selectItemSampleList(ItemSampleSearchCmd sampleSearchCmd);


    List<EnterpriseInfoBo> selectAllEnterprise();

    /**
     * 查询批次在每个生产商中不合格并没有处理的数量
     *
     * @param param
     * @return
     */
    List<EntBatchResultCountBo> countNotHandledByBatchIdAndEntId(ItemTaskCountParam param);


    /**
     * 统计结果按照项分组
     * @param param
     * @return
     */
    List<ItemEntBatchCountBo> countItemNotHandledByBatchIdAndEntId(ItemTaskCountParam param);

    BrainCheckItemTask relNotRedData(@Param("projectId") Long projectId, @Param("productionBatchIds") List<Long> productionBatchIds, @Param("eId") Long eId);


    /**
     * 查询待处理预警
     *
     * @param eid
     * @param projectId
     * @param batchIdList
     * @return
     */
    List<BrainCheckItemTask> queryCheckWarn(@Param("eid") Long eid, @Param("projectId") Long projectId,
                                            @Param("batchIdList") List<Long> batchIdList);

    /**
     * 通过排产计划ids查询相关任务信息
     * @param productionBatchIds
     * @return
     */
    List<BrainCheckItemTask> selectTasksByBatchIds(@Param("productionBatchIds")List<Long> productionBatchIds);

    void deleteLogicBatchTask(@Param("taskIds") List<Long> taskIds);

    void updateRecheckCodeUpdateLatest(@Param("recheckCodes") Set<String> recheckCodes);
    void deleteLogicBatchTaskByUuid(@Param("uuids") List<String> uuids);

    List<BrainCheckItemTask> wash(@Param("limit") int limit);


    /**
     * 质控异常明细
     *
     * @param baseCmd
     * @return
     */
    Page<ItemDetailErrorInfo> selectFailItemDetailInfo(ItemErrorPageCmd baseCmd);

    List<SleuthCheckItemStatisticsBo> queryStatistics(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 查询质检项异常影响商品个数
     * @return
     */
    List<ExceptionSurveyBo> queryExceptionGoodsCount(QueryAbnormalCountCmd cmd);


    /**
     * 按时间分布查询
     * @return
     */
    List<AnomalyCountByTimeBo> queryAnomalyCountByTime(@Param("itemName")String itemName,@Param("enterpriseId") Long enterpriseId,@Param("scopeType") Integer scopeType);
    /**
     * 成品完检异常数量统计
     * @param param
     * @return
     */
    Long qualityAbnormalTotal(QualityIndexQueryCmd param);


    Integer updateAbnormalDisposeInfo(UpdateStatisticsDisposeCmd cmd);

    /**
     * 查询单品检测数据
     * @return
     */
    List<BrainCheckItemTask> selectSingleData(@Param("startId") Long startId,@Param("entId") Long entId,@Param("endId") Long endId);

    /**
     * 根据ennCode 查询
     * @return
     */
    List<BrainCheckItemTask> selectByEnnCodeList(@Param("codeList") List<String> ennCodes);
    /**
     * 查询指标分布
     * @return
     */
    List<ItemIndexDistributionBo> selectItemIndexDistributionBos(ItemIndexDistributionCmd cmd);

    /**
     * 查询批次异常商品数
     * @param goodsCountCmd
     * @return
     */
    List<AbnormalGoodsCountBo> batchGoodsAnomalyCount(QualityIndexQueryCmd goodsCountCmd);

    /**
     * 查询该处理批次下的任务ID集合
     * @param disposeInfoId
     * @return
     */
    List<Long> selectTaskIdByDisposeInfoId(@Param("disposeInfoId") Long disposeInfoId);

    List<Long> queryItemNameInfo(@Param("enterpriseId") Long enterpriseId,@Param("itemName") String itemName,@Param("startTime") Date startTime,@Param("endTime") Date endTime);
    Date getMaxCheckTimeByItemName(@Param("enterpriseId") Long enterpriseId, @Param("batchNo") String batchNo, @Param("itemName") String itemName);

    Integer updateTaskByDisposeInfoId(@Param("disposeResultType")Integer disposeResultType,@Param("disposeResult") Integer disposeResult,@Param("disposeInfoId")Long disposeInfoId);


    /**
     * 查询批次下单品数
     * @param entIds 企业ID
     * @param batchIds 批次ID
     * @param categoryUniqueCodes 类目编码
     * @return
     */
    List<EntBatchProducedCountBo> selectProducedNumByBatchInfo(@Param("entIds") List<Long> entIds, @Param("batchIds") List<Long> batchIds, @Param("categoryUniqueCodes") List<String> categoryUniqueCodes);


}