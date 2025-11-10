package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.TraceCodeInfoBo;
import cn.ygyg.quality.sleuth.application.task.dto.TraceBatchInfoBo;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.trace.client.dto.TraceInfoDto;
import cn.ygyg.quality.trace.client.dto.TracePackSumOfBatchExtDto;
import cn.ygyg.quality.trace.client.dto.param.*;
import cn.ygyg.quality.trace.client.dto.vo.*;
import cn.ygyg.quality.trace.client.service.FullLinkQcSupportDubboService;
import cn.ygyg.quality.trace.client.service.ProductionBatchDubboService;
import cn.ygyg.quality.trace.client.service.TraceCodeInfoDubboService;
import com.alibaba.fastjson.JSON;
import javafx.util.Pair;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class QualityTraceHandler {
    /**
     * 日志
     */

    private final static Logger log = LoggerFactory.getLogger(QualityTraceHandler.class);

    @DubboReference
    private TraceCodeInfoDubboService traceCodeInfoDubboService;

    @DubboReference
    private FullLinkQcSupportDubboService fullLinkQcSupportDubboService;

    @DubboReference
    private ProductionBatchDubboService productionBatchDubboService;


    /**
     * 查询生产计划
     *
     * @param batchId
     * @param optCode
     * @return
     */
    public List<String> productionPlanInfo(Long batchId, String optCode) {
        ProductionPlanParam param = new ProductionPlanParam();
        param.setOptCode(optCode);
        param.setBatchId(batchId);
        log.info("请求追溯服务-[productionPlanInfo]-获取追溯信息，请求入参：追溯码 - {}", JsonUtil.toJson(param));
        RdfaResult<ArrayList<String>> result = fullLinkQcSupportDubboService.productionPlanInfo(param);
        log.info("请求追溯服务-[productionPlanInfo]-获取追溯信息-返回参数：{}", JsonUtil.toJson(result));
        ArrayList<String> resData;
        if (result.isSuccess() && (resData = result.getData()) != null) {
            return resData;
        }
        return null;
    }


    /**
     * 企业批次查询商品Codes
     *
     * @param eid
     * @param batchNo
     * @return
     */
    public List<String> getGoodsByBatchNo(Long eid, String batchNo) {

        log.info("请求追溯服务-[getGoodsByBatchNo]-获取追溯信息，请求入参：eid-{},batchNo-{}", eid, batchNo);
        RdfaResult<ArrayList<QueryGoodsByProdBatchDto>> result = fullLinkQcSupportDubboService.queryGoodsByProdBatch(batchNo, eid);
        log.info("请求追溯服务-[getGoodsByBatchNo]-获取追溯信息-返回参数：{}", JsonUtil.toJson(result));
        ArrayList<QueryGoodsByProdBatchDto> resData;
        if (result.isSuccess() && (resData = result.getData()) != null) {
            return resData.stream().map(it -> it.getGoodsCode()).collect(Collectors.toList());
        }
        return null;
    }


    /**
     * 获取生产批号相关信息
     *
     * @param
     * @return
     */
    public List<TraceBatchInfoBo> productionBatchByRawMaterialNo(Long eid, String rawMaterialNo) {
        log.info("请求追溯服务-productionBatchByRawMaterialNo-dubbo接口,入参eid={},rawMaterialNo={}", eid, rawMaterialNo);

        RawMaterialParam rawMaterialParam = new RawMaterialParam();
        rawMaterialParam.setEid(eid);
        rawMaterialParam.setRawMaterialNo(rawMaterialNo);
        try {
            RdfaResult<ArrayList<ProductionBatchRelVo>> rdfaResult = fullLinkQcSupportDubboService.productionBatchByRawMaterialNo(rawMaterialParam);
            log.info("请求追溯服务-productionBatchByRawMaterialNo-dubbo接口,出参：{}", JSON.toJSONString(rdfaResult));
            if (rdfaResult.isSuccess()) {
                return BeanMapperUtils.copyProperties(rdfaResult.getData(), TraceBatchInfoBo.class);
            }
        } catch (Exception e) {
            log.info("请求追溯服务-productionBatchByRawMaterialNo-dubbo接口异常", e);
            return null;
        }
        return null;
    }

    /**
     * 获取追溯码信息对象
     *
     * @param traceCode 追溯码
     * @return {@link TraceCodeInfoBo}
     */
    public TraceCodeInfoBo getTraceCodeInfo(String traceCode) {
        if (StringUtils.isBlank(traceCode)) return null;
        log.info("请求追溯服务-[queryTraceInfo]-获取追溯信息，请求入参：追溯码 - {}", traceCode);
        try {
            RdfaResult<TraceInfoDto> result = traceCodeInfoDubboService.queryTraceInfo(traceCode);
            log.info("请求追溯服务-[queryTraceInfo]-获取追溯信息-返回参数：{}", JsonUtil.toJson(result));
            TraceInfoDto resData;
            if (result.isSuccess() && (resData = result.getData()) != null) {
                return BeanMapperUtils.copyProperties(resData, TraceCodeInfoBo.class);
            }
        } catch (Exception e) {
            log.error("请求追溯服务-[queryTraceInfo]-获取追溯信息-异常", e);
        }
        return null;
    }

    /**
     * 获取供应商排产计划管理列表分页查询信息
     *
     * @param param
     * @return
     */
    public PagedResultVo<SchedulePlanQueryVo> schedulePlanQueryWithPage(SchedulePlanQueryParam param) {
        log.info("请求追溯服务-[schedulePlanQueryWithPage]-获取生产批次信息，请求入参：param - {}", JsonUtil.toJson(param));
        try {
            RdfaResult<PagedResultVo<SchedulePlanQueryVo>> pageRes = fullLinkQcSupportDubboService.schedulePlanQueryWithPage(param);
            log.info("请求追溯服务-[schedulePlanQueryWithPage]-获取生产批次信息-返回参数：{}", JsonUtil.toJson(pageRes));
            if (pageRes.isSuccess())
                return pageRes.getData();
        } catch (Exception e) {
            log.error("请求追溯服务-[schedulePlanQueryWithPage]-获取生产批次信息-异常");
        }
        return PageConverter.pagedResult(param.getPageNum(), param.getPageSize(), YesOrNo._0.getCode());
    }

    /**
     * 更改生产批次和质控实例关联标识
     *
     * @param batchId
     * @param eid
     * @param userId
     * @return
     */
    public Integer updateBatchProjectRel(Long batchId, Long eid, Long userId) {
        log.info("请求追溯服务-[updateBatchProjectRel]-更新批次与实例关联标识，请求入参：batchId={}, eid={}, userId={}", batchId, eid, userId);
        try {
            RdfaResult rdfaRes = fullLinkQcSupportDubboService.updateBatchProjectRel(batchId, eid, userId);
            log.info("请求追溯服务-[updateBatchProjectRel]-更新批次与实例关联标识-返回参数：{}", JsonUtil.toJson(rdfaRes));
            if (rdfaRes.isSuccess()) return (Integer) rdfaRes.getData();
        } catch (Exception e) {
            log.error("请求追溯服务-[schedulePlanQueryWithPage]-获取生产批次信息-异常", e);
        }
        return YesOrNo._0.getCode();
    }

    /**
     * 根据生产批次id集合查询关联原材料信息
     *
     * @param
     * @return
     */
    public List<RawMaterialDubboVo> queryRawMaterialByBatchIds(List<Long> batchIds) {
        log.info("请求追溯服务-queryRawMaterialByBatchIds-dubbo接口,入参batchIds={}", JsonUtil.toJson(batchIds));
        List<RawMaterialDubboVo> dubboVos = Lists.newArrayList();
        try {
            RdfaResult<ArrayList<RawMaterialDubboVo>> rdfaResult = fullLinkQcSupportDubboService.queryRawMaterialByBatchIds(batchIds);
            log.info("请求追溯服务-queryRawMaterialByBatchIds-dubbo接口,出参：{}", JSON.toJSONString(rdfaResult));
            if (rdfaResult.isSuccess())
                dubboVos = BeanMapperUtils.copyProperties(rdfaResult.getData(), RawMaterialDubboVo.class);
        } catch (Exception e) {
            log.info("请求追溯服务-queryRawMaterialByBatchIds-dubbo接口异常", e);
        }
        return dubboVos;
    }
    /**
     * 根据生产批次相关信息批量查询对应的排产计划
     *
     * @param
     * @return
     */
    public List<ProductionPlanCountVo> queryProductPlans(List<ProductionPlanCountParam> params) {
            log.info("请求追溯服务-productionPlanCount-dubbo接口,入参params={}", JsonUtil.toJson(params));
            List<ProductionPlanCountVo> dubboVos = Lists.newArrayList();
            try {
                RdfaResult<ArrayList<ProductionPlanCountVo>> rdfaResult = fullLinkQcSupportDubboService.productionPlanCount(params);
                log.info("请求追溯服务-productionPlanCount-dubbo接口,出参：{}", JSON.toJSONString(rdfaResult));
                if (rdfaResult.isSuccess())
                    return rdfaResult.getData();
            } catch (Exception e) {
                log.info("请求追溯服务-productionPlanCount-dubbo接口异常", e);
            }
            return dubboVos;
        }
    /**
     * 根据生产批次相关信息批量查询对应的排产计划
     *
     * @param
     * @return
     */
    public List<ProductionPlanCountVo> queryProductPlans(List<ProductionPlanCountParam> params, List<Long> batchIds) {
        log.info("请求追溯服务-productionPlanCount-dubbo接口,入参params={}", JsonUtil.toJson(params));
        List<ProductionPlanCountVo> dubboVos = Lists.newArrayList();
        try {
            RdfaResult<ArrayList<ProductionPlanCountVo>> rdfaResult = fullLinkQcSupportDubboService.productionPlanCount(params, batchIds);
            log.info("请求追溯服务-productionPlanCount-dubbo接口,出参：{}", JSON.toJSONString(rdfaResult));
            if (rdfaResult.isSuccess())
                return rdfaResult.getData();
        } catch (Exception e) {
            log.info("请求追溯服务-productionPlanCount-dubbo接口异常", e);
        }
        return dubboVos;
    }

    /**
     * 根据企业ID+类目唯一编码查询批次信息
     *
     * @param eid
     * @param categoryUniqueCode
     * @return
     */
    public List<GoodsBatchNoVo> queryBatchNoList(Long eid, String categoryUniqueCode) {
        try {
            BatchNoQueryParam param = new BatchNoQueryParam();
            param.setEid(eid);
            param.setCategoryUniqueCode(categoryUniqueCode);
            log.info("请求追溯服务-queryBatchNoList-dubbo接口入参:{}", JsonUtil.toJson(param));
            RdfaResult<ArrayList<GoodsBatchNoVo>> rdfaResult = fullLinkQcSupportDubboService.queryBatchNoList(param);
            log.info("请求追溯服务-queryBatchNoList-dubbo接口出参：{}", JSON.toJSONString(rdfaResult));
            if (rdfaResult.isSuccess()) {
                return rdfaResult.getData();
            }
        } catch (Exception e) {
            log.error("请求追溯服务-queryBatchNoList-dubbo接口异常", e);
        }
        return new ArrayList<>();
    }

    /**
     * 激活码求和
     *
     * @param eid                     开斋节
     * @param categoryCodeList        类目编码集合
     * @param goodsCodeAndBatchNoList 商品编码和批次集合 k->商品  v->批次
     * @return long
     */
    public long activationCodeSummation(long eid, List<String> categoryCodeList, List<Pair<String, String>> goodsCodeAndBatchNoList) {
        log.info("请求追溯服务-[activationCodeSummation]-获取激活码统计，请求入参：eid-{},category-{},goodsAndBatch-{}", eid,
                JsonUtil.toJson(categoryCodeList), JsonUtil.toJson(goodsCodeAndBatchNoList));
        RdfaResult<Long> result = fullLinkQcSupportDubboService.activationCodeSummation(eid, categoryCodeList, goodsCodeAndBatchNoList);
        log.info("请求追溯服务-[activationCodeSummation]-获取追溯信息-返回参数：{}", JsonUtil.toJson(result));
        Long resData;
        if (result.isSuccess() && (resData = result.getData()) != null) {
            return resData;
        }
        return 0L;
    }

    /**
     * 激活码求和 - 不区分批次
     *
     * @param eid              开斋节
     * @param categoryCodeList 类目编码集合
     * @return long
     */
    public long activationCodeSummation(long eid, List<String> categoryCodeList) {
        return this.activationCodeSummation(eid, categoryCodeList, null);
    }

    /**
     * 通过批激活码求和 - 区分批次
     *
     * @param eid                     企业ID
     * @param goodsCodeAndBatchNoList 商品编码和批次集合 k->商品  v->批次
     * @return long
     */
    public long activationCodeSummationByBatch(long eid, List<Pair<String, String>> goodsCodeAndBatchNoList) {
        return this.activationCodeSummation(eid, null, goodsCodeAndBatchNoList);
    }

    /**
     * 按照商品+批次分组统计激活码数量
     *
     * @param eid                     开斋节
     * @param categoryCodeList        类目编码集合
     * @param goodsCodeAndBatchNoList 商品编码和批次集合 k->商品  v->批次
     * @return long
     */
    public List<TracePackSumOfBatchExtDto> activationCodeSummationOfBatch(long eid, List<String> categoryCodeList, List<Pair<String, String>> goodsCodeAndBatchNoList) {
        log.info("请求追溯服务-[activationCodeSummationOfBatch]-获取激活码统计，请求入参：eid-{},category-{},goodsAndBatch-{}", eid,
                JsonUtil.toJson(categoryCodeList), JsonUtil.toJson(goodsCodeAndBatchNoList));
        RdfaResult<ArrayList<TracePackSumOfBatchExtDto>> result = fullLinkQcSupportDubboService.activationCodeSummationOfBatch(eid, categoryCodeList, goodsCodeAndBatchNoList);
        log.info("请求追溯服务-[activationCodeSummationOfBatch]-获取追溯信息-返回参数：{}", JsonUtil.toJson(result));
        List<TracePackSumOfBatchExtDto> resData;
        if (result.isSuccess() && (resData = result.getData()) != null) {
            return resData;
        }
        return Lists.newArrayList();
    }


    /**
     * 获取批次信息
     *
     * @param batchNo          生产批号
     * @param categoryCodeList 类别代码列表
     * @param eid              开斋节
     * @return {@link List}<{@link Objects}>
     */
    public List<QueryGoodsByProdBatchDto> findBatchByNo(String batchNo, List<String> categoryCodeList, Long eid) {
        log.info("请求追溯服务-[findBatchByNo]-获取批次信息，请求入参：batchNo-{},category-{},eid-{}", batchNo, JSON.toJSONString(categoryCodeList), eid);
        RdfaResult<ArrayList<QueryGoodsByProdBatchDto>> result = fullLinkQcSupportDubboService.findBatchByNo(batchNo, categoryCodeList, eid);
        log.info("请求追溯服务-[activationCodeSummation]-获取追溯信息-返回参数：{}", JsonUtil.toJson(result));
        List<QueryGoodsByProdBatchDto> resData;
        if (result.isSuccess() && (resData = result.getData()) != null) {
            return resData;
        }
        return Lists.newArrayList();
    }
}


