package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.BatchDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.BatchInfoListCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.SingleDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.SingleSearchCmd;
import cn.ygyg.quality.sleuth.application.service.api.ControlCenterAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemDetailStatisticsAppService;
import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.ProjectBatchListVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.RawBatchDetailQueryVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;


import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/13 9:47
 * @menu 平台运营质控中心数据详情New
 */
@RestController
@RequestMapping("/brain/platform/center")
public class PlatformCenterController {
    @Autowired
    private ControlCenterAppService controlCenterAppService;

    @Autowired
    private ItemDetailStatisticsAppService itemDetailStatisticsAppService;


    @ApiOperation("平台运营单品列表(czy)")
    @PostMapping("/single/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<SingleSearchVo>> singleSearch(@RequestBody SingleSearchParam param) {
        SingleSearchCmd singleSearchCmd = BeanMapperUtils.copyProperties(param, SingleSearchCmd.class);
        singleSearchCmd.setType(YesOrNo._0.getCode());
        PagedResultVo<SingleSearchBo> singleSearchBos = controlCenterAppService.singleSearch(singleSearchCmd);
        List<SingleSearchVo> singleSearchVos = BeanMapperUtils.copyProperties(singleSearchBos.getRecords(), SingleSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(singleSearchVos, singleSearchBos.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("平台运营单品详情列表(czy)")
    @PostMapping("/single/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<SingleDetailVo>> singleDetailQuery(@RequestBody SingleDetailParam param) {
        SingleDetailCmd singleDetailCmd = BeanMapperUtils.copyProperties(param, SingleDetailCmd.class);
        PagedResultVo<SingleDetailBo> singleDetailQuery = controlCenterAppService.singleDetailQuery(singleDetailCmd);
        List<SingleDetailVo> singleDetailVos = BeanMapperUtils.copyProperties(singleDetailQuery.getRecords(), SingleDetailVo.class);
        return Resp.ok(PageConverter.pagedResult(singleDetailVos, singleDetailQuery.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("平台批次详情列表(czy)")
    @PostMapping("/batch/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<BatchDetailVo>> batchDetailQuery(@RequestBody @Validated BatchDetailParam param) {
        BatchDetailCmd batchDetailCmd = BeanMapperUtils.copyProperties(param, BatchDetailCmd.class);
        PagedResultVo<BatchDetailBo> boPagedResultVo = controlCenterAppService.batchDetailQuery(batchDetailCmd);
        List<BatchDetailVo> batchDetailVos = BeanMapperUtils.copyProperties(boPagedResultVo.getRecords(), BatchDetailVo.class);
        return Resp.ok(PageConverter.pagedResult(batchDetailVos, boPagedResultVo.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("平台运营单品详情基本信息(czy)")
    @PostMapping("/single/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<SingleInfoVo> singleInfoQuery(@RequestBody SingleParam<String> ennCode) {
        SingleInfoBo singleDetailQuery = controlCenterAppService.singleInfoQuery(ennCode.get());
        SingleInfoVo singleInfoVo = BeanMapperUtils.copyProperties(singleDetailQuery, SingleInfoVo.class);
        return Resp.ok(singleInfoVo);
    }


    @ApiOperation(value = "批次列表(平台) -zjy")
    @PostMapping("/batch/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ProjectBatchListVo>> projectBatcnList(@Valid @RequestBody PlatformBatchListParam param) {
        BatchInfoListCmd cmd = BeanMapperUtils.copyProperties(param, BatchInfoListCmd.class);
        List<ProjectBatchListBo> bos = controlCenterAppService.queryBatchInfo(cmd);
        List<ProjectBatchListVo> vos = BeanMapperUtils.copyProperties(bos, ProjectBatchListVo.class);
        return Resp.ok(vos);
    }

    @ApiOperation("生产批次详情信息(平台)-zjy")
    @PostMapping("detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<BatchInfoVo> productionBatchDetail(@Valid @RequestBody PlatformBatchListParam param) {
        BatchInfoListCmd cmd = BeanMapperUtils.copyProperties(param, BatchInfoListCmd.class);
        BatchInfoBo batchInfoBo = controlCenterAppService.productionBatchInfo(cmd);
        BatchInfoVo batchInfoVo = BeanMapperUtils.copyProperties(batchInfoBo, BatchInfoVo.class);
        return Resp.ok(batchInfoVo);
    }

    @ApiOperation("质控中心批次单品详情通用二级列表-chenzhongyu")
    @PostMapping("/item/detail/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<HalfCheckItemTaskDetailVo>> itemDetailQuery(@RequestBody SingleParam<String> recheckCode) {
        List<HalfCheckItemTaskDetailBo> rawBatchDetailQuery = controlCenterAppService.itemDetailQuery(recheckCode.get());
        List<HalfCheckItemTaskDetailVo> rawBatchDetailQueryVos = BeanMapperUtils.copyProperties(rawBatchDetailQuery, HalfCheckItemTaskDetailVo.class);
        return Resp.ok(rawBatchDetailQueryVos);
    }


    @ApiOperation("生产质控指标稳定性-sd")
    @PostMapping("/prod/item/detail/values")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ItemDetailValuesVo> itemProdDetailValues(@Valid @RequestBody ItemDetailValuesParam itemDetailValuesParam) {
        ItemDetailValuesBo itemDetailValuesBo = itemDetailStatisticsAppService.queryItemDetailValues(itemDetailValuesParam.getStarTime(), itemDetailValuesParam.getEndTime(), itemDetailValuesParam.getItemDetailName(),
                itemDetailValuesParam.getClassType(), itemDetailValuesParam.getEnterpriseId(), SceneTypeEnum.FINISHED_PRODUCT,itemDetailValuesParam.getGoodsCode());
        return Resp.ok(BeanMapperUtils.copyProperties(itemDetailValuesBo, ItemDetailValuesVo.class));
    }


    @ApiOperation("入库检质控指标稳定性-sd")
    @PostMapping("/check/item/detail/values")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ItemDetailValuesVo> itemCheckDetailValues(@Valid @RequestBody ItemDetailValuesParam itemDetailValuesParam) {
        ItemDetailValuesBo itemDetailValuesBo = itemDetailStatisticsAppService.queryItemDetailValues(itemDetailValuesParam.getStarTime(), itemDetailValuesParam.getEndTime(), itemDetailValuesParam.getItemDetailName(),
                itemDetailValuesParam.getClassType(), itemDetailValuesParam.getEnterpriseId(), SceneTypeEnum.WAREHOUSING_INSPECTION,itemDetailValuesParam.getGoodsCode());
        return Resp.ok(BeanMapperUtils.copyProperties(itemDetailValuesBo, ItemDetailValuesVo.class));
    }


    @ApiOperation("生产质控指标项名称-sd")
    @PostMapping("/prod/item/detail/names")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<String>> itemProdDetailNames(@Valid @RequestBody ItemDetailNamesParam itemDetailNamesParam) {
        return Resp.ok(itemDetailStatisticsAppService.queryItemDetailName(itemDetailNamesParam.getStarTime(), itemDetailNamesParam.getEndTime(), itemDetailNamesParam.getItemNames(), itemDetailNamesParam.getClassType(),
                itemDetailNamesParam.getEnterpriseId(), SceneTypeEnum.FINISHED_PRODUCT,itemDetailNamesParam.getGoodsCode()));
    }


    @ApiOperation("入库检质控指标名称-sd")
    @PostMapping("/check/item/detail/names")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<String>> itemCheckDetailNames(@Valid @RequestBody ItemDetailNamesParam itemDetailValuesParam) {
        return Resp.ok(itemDetailStatisticsAppService.queryItemDetailName(itemDetailValuesParam.getStarTime(), itemDetailValuesParam.getEndTime(), itemDetailValuesParam.getItemNames(), itemDetailValuesParam.getClassType(),
                itemDetailValuesParam.getEnterpriseId(), SceneTypeEnum.WAREHOUSING_INSPECTION,itemDetailValuesParam.getGoodsCode()));
    }

}
