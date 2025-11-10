package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemErrorCountCmd;
import com.github.pagehelper.Page;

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
public interface SleuthCheckItemStatisticsService extends IBaseService<SleuthCheckItemStatistics> {
    /**
     * 入库 质检项
     * @param baseCmd
     * @return
     */
    List<ErrorItemInfoBo> selectQualityItemInfo(ItemErrorCountCmd baseCmd);

    /**
     * 供应商质量监督列表查询
     * @param supplierQualitySearchCmd
     * @return
     */
    Page<SleuthCheckItemStatistics> supplierQualitySearch(SupplierQualitySearchCmd supplierQualitySearchCmd);

    /**
     * 质控异常统计
     *
     * @param countCmd
     * @return
     */
    List<CheckItemErrorCountBo> selectListByCmd(IndexItemCountCmd countCmd);

    /**
     * 质控项异常查询
     *
     * @param baseCmd
     * @param type -- 区分全链和质检
     * @return
     */
    List<CheckItemMonitorBo> selectItemListByParam(CheckItemErrorBaseCmd baseCmd,String type);

    /**
     * 全链 质控检测
     * @param cmd
     * @return
     */
    List<CheckItemMonitorBo> selectSleuthDayItem(DayItemStatisticsCmd cmd);

    /**
     * 异常原因统计
     *
     * @param baseCmd
     * @return
     */
    List<ErrorReasonCountBo> countErrorReason(CheckItemErrorBaseCmd baseCmd);

    /**
     * 入库质检质检项异常统计
     * @param countCmd
     * @return
     */
    List<CheckItemErrorCountBo> countInstorageItemError(ItemErrorCountCmd countCmd);

    /**
     * 入库检质检异常明细
     * @param itemDetailCmd
     * @return
     */
    Page<SleuthCheckItemStatistics> pageQualityItem(ItemDetailCmd itemDetailCmd);

    /**
     * 异常质控项
     * @param baseCmd
     * @return
     */
    List<ErrorItemInfoBo> selectErrorItemInfo(CheckItemErrorBaseCmd baseCmd);

    /**
     * 获取这些企业下的所有聚合数据
     * @param supplierQualitySearchCmd
     * @return
     */
    List<SupplierQualitySearchBo> selectListByEnterpriseIds(SupplierQualitySearchCmd supplierQualitySearchCmd);

    /**
     * 根据类目质检项企业查询相应的数量
     * @param qualityIndexQueryCmd
     * @return
     */
    QualityIndexQueryBo  selectQualityIndex(QualityIndexQueryCmd qualityIndexQueryCmd);

    /**
     * 根据企业和类目获取影响的批次数量
     * @param param
     * @return
     */
    Long selectBatchNumber(BatchStatisticsCmd param);

    /**
     * 获取企业类目下所有项待处理数量和已处理数量
     * @param param
     * @return
     */
    List<SleuthCheckItemStatistics> abnormalModuleQuery(QualityIndexQueryCmd param);

    /**
     * 获取pe管场景下的质检项名称
     * @param rawCmd
     * @return
     */
    List<SleuthCheckItemStatistics> queryItemNames(QualityIndexQueryCmd rawCmd);

    /**
     * 获取质控下的所有类目批次集合
     * @param qualityIndexQueryCmd
     * @return
     */
    List<SleuthCheckItemStatistics> selectItemCategoryList(QualityIndexQueryCmd qualityIndexQueryCmd);

    /**
     * 更新Statistics
     * @param cmd
     * @return
     */
    Integer updateDisposeStatistics(UpdateStatisticsDisposeCmd cmd);

    /**
     * 根据场景查询总数
     * @param rawCmd
     * @return
     */
    SleuthCheckItemStatistics queryCountGroupByScene(QualityIndexQueryCmd rawCmd);

    void deleteStatistics(Date endTime, int statisticsType);

    /**
     * 删除质检的数据
     * @param startDate
     * @param endDate
     */
    void updateCheckData(String startDate, String endDate);
    /**
     * 查询最大检测日期
     * @param cmd
     * @return
     */
    Date queryMaxStatistics(QueryMaxStatisticsDateCmd cmd);

    /**
     * 企业管理分类
     * @param enterpriseId
     * @return
     */
    List<SleuthCheckItemStatistics> classifyQuery(Long enterpriseId);

    /**
     * pe管相关批量查询
     * @param rawCmd
     * @return
     */
    List<QualityIndexQueryBo> selectPeStatisticsListVo(QualityIndexQueryCmd rawCmd);

    void updateDisposeDefaultStatistics(Set<Long> itemStatisticsIds);

    /**
     * 查询静液压和原料数据
     * @param rawCmd
     * @return
     */
    List<SupplierQualityStatisticBo> peStatistic(QualityIndexQueryCmd rawCmd);

    void updateCreateTimeStatisticsIds(Set<Long> updateCreateTimeStatisticsIds);

    Date maxTime(UpdateStatisticsDisposeCmd cmd);

    Integer queryRepeatSubmit(UpdateStatisticsDisposeCmd cmd);


    /**
     * 检测详情
     * @param detailCmd
     * @return
     */
    List<ScreenDetailBo> checkedDetail(ScreenDetailCmd detailCmd);

    List<ScreenSearchBo> queryScreenSearch(Integer classType);

    List<String> queryDisposedBatchList(UpdateStatisticsDisposeCmd cmd);

    List<SleuthCheckItemStatistics> findBugDeCrease();

}