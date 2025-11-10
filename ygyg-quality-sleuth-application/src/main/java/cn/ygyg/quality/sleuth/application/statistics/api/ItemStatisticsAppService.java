package cn.ygyg.quality.sleuth.application.statistics.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.PullDataModel;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemErrorCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemMonitorBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ErrorItemInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ScreenSearchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.instorage.QualityItemDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckItemErrorBaseCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ScreenDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemErrorCountCmd;

import java.util.Date;

import cn.ygyg.quality.sleuth.application.model.bo.QualityIndexBo;
import cn.ygyg.quality.sleuth.application.model.bo.SupplierQualityBo;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;

import java.util.List;
import java.util.Set;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/16 2:21 PM
 * @menu
 */
public interface ItemStatisticsAppService {
    /**
     * 入库质检异常项统计
     *
     * @param countCmd
     * @return
     */
    List<CheckItemErrorCountBo> countQualityItemError(ItemErrorCountCmd countCmd);

    /**
     * 入库质检 质控检测
     *
     * @param baseCmd
     * @return
     */
    List<CheckItemMonitorBo> selectQualityItemMonitorList(CheckItemErrorBaseCmd baseCmd);

    /**
     * 入库检异常检测明细
     * @param itemDetailCmd
     * @return
     */
    PagedResultVo<QualityItemDetailBo> pageQualityItem(ItemDetailCmd itemDetailCmd);

    /**
     * 入库检异常质检项
     * @param baseCmd
     * @return
     */
    List<ErrorItemInfoBo> selectErrorItemInfo(CheckItemErrorBaseCmd baseCmd);

    void insertList(PullDataModel  pullDataModel);

    /**
     * 质检项名称
     *
     * @param countCmd
     * @return
     */
    List<String> qualityItemList(ItemErrorCountCmd countCmd);

    /**
     * 拉取生产数据时间
     *
     * @param endTime        结束时间
     * @param statisticsType 数据类型
     */
    void pullProdDataByTime(Date startTime, Date endTime, int statisticsType, Date statisticsTime);


    /**
     * 拉取运营数据时间
     *
     * @param endTime        结束时间
     * @param statisticsType 数据类型
     */
    void pullOperationDataByTime(Date startTime, Date endTime, int statisticsType, Date statisticsTime);

    /**
     * 查询供应商质量监督列表
     *
     * @param supplierQualityCmd
     * @return
     */
    PagedResultVo<SupplierQualityBo> supplierQualitySearch(SupplierQualityCmd supplierQualityCmd);

    /**
     * 质量指标查询
     *
     * @param qualityIndexCmd
     * @return
     */
    List<QualityIndexBo> qualityIndexQuery(QualityIndexCmd qualityIndexCmd);

    /**
     * 质控商品统计
     *
     * @param qualityIndexCmd
     * @return
     */
    CommodityStatisticsBo commodityStatisticsQuery(QualityIndexCmd qualityIndexCmd);

    /**
     * 质控指标详情
     *
     * @param qualityIndexCmd
     * @return
     */
    QualityIndexDetailBo qualityIndexDetail(QualityIndexCmd qualityIndexCmd);

    /**
     * 质量质控执行情况查看-基本详情
     *
     * @param supplierQualityCmd
     * @return
     */
    List<qualityDetailQueryBo> qualityDetailQuery(SupplierQualityCmd supplierQualityCmd);

    /**
     * 质量监控查询
     *
     * @param supplierQualityCmd
     * @return
     */
    List<QualityMonitoringBo> alarmMonitoringQuery(SupplierQualityCmd supplierQualityCmd);

    /**
     * 质量异常协同信息-质量异常信息
     *
     * @param supplierQualityCmd
     * @return
     */
    QualityAbnormalBo qualityAbnormalQuery(SupplierQualityCmd supplierQualityCmd);

    /**
     * 质量异常协同信息-质控异常模块列表
     *
     * @param supplierQualityCmd
     * @return
     */
    List<AbnormalModuleBo> abnormalModuleQuery(SupplierQualityCmd supplierQualityCmd);

    /**
     * 质量异常协同信息-影响范围
     *
     * @param influenceRangeCmd
     * @return
     */
    InfluenceRangeBo influenceRangeQuery(InfluenceRangeCmd influenceRangeCmd);

    /**
     * 企业管理分类查询
     *
     * @param enterpriseId
     * @return
     */
    List<ClassifyQueryBo> classifyQuery(Long enterpriseId);


    /**
     * 检测项详情
     * @param detailCmd
     * @return
     */
    List<SleuthScreenItemDetailBo> checkDetail(ScreenDetailCmd detailCmd);



    List<ScreenSearchBo> queryScreenSearch(Integer classType);

    Date getMaxCheckTimeByItemName(Long enterpriseId,String batchNo, String itemName);

    void processBugDeCrease();

    /**
     *
     * @param deviationSearchCmd
     * @return
     */
    PagedResultVo<DistortionSearchBo> deviationSearch(DeviationSearchCmd deviationSearchCmd);

    /**
     * 检测数据明细-生产批次下拉列表
     * @param batchQueryCmd
     * @return
     */
    List<String> batchQuery(BatchQueryCmd batchQueryCmd);

    /**
     * 检测数据明细
     * @param inspectionDataDetailCmd
     * @return
     */
    InspectionDataDetailBo inspectionDataDetail(InspectionDataDetailCmd inspectionDataDetailCmd);
}
