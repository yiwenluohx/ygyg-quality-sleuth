package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.DetailExtInfoCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchDetailSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchSearchCmd;
import cn.ygyg.quality.sleuth.application.service.api.RawMaterialAppService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.DetailExtInfoParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.RawBatchDetailSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.RawMaterialSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.HalfCheckItemTaskDetailVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.RawBatchTaskSearchVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.RawDetailInfoVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.RawMaterialSearchVo;
import cn.ygyg.quality.sleuth.interfaces.model.param.RawBatchItemParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.RawBatchDetailQueryVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.RawDetailSearchVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.RawBatchProjectItemVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.RawDetailSearchVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.RawSnProjectItemVo;
import com.google.common.collect.Lists;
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
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 15:16
 * @menu 产前质控中心相关接口
 */
@RestController
@RequestMapping("/raw/material")
public class RawMaterialController {

    @Autowired
    private RawMaterialAppService rawMaterialAppService;

    @ApiOperation("供应商原材料批次列表-chenzhongyu")
    @PostMapping("/batch/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<RawMaterialSearchVo>> rawBatchSearch(@Valid @RequestBody RawMaterialSearchParam param) {
        RawBatchSearchCmd rawBatchSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchSearchCmd.class);
        PagedResultVo<RawBatchSearchBo> rawBatchSearch = rawMaterialAppService.rawBatchSearch(rawBatchSearchCmd);
        List<RawMaterialSearchVo> rawMaterialSearchVoList = BeanMapperUtils.copyProperties(rawBatchSearch.getRecords(), RawMaterialSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(rawMaterialSearchVoList, rawBatchSearch.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("供应商原材料批次二级列表-chenzhongyu")
    @PostMapping("/batch/item/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<RawBatchProjectItemVo>> rawBatchProjectItemSearch(@Valid @RequestBody RawMaterialSearchParam param) {
        RawBatchSearchCmd rawBatchSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchSearchCmd.class);
        List<RawBatchProjectItemBo> rawBatchProjectItemBos = rawMaterialAppService.rawProjectItemSearch(rawBatchSearchCmd);
        List<RawBatchProjectItemVo> rawBatchProjectItemVoList = BeanMapperUtils.copyProperties(rawBatchProjectItemBos, RawBatchProjectItemVo.class);
        return Resp.ok(rawBatchProjectItemVoList);
    }

    @ApiOperation("供应商原材料批次三级列表-chenzhongyu")
    @PostMapping("/batch/three/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<RawBatchTaskSearchVo>> rawBatchItemSearch(@Valid @RequestBody RawMaterialSearchParam param) {
        RawBatchSearchCmd rawBatchSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchSearchCmd.class);
        PagedResultVo<RawBatchTaskSearchBo> rawBatchProjectItemBos = rawMaterialAppService.rawBatchTaskSearch(rawBatchSearchCmd);
        List<RawBatchTaskSearchVo> rawBatchProjectItemVoList = BeanMapperUtils.copyProperties(rawBatchProjectItemBos.getRecords(), RawBatchTaskSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(rawBatchProjectItemVoList, rawBatchProjectItemBos.getTotal(), param.getPageNum(), param.getPageSize()));

    }

    @ApiOperation("供应商原材料sn列表-chenzhongyu")
    @PostMapping("/sn/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<RawMaterialSearchVo>> rawSnSearch(@Valid @RequestBody RawMaterialSearchParam param) {
        RawBatchSearchCmd rawBatchSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchSearchCmd.class);
        PagedResultVo<RawBatchSearchBo> rawSnSearch = rawMaterialAppService.rawSnSearch(rawBatchSearchCmd);
        List<RawMaterialSearchVo> rawMaterialSearchVos = BeanMapperUtils.copyProperties(rawSnSearch.getRecords(), RawMaterialSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(rawMaterialSearchVos, rawSnSearch.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("供应商原材料sn二级列表-chenzhongyu")
    @PostMapping("/item/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<RawSnProjectItemVo>> rawSnProjectItemSearch(@Valid @RequestBody RawMaterialSearchParam param) {
        RawBatchSearchCmd rawBatchSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchSearchCmd.class);
        List<RawSnProjectItemBo> rawSnSearch = rawMaterialAppService.rawSnProjectIteSearch(rawBatchSearchCmd);
        List<RawSnProjectItemVo> rawSnProjectItemVos = BeanMapperUtils.copyProperties(rawSnSearch, RawSnProjectItemVo.class);
        return Resp.ok(rawSnProjectItemVos);
    }

    @ApiOperation("供应商原材料sn三级列表-chenzhongyu")
    @PostMapping("/item/three/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<HalfCheckItemTaskDetailVo>> rawSnItemQuery(@RequestBody SingleParam<Long> taskId) {
        List<HalfCheckItemTaskDetailBo> checkItemTaskDetailBos = rawMaterialAppService.rawSnItemQuery(taskId.get());
        List<HalfCheckItemTaskDetailVo> halfCheckItemTaskDetailVos = BeanMapperUtils.copyProperties(checkItemTaskDetailBos, HalfCheckItemTaskDetailVo.class);
        return Resp.ok(halfCheckItemTaskDetailVos);
    }

    @ApiOperation("供应商原材料批次详情一级列表-chenzhongyu")
    @PostMapping("/batch/detail/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<RawDetailSearchVo>> rawBatchDetailSearch(@RequestBody @Valid RawBatchDetailSearchParam param) {
        RawBatchDetailSearchCmd rawBatchDetailSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchDetailSearchCmd.class);
        rawBatchDetailSearchCmd.setValueType(YesOrNo._1.getCode());
        PagedResultVo<RawBatchDetailSearchBo> checkItemTaskDetailBos = rawMaterialAppService.rawBatchDetailSearch(rawBatchDetailSearchCmd);
        List<RawDetailSearchVo> rawDetailSearchVos = BeanMapperUtils.copyProperties(checkItemTaskDetailBos.getRecords(), RawDetailSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(rawDetailSearchVos, checkItemTaskDetailBos.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("供应商原材料单件详情二级列表-chenzhongyu")
    @PostMapping("/item/detail/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<HalfCheckItemTaskDetailVo>> rawBatchDetailQuery(@RequestBody SingleParam<String> recheckCode) {
        List<HalfCheckItemTaskDetailBo> rawBatchDetailQuery = rawMaterialAppService.rawBatchDetailQuery(recheckCode.get());
        List<HalfCheckItemTaskDetailVo> rawBatchDetailQueryVos = BeanMapperUtils.copyProperties(rawBatchDetailQuery, HalfCheckItemTaskDetailVo.class);
        return Resp.ok(rawBatchDetailQueryVos);
    }

    @ApiOperation("供应商原材料sn详情一级列表-chenzhongyu")
    @PostMapping("/sn/detail/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<RawDetailSearchVo>> snDetailSearch(@RequestBody @Valid RawBatchDetailSearchParam param) {
        RawBatchDetailSearchCmd rawBatchDetailSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchDetailSearchCmd.class);
        rawBatchDetailSearchCmd.setValueType(YesOrNo._0.getCode());
        PagedResultVo<RawBatchDetailSearchBo> checkItemTaskDetailBos = rawMaterialAppService.snDetailSearch(rawBatchDetailSearchCmd);
        List<RawDetailSearchVo> rawDetailSearchVos = BeanMapperUtils.copyProperties(checkItemTaskDetailBos.getRecords(), RawDetailSearchVo.class);
        return Resp.ok(PageConverter.pagedResult(rawDetailSearchVos, checkItemTaskDetailBos.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("供应商原材料批次sn详情基础信息-chenzhongyu")
    @PostMapping("/detail/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<RawDetailInfoVo> rawDetailInfo(@RequestBody @Valid RawBatchDetailSearchParam param) {
        RawBatchDetailSearchCmd rawBatchDetailSearchCmd = BeanMapperUtils.copyProperties(param, RawBatchDetailSearchCmd.class);
        RawDetailInfoBo rawDetailInfo = rawMaterialAppService.rawDetailInfo(rawBatchDetailSearchCmd);
        RawDetailInfoVo rawDetailInfoVo = BeanMapperUtils.copyProperties(rawDetailInfo, RawDetailInfoVo.class);
        return Resp.ok(rawDetailInfoVo);
    }

    @ApiOperation("供应商原材料批次详情二级列表-chenzhongyu")
    @PostMapping("/batch/item/detail/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<HalfCheckItemTaskDetailVo>> rawBatchItemDetailQuery(@RequestBody RawBatchItemParam rawBatchItemParam) {
        RawBatchItemCmd rawBatchItemCmd = BeanMapperUtils.copyProperties(rawBatchItemParam, RawBatchItemCmd.class);
        List<HalfCheckItemTaskDetailBo> rawBatchDetailQuery = rawMaterialAppService.rawBatchItemDetailQuery(rawBatchItemCmd);
        List<HalfCheckItemTaskDetailVo> rawBatchDetailQueryVos = BeanMapperUtils.copyProperties(rawBatchDetailQuery, HalfCheckItemTaskDetailVo.class);
        return Resp.ok(rawBatchDetailQueryVos);
    }

    @ApiOperation(" 质控中心 附加信息列表-zhangjiyuan")
    @PostMapping("/detail/attach")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ExtInfoVo>> detailExtInfo(@RequestBody @Valid DetailExtInfoParam param){
        List<ExtInfoBo> infoBoList = rawMaterialAppService.queryItemExtInfo(BeanMapperUtils.copyProperties(param, DetailExtInfoCmd.class));
        List<ExtInfoVo> infoVos = BeanMapperUtils.copyProperties(infoBoList,ExtInfoVo.class);
        return Resp.ok(infoVos);
    }
}
