package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemErrorCountCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;
import java.util.Set;

/**
 * sleuth_check_item_statistics
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/05/16 10:42
 */
public interface SleuthCheckItemStatisticsMapper extends Mapper<SleuthCheckItemStatistics> {

    /**
     * 质控异常统计
     *
     * @param countCmd
     * @return
     */
    List<CheckItemErrorCountBo> selectErrorListByParam(IndexItemCountCmd countCmd);


    /**
     * 每天质控项检测结果
     *
     * @param baseCmd
     * @return
     */
    List<CheckItemMonitorBo> selectErrorCheckItemList(@Param("base") CheckItemErrorBaseCmd baseCmd, @Param("type") String type);


    /**
     * 每天质控项检测结果
     *
     * @param cmd
     * @return
     */
    List<CheckItemMonitorBo> selectErrorSleuthItemList(DayItemStatisticsCmd cmd);

    /**
     * 异常原因统计
     *
     * @param baseCmd
     * @return
     */
    List<ErrorReasonCountBo> countAbnormalReason(CheckItemErrorBaseCmd baseCmd);

    /**
     * 入库质检异常统计
     *
     * @param itemCountCmd
     * @return
     */
    List<CheckItemErrorCountBo> countInstorageErrorListByParam(ItemErrorCountCmd itemCountCmd);


    /**
     * 入库质检 异常明细
     */
    Page<SleuthCheckItemStatistics> selectQualityItemList(ItemDetailCmd detailCmd);

    /**
     * 异常质控项
     *
     * @param scenes
     * @return
     */
    List<ErrorItemInfoBo> selectErrorItemInfo(@Param("base") CheckItemErrorBaseCmd baseCmd, @Param("scenes") List<Integer> scenes, @Param("type") String type);

    /**
     * 供应商质量监督列表查询
     *
     * @param supplierQualitySearchCmd
     * @return
     */
    Page<SleuthCheckItemStatistics> supplierQualitySearch(SupplierQualitySearchCmd supplierQualitySearchCmd);

    /**
     * 获取这些企业下的所有聚合数据
     *
     * @param supplierQualitySearchCmd
     * @return
     */
    List<SupplierQualitySearchBo> selectListByEnterpriseIds(SupplierQualitySearchCmd supplierQualitySearchCmd);

    /**
     * 根据类目质检项企业查询相应的数量
     *
     * @param qualityIndexQueryCmd
     * @return
     */
    QualityIndexQueryBo selectQualityIndex(QualityIndexQueryCmd qualityIndexQueryCmd);

    /**
     * 根据企业和类目获取影响的批次数量
     *
     * @param param
     * @return
     */
    Long selectBatchNumber(BatchStatisticsCmd param);

    /**
     * 获取企业类目下所有项待处理数量和已处理数量
     *
     * @param param
     * @return
     */
    List<SleuthCheckItemStatistics> abnormalModuleQuery(QualityIndexQueryCmd param);

    /**
     * 获取pe管场景下的质检项名称
     *
     * @param rawCmd
     * @return
     */
    List<SleuthCheckItemStatistics> queryItemNames(QualityIndexQueryCmd rawCmd);

    /**
     * 获取质控下的所有类目批次集合
     *
     * @param qualityIndexQueryCmd
     * @return
     */
    List<SleuthCheckItemStatistics> selectItemCategoryList(QualityIndexQueryCmd qualityIndexQueryCmd);

    /**
     * 根据场景查询总数
     *
     * @param rawCmd
     * @return
     */
    SleuthCheckItemStatistics queryCountGroupByScene(QualityIndexQueryCmd rawCmd);

    Integer updateStatisticsDisposeInfo(UpdateStatisticsDisposeCmd cmd);

    void deleteStatistics(@Param("endTime") Date endTime, @Param("statisticsType") int statisticsType);

    /**
     * 删除入库质检统计的数据
     *
     * @param startDate
     * @param endDate
     */
    void updateCheckItemForDeleted(@Param("startDate") String startDate, @Param("endDate") String endDate);

    Date maxStatisticsDate(QueryMaxStatisticsDateCmd cmd);

    /**
     * 企业管理分类
     *
     * @param enterpriseId
     * @return
     */
    List<SleuthCheckItemStatistics> classifyQuery(@Param("enterpriseId") Long enterpriseId);

    /**
     * pe管相关批量查询
     *
     * @param rawCmd
     * @return
     */
    List<QualityIndexQueryBo> selectPeStatisticsListVo(QualityIndexQueryCmd rawCmd);

    void updateDisposeDefaultStatistics(@Param("itemStatisticsIds") Set<Long> itemStatisticsIds);

    List<SupplierQualityStatisticBo> peStatistic(QualityIndexQueryCmd rawCmd);

    void updateCreateTimeStatisticsIds(@Param("itemStatisticsIds") Set<Long> updateCreateTimeStatisticsIds);

    Date queryMaxCreateTime(UpdateStatisticsDisposeCmd cmd);

    Integer queryDisposeStatusIsTow(UpdateStatisticsDisposeCmd cmd);


    /**
     * 大屏检测详情
     * @param detailCmd
     * @return
     */
    List<ScreenDetailBo> selectByEntIdAndBatchNo(ScreenDetailCmd detailCmd);

    List<ScreenSearchBo> queryScreenSearch(@Param("classType") Integer classType);
    /**
     * 查询批次中有没有被处理过的批次
     * @param cmd
     * @return
     */
    List<String> queryDisposedStatisticsBatch(UpdateStatisticsDisposeCmd cmd);

    @Deprecated
    List<SleuthCheckItemStatistics> findBugDeCrease();
}