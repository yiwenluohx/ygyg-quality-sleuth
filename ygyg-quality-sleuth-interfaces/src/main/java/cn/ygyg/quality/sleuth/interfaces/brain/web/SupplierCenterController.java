package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.service.api.ControlCenterAppService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.ProjectBatchListVo;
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
 * @date: 2022/12/11 10:26
 * @menu 生产商质控中心相关接口New
 */
@RestController
@RequestMapping("/brain/supplier/center")
public class SupplierCenterController {
    @Autowired
    private ControlCenterAppService controlCenterAppService;


    @ApiOperation("批次详情列表(czy)")
    @PostMapping("/batch/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<BatchDetailVo>> batchDetailQuery(@RequestBody @Valid BatchDetailParam param) {
        BatchDetailCmd batchDetailCmd = BeanMapperUtils.copyProperties(param, BatchDetailCmd.class);
        PagedResultVo<BatchDetailBo> boPagedResultVo = controlCenterAppService.batchDetailQuery(batchDetailCmd);
        List<BatchDetailVo> batchDetailVos = BeanMapperUtils.copyProperties(boPagedResultVo.getRecords(), BatchDetailVo.class);
        return Resp.ok(PageConverter.pagedResult(batchDetailVos, boPagedResultVo.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("单品列表(czy)")
    @PostMapping("/single/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<SingleSearchVo>> singleSearch(@RequestBody @Valid SingleSearchParam param) {
        SingleSearchCmd singleSearchCmd = BeanMapperUtils.copyProperties(param, SingleSearchCmd.class);
        singleSearchCmd.setEid(LocalContext.getEid());
        PagedResultVo<SingleSearchBo> singleSearchBos = controlCenterAppService.singleSearch(singleSearchCmd);
        List<SingleSearchVo> singleSearchVos = BeanMapperUtils.copyProperties(singleSearchBos.getRecords(), SingleSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(singleSearchVos, singleSearchBos.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("单品详情列表(czy)")
    @PostMapping("/single/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<SingleDetailVo>> singleDetailQuery(@RequestBody SingleDetailParam param) {
        SingleDetailCmd singleDetailCmd = BeanMapperUtils.copyProperties(param, SingleDetailCmd.class);
        PagedResultVo<SingleDetailBo> singleDetailQuery = controlCenterAppService.singleDetailQuery(singleDetailCmd);
        List<SingleDetailVo> singleDetailVos = BeanMapperUtils.copyProperties(singleDetailQuery.getRecords(), SingleDetailVo.class);
        return Resp.ok(PageConverter.pagedResult(singleDetailVos, singleDetailQuery.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation(value = "批次列表(供应商) -zjy")
    @PostMapping("/batch/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ProjectBatchListVo>> supplierProjectBatcnList(@Valid @RequestBody BatchInfoListParam param) {
        BatchInfoListCmd cmd = BeanMapperUtils.copyProperties(param, BatchInfoListCmd.class);
        cmd.setEid(LocalContext.getEid());
        List<ProjectBatchListBo> bos = controlCenterAppService.queryBatchInfo(cmd);
        List<ProjectBatchListVo> vos = BeanMapperUtils.copyProperties(bos, ProjectBatchListVo.class);
        return Resp.ok(vos);
    }


    @ApiOperation("生产商单品详情基本信息(czy)")
    @PostMapping("/single/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<SingleInfoVo> singleInfoQuery(@RequestBody SingleParam<String> ennCode) {
        SingleInfoBo singleDetailQuery = controlCenterAppService.singleInfoQuery(ennCode.get());
        SingleInfoVo singleInfoVo = BeanMapperUtils.copyProperties(singleDetailQuery, SingleInfoVo.class);
        return Resp.ok(singleInfoVo);
    }

    @ApiOperation("生产批次详情信息-zjy")
    @PostMapping("detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<BatchInfoVo> productionBatchDetail(@Valid @RequestBody BatchInfoListParam param) {
        BatchInfoListCmd cmd = BeanMapperUtils.copyProperties(param, BatchInfoListCmd.class);
        cmd.setEid(LocalContext.getEid());
        BatchInfoBo batchInfoBo = controlCenterAppService.productionBatchInfo(cmd);
        BatchInfoVo batchInfoVo = BeanMapperUtils.copyProperties(batchInfoBo, BatchInfoVo.class);
        return Resp.ok(batchInfoVo);
    }


}
