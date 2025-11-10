package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemErrorCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemMonitorBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.instorage.QualityItemDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckItemErrorBaseCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemErrorCountCmd;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.instorage.ItemCountParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.instorage.ItemDetailParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.instorage.ItemErrorCountParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.instorage.QualityItemListParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckItemErrorCountVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckItemMonitorVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.instorage.QualityItemDetailVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;

/**
 * 中心仓质检统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 19:52
 * @menu 中心仓质检分析
 */
@RestController
@RequestMapping("/quality/instorage/")
public class QualityCheckController {

    @Autowired
    ItemStatisticsAppService itemStatisticsAppService;

    /**
     * 中心仓 质控异常统计
     *
     * @param param
     * @return
     */
    @ApiOperation("中心仓质控异常统计")
    @PostMapping("/item/abnormal/count")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CheckItemErrorCountVo>> itemAbnormalStats(@RequestBody ItemErrorCountParam param){
        List<CheckItemErrorCountBo> dataList = itemStatisticsAppService.countQualityItemError(BeanMapperUtils.copyProperties(param, ItemErrorCountCmd.class));
        List<CheckItemErrorCountVo> voList = BeanMapperUtils.copyProperties(dataList,CheckItemErrorCountVo.class);
        return Resp.ok(voList);
    }


    /**
     * 中心仓 质检项检测
     * @param errorParam
     * @return
     */
    @ApiOperation("中心仓质控检测")
    @PostMapping("/item/abnormal/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CheckItemMonitorVo>> itemMonitorList(@RequestBody ItemCountParam errorParam){
        List<CheckItemMonitorBo> dataList = itemStatisticsAppService.selectQualityItemMonitorList(BeanMapperUtils.copyProperties(errorParam, CheckItemErrorBaseCmd.class));
        List<CheckItemMonitorVo> voList = BeanMapperUtils.copyProperties(dataList,CheckItemMonitorVo.class);
        return Resp.ok(voList);
    }

    /**
     * 入库质控异常明细
     * @param itemDetailParam
     * @return
     */
    @ApiOperation("中心仓异常明细")
    @PostMapping("/item/detail/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<QualityItemDetailVo>> pageItemDetail(@RequestBody ItemDetailParam itemDetailParam){
        ItemDetailCmd itemDetailCmd = BeanMapperUtils.copyProperties(itemDetailParam,ItemDetailCmd.class);
        PagedResultVo<QualityItemDetailBo> pagedResultVo = itemStatisticsAppService.pageQualityItem(itemDetailCmd);
        List<QualityItemDetailVo> detailVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(),QualityItemDetailVo.class);
        PagedResultVo<QualityItemDetailVo> pagedResultVo1 = PageConverter.pagedResult(detailVos,pagedResultVo.getTotal(),pagedResultVo.getPageNum(),pagedResultVo.getPageSize());
        return Resp.ok(pagedResultVo1);
    }

    /**
     * 质检项
     * @param qualityItemListParam
     * @return
     */
    @ApiOperation("中心仓质检项集合")
    @PostMapping("/item/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<String>> itemList(@RequestBody QualityItemListParam qualityItemListParam){
        List<String> nameList = itemStatisticsAppService.qualityItemList(BeanMapperUtils.copyProperties(qualityItemListParam,ItemErrorCountCmd.class));
        return Resp.ok(nameList);
    }
}
