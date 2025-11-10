package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemDetailStatisticsAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/26 10:04
 * @menu 失真率相关接口
 */
@RestController
@RequestMapping("/deviate")
public class DeviateStatisticsController {

    @Autowired
    private ItemStatisticsAppService itemStatisticsAppService;

    @Autowired
    private ItemDetailStatisticsAppService itemDetailStatisticsAppService;

    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;


    @PostMapping("/goods/contrast")
    @ApiOperation("商品数据对比列表（zjy）")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<GoodsDeviateContrastVo>> goodsDataDeviate(@RequestBody @Valid GoodsDeviateParam param) {
        GoodsDeviateCmd cmd = BeanMapperUtils.copyProperties(param,GoodsDeviateCmd.class);
        PagedResultVo<GoodsDeviateContrastBo> bo = bigDataSleuthHandler.queryGoodsDeviateContras(cmd);
        List<GoodsDeviateContrastVo> vos = BeanMapperUtils.copyProperties(bo.getRecords(),GoodsDeviateContrastVo.class);
        return Resp.ok(PageConverter.pagedResult(vos,bo.getTotal(),bo.getPageNum(),bo.getPageSize()));
    }

    @PostMapping("/goods/detail")
    @ApiOperation("商品数据明细列表（zjy）")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<GoodsDeviateDataDetailVo>> goodsDataDetailDeviate(@RequestBody @Valid GoodsDeviateParam param) {
        GoodsDeviateCmd cmd = BeanMapperUtils.copyProperties(param,GoodsDeviateCmd.class);
        PagedResultVo<GoodsDeviateDataDetailBo> bo = bigDataSleuthHandler.queryGoodsDeviateDetail(cmd);
        List<GoodsDeviateDataDetailVo> vos = BeanMapperUtils.copyProperties(bo.getRecords(),GoodsDeviateDataDetailVo.class);
        return Resp.ok(PageConverter.pagedResult(vos,bo.getTotal(),bo.getPageNum(),bo.getPageSize()));
    }

    @PostMapping("/batch/contrast")
    @ApiOperation("批次数据对比列表（zjy）")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<BatchDeviateContrastVo>> batchDataDeviate(@RequestBody @Valid BatchDeviateParam param) {
        BatchDeviateCmd cmd = BeanMapperUtils.copyProperties(param,BatchDeviateCmd.class);
        PagedResultVo<BatchDeviateContrastBo> bo = bigDataSleuthHandler.queryBatchDeviateInfo(cmd);
        List<BatchDeviateContrastVo> vos = BeanMapperUtils.copyProperties(bo.getRecords(),BatchDeviateContrastVo.class);
        return Resp.ok(PageConverter.pagedResult(vos,bo.getTotal(),bo.getPageNum(),bo.getPageSize()));
    }


    @PostMapping("/batch/detail")
    @ApiOperation("批次数据详情列表（zjy）")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<BatchDeviateDataDetailVo>> batchDataDetailDeviate(@RequestBody @Valid BatchDeviateParam param) {
        BatchDeviateCmd cmd = BeanMapperUtils.copyProperties(param,BatchDeviateCmd.class);
        PagedResultVo<BatchDeviateDataDetailBo> bo = bigDataSleuthHandler.queryBatchDeviateDetail(cmd);
        List<BatchDeviateDataDetailVo> vos = BeanMapperUtils.copyProperties(bo.getRecords(),BatchDeviateDataDetailVo.class);
        return Resp.ok(PageConverter.pagedResult(vos,bo.getTotal(),bo.getPageNum(),bo.getPageSize()));
    }


    @PostMapping("/batch/update/record")
    @ApiOperation("批次分析记录（zjy）")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult updateBatchDataAnalysisRecord(@RequestBody UpdateAnalysisRecordInfoParam param){
        UpdateAnalysisRecordInfoCmd cmd = BeanMapperUtils.copyProperties(param,UpdateAnalysisRecordInfoCmd.class);
        bigDataSleuthHandler.updateAnalysisRecord(cmd);
        return Resp.ok();
    }

    @ApiOperation("质控偏差分析监督-商品概览（czy）")
    @PostMapping("/deviation/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<DistortionSearchVo>> deviationSearch(@RequestBody @Valid DeviationSearchParam param) {
        DeviationSearchCmd deviationSearchCmd = BeanMapperUtils.copyProperties(param, DeviationSearchCmd.class);
        PagedResultVo<DistortionSearchBo> boPagedResultVo = itemStatisticsAppService.deviationSearch(deviationSearchCmd);
        List<DistortionSearchVo> distortionSearchVos = BeanMapperUtils.copyProperties(boPagedResultVo.getRecords(), DistortionSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(distortionSearchVos, boPagedResultVo.getTotal(), boPagedResultVo.getPageNum(), boPagedResultVo.getPageSize()));
    }

    @ApiOperation("检测数据明细-生产批次下拉列表（czy）")
    @PostMapping("/batch/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<String>> batchQuery(@RequestBody @Valid BatchQueryParam param) {
        BatchQueryCmd batchQueryCmd = BeanMapperUtils.copyProperties(param, BatchQueryCmd.class);
        List<String> batchList = itemStatisticsAppService.batchQuery(batchQueryCmd);
        return Resp.ok(batchList);
    }

    @ApiOperation("检测数据明细（czy）")
    @PostMapping("/inspection/detail/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<InspectionDataDetailVo> inspectionDataDetail(@RequestBody @Valid InspectionDataDetailParam param) {
        InspectionDataDetailCmd inspectionDataDetailCmd = BeanMapperUtils.copyProperties(param, InspectionDataDetailCmd.class);
        InspectionDataDetailBo inspectionDataDetail = itemStatisticsAppService.inspectionDataDetail(inspectionDataDetailCmd);
        InspectionDataDetailVo inspectionDataDetailVo = BeanMapperUtils.copyProperties(inspectionDataDetail, InspectionDataDetailVo.class);
        return Resp.ok(inspectionDataDetailVo);
    }


    @ApiOperation("各个仓的检测数据对比")
    @PostMapping("/instorage/statistics")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckWarehouseStatisticsVo> queryCheckStatistics(@RequestBody WareHouseStatisticsParam param){
        InStorageBatchCmd inStorageBatchCmd = BeanMapperUtils.copyProperties(param,InStorageBatchCmd.class);
        InStorageBatchStatisticsBo statisticsBo = itemDetailStatisticsAppService.queryWarehouseStatistics(inStorageBatchCmd);
        CheckWarehouseStatisticsVo statisticsVo = BeanMapperUtils.copyProperties(statisticsBo,CheckWarehouseStatisticsVo.class);
        return Resp.ok(statisticsVo);
    }
}
