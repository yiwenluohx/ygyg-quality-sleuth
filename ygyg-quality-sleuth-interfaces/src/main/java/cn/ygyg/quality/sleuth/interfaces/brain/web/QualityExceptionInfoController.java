package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.statistics.api.QualityAnomalyAppService;
import cn.ygyg.quality.sleuth.common.enums.IdentityTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyCountByTimeBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyDetailsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemGoodsNameBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ExceptionSurveyBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemIndexDistributionCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProcessedListCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProcessedSyncListCmd;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.*;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.timer.client.annotation.RdfaJob;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * 质量异常协同信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 10:35
 * @menu 质量异常协同信息
 */
@RestController
@RequestMapping("/abnormal/info")
public class QualityExceptionInfoController {

    @Autowired
    private QualityAnomalyAppService qualityAnomalyAppService;

    @PostMapping("/opinion/submit")
    @ApiOperation(value = "提交-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Long> abnormalHandlingSubmit(@Valid @RequestBody AbnormalHandlingParam param) {
        //权限校验，防止接口攻击 供应商不可以对除本公司之外的公司进行操作
        if (param.getIdentityType() == IdentityTypeEnum.SUPPLIERS.getCode()) {
            if (!LocalContext.getEid().equals(param.getEnterpriseId())) {
                Assert.throwException("不可对其他公司数据进行操作！");
            }
        }
        //文件个数限制
        if (CollectionUtils.isNotEmpty(param.getFileInfo())) {
            if (param.getFileInfo().size() > 5) {
                Assert.throwException("最多上传五个文件！");
            }
        }
        AbnormalHandlingCmd cmd = BeanMapperUtils.copyProperties(param, AbnormalHandlingCmd.class);
        Long handleInfoId = qualityAnomalyAppService.submitAnomalyHandleInfo(cmd);
        return Resp.ok(handleInfoId);
    }

    @PostMapping("/opinion/update")
    @ApiOperation(value = "修改-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult abnormalHandlingUpdate(@Valid @RequestBody AbnormalHandlingUpdateParam param) {
        //权限校验，防止接口攻击 供应商不可以对除本公司之外的公司进行操作
        if (param.getIdentityType() == IdentityTypeEnum.SUPPLIERS.getCode()) {
            if (!LocalContext.getEid().equals(param.getEnterpriseId())) {
                Assert.throwException("不可对其他公司数据进行操作！");
            }
        }
        //文件个数限制
        if (CollectionUtils.isNotEmpty(param.getFileInfo())) {
            if (param.getFileInfo().size() > 5) {
                Assert.throwException("最多上传五个文件！");
            }
        }
        AbnormalHandlingUpdateCmd cmd = BeanMapperUtils.copyProperties(param, AbnormalHandlingUpdateCmd.class);
        qualityAnomalyAppService.updateDisposeInfo(cmd);
        return Resp.ok();
    }


    @PostMapping("/opinion/list")
    @ApiOperation(value = "异常处理列表-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<AbnormalHandlingVo> handleAbnormalInfoList(@Valid @RequestBody ProcessedListParam param) {
        ProcessedListCmd processedListCmd = BeanMapperUtils.copyProperties(param, ProcessedListCmd.class);
        List<AbnormalHandlingVo> abnormalHandlingVos = BeanMapperUtils.copyProperties(qualityAnomalyAppService.queryProcessedList(processedListCmd), AbnormalHandlingVo.class);
        return Resp.ok(abnormalHandlingVos);
    }

    @PostMapping("/opinion/sync")
    @ApiOperation(value = "协同意见列表-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<AbnormalHandlingVo>> syncOpinionList(@Valid @RequestBody ProcessedSyncListParam param) {
        PagedResultVo<AbnormalHandlingBo> pagedResultVo = qualityAnomalyAppService.querySyncOpinionList(BeanMapperUtils.copyProperties(param, ProcessedSyncListCmd.class));
        return Resp.ok(pagedResultVo);
    }

    /**
     * 商品流向查询-标识&批次#流通信息查询
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "标识&批次#流通信息查询")
    @PostMapping("/circulation/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<GoodsCirculationVo> circulationInfo(@Valid @RequestBody GoodsFlowParam param) {
        if (StringUtils.isBlank(param.getBatchNo()) && StringUtils.isBlank(param.getTraceCode()))
            throw new ServiceException("码标识或批次不能为空");
        GoodsCirculationBo circulationInfo = qualityAnomalyAppService.getCirculationInfo(BeanMapperUtils.copyProperties(param, GoodsFlowCmd.class));
        return Resp.ok(BeanMapperUtils.copyProperties(circulationInfo, GoodsCirculationVo.class));
    }

    /**
     * 商品流向查询-标识&批次#入库质检信息查询
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "标识&批次#入库质检查询")
    @PostMapping("/warehousing/check/info")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<GoodsCheckInfoVo>> warehousingCheckInfo(@Valid @RequestBody GoodsFlowParam param) {
        if (StringUtils.isBlank(param.getBatchNo()) && StringUtils.isBlank(param.getTraceCode()))
            throw new ServiceException("码标识或批次不能为空");
        List<GoodsCheckInfoBo> warehousingCheckInfo = qualityAnomalyAppService.getWarehousingCheckInfo(BeanMapperUtils.copyProperties(param, GoodsFlowCmd.class));
        return Resp.ok(BeanMapperUtils.copyProperties(warehousingCheckInfo, GoodsCheckInfoVo.class));
    }

    @PostMapping("/count")
    @ApiOperation(value = "异常概述-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ExceptionSurveyVo>> queryAbnormalGoodsCount(@RequestBody @Valid ProcessedListParam param) {
        List<ExceptionSurveyBo> exceptionSurveyBos = qualityAnomalyAppService.queryAnomalyGoodsCount(BeanMapperUtils.copyProperties(param, ProcessedListCmd.class));
        List<ExceptionSurveyVo> exceptionSurveyVos = BeanMapperUtils.copyProperties(exceptionSurveyBos, ExceptionSurveyVo.class);
        return Resp.ok(exceptionSurveyVos);
    }

    @PostMapping("/data/check/item")
    @ApiOperation(value = "存在数值类型的检测项-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<String>> queryAbnormalGoodsIndex(@RequestBody @Valid ProcessedListParam param) {
        List<String> resultBo = qualityAnomalyAppService.selectIndexItemName(BeanMapperUtils.copyProperties(param, ProcessedListCmd.class));
        return Resp.ok(resultBo);
    }

    @PostMapping("/data/check/goods")
    @ApiOperation(value = "存在数值类型的商品信息-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<CheckItemGoodsNameVo>> queryAbnormalGoods(@RequestBody @Valid ProcessedListParam param) {
        List<CheckItemGoodsNameBo> resultBo = qualityAnomalyAppService.queryItemGoods(BeanMapperUtils.copyProperties(param, ProcessedListCmd.class));
        List<CheckItemGoodsNameVo> vos = BeanMapperUtils.copyProperties(resultBo,CheckItemGoodsNameVo.class);
        return Resp.ok(vos);
    }

    @PostMapping("/time")
    @ApiOperation(value = "时间分布-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<AnomalyCountByTimeVo>> queryAbnormalNumByTime(@RequestBody @Valid ProcessedListParam param) {
        List<AnomalyCountByTimeBo> anomalyCountByTimeBos = qualityAnomalyAppService.queryAnomalyCountTime(BeanMapperUtils.copyProperties(param, ProcessedListCmd.class));
        return Resp.ok(BeanMapperUtils.copyProperties(anomalyCountByTimeBos, AnomalyCountByTimeVo.class));
    }

    @PostMapping("/data")
    @ApiOperation(value = "数据明细一级列表-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<BatchNoGoodsCodeVo>> queryDataDetail(@RequestBody @Valid DataDetailParam param) {
        List<BatchNoGoodsCodeBo> batchList = qualityAnomalyAppService.queryAnomalyDetail(BeanMapperUtils.copyProperties(param, DataDetailCmd.class));
        return Resp.ok(BeanMapperUtils.copyProperties(batchList, BatchNoGoodsCodeVo.class));
    }


    @PostMapping("/tow/data")
    @ApiOperation(value = "数据明细展开列表-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<AnomalyDetailsVo>> queryDataDetailList(@RequestBody @Valid AnomalyDataBatchParam param) {
        AnomalyDataBatchCmd anomalyDataBatchCmd = BeanMapperUtils.copyProperties(param, AnomalyDataBatchCmd.class);
        PagedResultVo<AnomalyDetailsBo> resultBo = qualityAnomalyAppService.queryAnomalyDetails(anomalyDataBatchCmd);
        List<AnomalyDetailsVo> anomalyDetailsVos = BeanMapperUtils.copyProperties(resultBo.getRecords(), AnomalyDetailsVo.class);
        return Resp.ok(PageConverter.pagedResult(anomalyDetailsVos, resultBo.getTotal(), resultBo.getPageNum(), resultBo.getPageSize()));
    }

    @PostMapping("/data/standard")
    @ApiOperation(value = "数据详情二级列表查看标准值信息-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<QueryStandardVo> queryStandardValueInfo(@RequestBody @Valid QueryStandardInfoParam param) {
        QueryStandardInfoCmd cmd = BeanMapperUtils.copyProperties(param, QueryStandardInfoCmd.class);
        QueryStandardVo queryStandardVo = BeanMapperUtils.copyProperties(qualityAnomalyAppService.queryStandardSettingInfo(cmd), QueryStandardVo.class);
        return Resp.ok(queryStandardVo);
    }

    @PostMapping("/distribution")
    @ApiOperation(value = "指标分布-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ItemIndexDistributionVo> queryIndexDistribution(@RequestBody @Valid ItemIndexDistributionParam param) {
        ItemIndexDistributionCmd cmd = BeanMapperUtils.copyProperties(param, ItemIndexDistributionCmd.class);
        ItemIndexDistributionVo itemIndexDistributionVo = BeanMapperUtils.copyProperties(qualityAnomalyAppService.queryIndexDistribution(cmd), ItemIndexDistributionVo.class);
        return Resp.ok(itemIndexDistributionVo);
    }


    /**
     * 查询pe应用列表
     *
     * @param param 参数
     * @return {@link RdfaResult}<{@link PeApplyInfoVo}>
     */
    @PostMapping("/pe/apply/info")
    @ApiOperation(value = "获取PE燃气管应用信息")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<PeApplyInfoVo>> queryPeApplyList(@RequestBody @Valid PeApplyInfoParam param) {
        boolean checkNotAllNull = CollectionUtils.isEmpty(param.getGoodsAndBatchList()) && CollectionUtils.isEmpty(param.getTraceCodeList());
        Assert.isNotTrue(checkNotAllNull, "缺少参数", Level.INFO);
        PagedResultVo<PeApplyInfoBo> page = this.qualityAnomalyAppService.queryPeApplyList(BeanMapperUtils.copyProperties(param, PeApplyInfoCmd.class));
        // 转换
        List<PeApplyInfoVo> dataList = BeanMapperUtils.copyProperties(page.getRecords(), PeApplyInfoVo.class);
        return Resp.ok(PageConverter.pagedResult(dataList, page.getTotal(), page.getPageNum(), page.getPageSize()));
    }


    @PostMapping("query/log")
    @ApiOperation(value = "修改记录查看-zjy")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<AbnormalHandlingVo>> queryUpdateLogs(@RequestBody @Valid SingleParam<Long> disposeInfoId) {
        List<AbnormalHandlingBo> bos = qualityAnomalyAppService.queryUpdateInfoLog(disposeInfoId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(bos, AbnormalHandlingVo.class));
    }

}
