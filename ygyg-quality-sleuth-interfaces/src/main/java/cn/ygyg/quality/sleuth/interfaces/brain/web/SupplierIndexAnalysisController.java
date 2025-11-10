package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemErrorDetailBo;
import cn.ygyg.quality.sleuth.application.service.api.SupplierItemStaticAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemDetailStatisticsAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.common.enums.QualityProblemEnum;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.vo.DictVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 供应商指标异常分析
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 10:07
 * @menu 指标异常分析
 */

@RestController
@RequestMapping("/supplier/index")
public class SupplierIndexAnalysisController {

    @Autowired
    SupplierItemStaticAppService itemStaticAppService;

    @Autowired
    ItemStatisticsAppService itemStatisticsAppService;


    @Autowired
    ItemDetailStatisticsAppService itemDetailStatisticsAppService;

    /**
     * 质控异常统计
     *
     * @param param
     * @return
     */
    @ApiOperation("指标异常分析之质控异常统计")
    @PostMapping("/item/abnormal/count")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CheckItemErrorCountVo>> itemAbnormalStats(@RequestBody IndexItemCountParam param){
        List<CheckItemErrorCountBo> dataList = itemStaticAppService.selectByParam(BeanMapperUtils.copyProperties(param, IndexItemCountCmd.class));
        List<CheckItemErrorCountVo> voList = BeanMapperUtils.copyProperties(dataList,CheckItemErrorCountVo.class);
        return Resp.ok(voList);
    }


    /**
     * 质控项监测
     *
     * @param errorParam
     * @return
     */
    @ApiOperation("指标异常分析之质控项检测")
    @PostMapping("/item/abnormal/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CheckItemMonitorVo>> itemMonitorList(@RequestBody DayItemStatisticsParam errorParam){
        List<CheckItemMonitorBo> dataList = itemStaticAppService.selectItemMonitorList(BeanMapperUtils.copyProperties(errorParam, DayItemStatisticsCmd.class));
        List<CheckItemMonitorVo> voList = BeanMapperUtils.copyProperties(dataList,CheckItemMonitorVo.class);
        return Resp.ok(voList);
    }

    /**
     * 异常统计
     * @param errorCountParam
     * @return
     */
    @ApiOperation("指标异常分析之异常原因分析")
    @PostMapping("/error/reason/count")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ErrorReasonCountVo>> selectErrorData(@RequestBody ErrorCountParam errorCountParam){
        List<ErrorReasonCountBo> countBos = itemStaticAppService.selectErrorReason(BeanMapperUtils.copyProperties(errorCountParam,CheckItemErrorBaseCmd.class));
        List<ErrorReasonCountVo> countVos = BeanMapperUtils.copyProperties(countBos,ErrorReasonCountVo.class);
        return Resp.ok(countVos);
    }

    /**
     * 异常明细
     * @param pageParam
     * @return
     */
    @ApiOperation("指标异常分析之异常明细")
    @PostMapping("/item/detail/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<ItemErrorDetailVo>> pageSelectErrorData(@RequestBody ItemErrorPageParam pageParam){
        PagedResultVo<ItemErrorDetailBo> pagedResultVo = itemStaticAppService.selectByErrorDetailList(BeanMapperUtils.copyProperties(pageParam, ItemErrorPageCmd.class));
        List<ItemErrorDetailVo> detailVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(),ItemErrorDetailVo.class);
        PagedResultVo<ItemErrorDetailVo> page =  PageConverter.pagedResult(detailVos,pagedResultVo.getTotal(),pagedResultVo.getPageNum(),pagedResultVo.getPageSize());
        return Resp.ok(page);
    }


    /**
     * 质控明细质控项
     * @param param
     * @return
     */
    @ApiOperation("异常明细质控项")
    @PostMapping("/error/item/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ErrorItemInfoVo>> selectErrorItemList(@RequestBody CheckItemErrorParam param){
        List<ErrorItemInfoBo> list = itemStatisticsAppService.selectErrorItemInfo(BeanMapperUtils.copyProperties(param,CheckItemErrorBaseCmd.class));
        return Resp.ok(list);
    }

    /**
     * 异常原因
     * @return
     */
    @ApiOperation("异常原因")
    @PostMapping("/fail/reason/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<DictVo>> errorList(){
        List<DictVo> dictVos = Arrays.stream(QualityProblemEnum.values()).map(item->{
            DictVo dictVo = new DictVo();
            dictVo.setDictCode(String.valueOf(item.getCode()));
            dictVo.setDictName(item.getDesc());
            return dictVo;
        }).collect(Collectors.toList());
        return Resp.ok(dictVos);
    }

    /**
     * 检测项商品信息
     * @param goodsParam
     * @return
     */
    @ApiOperation("检测项商品信息")
    @PostMapping("/goods/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<GoodsInfoVo>> goodsInfo(@RequestBody ItemAnalysisGoodsParam goodsParam){
        List<GoodsInfoBo> goodsInfoBos = itemDetailStatisticsAppService.goodsInfo(BeanMapperUtils.copyProperties(goodsParam,ItemAnalysisGoodsCmd.class));
        return Resp.ok(BeanMapperUtils.copyProperties(goodsInfoBos,GoodsInfoVo.class));
    }

}
