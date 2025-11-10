package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.data.platform.dcm.client.dto.param.BindingParam;
import cn.ygyg.data.platform.dcm.client.dto.param.CirculationParam;
import cn.ygyg.data.platform.dcm.client.dto.param.EngineeringDataParam;
import cn.ygyg.data.platform.dcm.client.dto.vo.EngineeringVo;
import cn.ygyg.data.platform.dcm.client.dto.vo.ProductionVo;
import cn.ygyg.data.platform.dcm.client.dto.vo.TraceCodeCirculationVo;
import cn.ygyg.data.platform.dcm.client.service.QualityControlDubboService;
import cn.ygyg.data.yard.trace.client.dto.param.*;
import cn.ygyg.data.yard.trace.client.dto.vo.*;
import cn.ygyg.data.yard.trace.client.service.*;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.config.BigDataCategoryMapping;
import cn.ygyg.quality.sleuth.application.config.BigDataCheckItemTestMapping;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.model.IotQualityDeviceStatistical;
import cn.ygyg.quality.sleuth.application.model.IotQualityStatistical;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.BatchQueryCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.InStorageBatchCmd;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.BatchDeviateCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.BatchDeviatePullDownCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.GoodsDeviateCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.UpdateAnalysisRecordInfoCmd;
import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import com.alibaba.fastjson.JSON;
import com.github.pagehelper.PageInfo;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import javafx.util.Pair;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import springfox.documentation.spring.web.json.Json;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 大数据服务相关Dubbo接口封装类
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/5 11:34
 * @menu 大数据服务相关Dubbo接口封装类
 */

@Component
public class BigDataSleuthHandler {


    private final static Logger log = LoggerFactory.getLogger(BigDataSleuthHandler.class);

    @Autowired
    private BigDataCategoryMapping categoryMapping;

    @Autowired
    private BigDataCheckItemTestMapping checkItemTestMapping;

    @DubboReference
    private YardTraceQueryDubboService yardTraceQueryDubboService;
    @DubboReference
    private IotQualityQueryDubboService iotQualityQueryDubboService;

    @DubboReference
    private IotQualityCheckDataDubboService iotQualityCheckDataDubboService;

    @DubboReference
    private QualityControlDubboService qualityControlDubboService;

    @DubboReference
    private IotQualityStatisticalResultDubboService iotQualityStatisticalResultDubboService;

    @DubboReference
    private IotQualityDeviceDataDubboService iotQualityDeviceDataDubboService;

    @DubboReference
    private IotSleuthDeviateStatisticsDubboService iotSleuthDeviateStatisticsDubboService;

    @DubboReference
    private SleuthGoodsItemDeviateDubboService sleuthGoodsItemDeviateDubboService;


    /**
     * 获取实测项集合
     *
     * @param categoryUniqueCode
     * @return
     */
    public List<StandardItemBo> queryCheckItem(String categoryUniqueCode) {
        CheckItemParam param = new CheckItemParam();
        param.setCategoryCode(categoryUniqueCode);

        log.info("[yard-trace] - 根据类目编码查询实测项，入参:{}", JSON.toJSONString(param));
        List<ScenarioCheckItemVo> scenarioCheckItemVos = iotQualityQueryDubboService.queryCheckItem(param);
        log.info("[yard-trace] - 根据类目编码查询实测项，出参:{}", JSON.toJSONString(scenarioCheckItemVos));
        List<StandardItemBo> standardItemBos = new ArrayList<>();
        if (CollectionUtils.isEmpty(scenarioCheckItemVos)) {
            return standardItemBos;
        }
        scenarioCheckItemVos.stream().forEach(x -> {
            StandardItemBo standardItemBo = new StandardItemBo();
            standardItemBo.setItemUniqueCode(x.getCheckCode());
            standardItemBo.setStandardItemName(x.getName());
            standardItemBos.add(standardItemBo);
        });
        return standardItemBos;
    }

    public Map<String, Object> queryDeviceResult(String uuid) {
        IotQualityDeviceParam param = new IotQualityDeviceParam();
        param.setUuid(uuid);
        log.info("[yard-trace] - queryDeviceResult，入参:{}", JsonUtil.toJson(param));
        IotQualityDeviceVO iotQualityDeviceVOS = iotQualityQueryDubboService.queryDeviceResult(param);
        log.info("[yard-trace] - queryDeviceResult，出参:{}", JsonUtil.toJson((iotQualityDeviceVOS)));
        if (iotQualityDeviceVOS == null) {
            return Maps.newHashMap();
        }
        IotQualityDeviceVO iotQualityDeviceVO = iotQualityDeviceVOS;
        return JsonUtil.toBean(JsonUtil.toJson(iotQualityDeviceVO), Map.class);
    }


    public List<IotCheckResult> queryCheckResult(String categoryUniqueCode,
                                                 List<String> checkCodes,
                                                 Long enterpriseId,
                                                 String checkKeyType,
                                                 String checkKeyValue, String uuId) {
        IotQualityParam iotQualityParam = new IotQualityParam();
        iotQualityParam.setCategoryCode(categoryUniqueCode);
        iotQualityParam.setCheckCodeList(checkCodes);
        if (enterpriseId != null) {
            iotQualityParam.setEnterpriseId(enterpriseId + "");
        }
        iotQualityParam.setCheckKeyType(checkKeyType);
        iotQualityParam.setCheckKeyValue(checkKeyValue);
        iotQualityParam.setUuid(uuId);
        log.info("queryCheckResult-入参:{}", JsonUtil.toJson(iotQualityParam));
        List<IotQualityVO> iotQualityVOS = iotQualityQueryDubboService.queryCheckResult(iotQualityParam);
        log.info("queryCheckResult-出参:{}", JsonUtil.toJson(iotQualityVOS));
        return BeanMapperUtils.copyProperties(iotQualityVOS, IotCheckResult.class);

    }

    /**
     * 获取批次号
     *
     * @param categoryUniqueCode
     * @param enterpriseId
     * @param ennCode
     * @return
     */
    public String queryScheduleBatch(String categoryUniqueCode,
                                     Long enterpriseId,
                                     String ennCode) {
        IotQualityScheduleBatchParam iotQualityScheduleBatchParam = new IotQualityScheduleBatchParam();
        iotQualityScheduleBatchParam.setCategoryCode(categoryUniqueCode);
        iotQualityScheduleBatchParam.setEnnCode(ennCode);
        if (enterpriseId != null) {
            iotQualityScheduleBatchParam.setEnterpriseId(enterpriseId + "");
        }
        log.info("queryScheduleBatch-入参:{}", JsonUtil.toJson(iotQualityScheduleBatchParam));
        List<IotQualityScheduleBatchVo> iotQualityScheduleBatchVos = iotQualityQueryDubboService.queryScheduleBatch(iotQualityScheduleBatchParam);
        log.info("queryScheduleBatch-出参:{}", JsonUtil.toJson(iotQualityScheduleBatchVos));
        if (CollectionUtils.isNotEmpty(iotQualityScheduleBatchVos)) {
            return iotQualityScheduleBatchVos.get(0).getScheduleBatchNumber();
        }
        return null;
    }


    /**
     * 根据检测code反查场景
     *
     * @param categoryUniqueCode
     * @param checkCode
     * @return
     */
    public List<IotCheckItemSceneBo> queryScenario(String categoryUniqueCode, String checkCode) {
        IotQualityCheckCodeParam codeParam = new IotQualityCheckCodeParam();
        codeParam.setCategoryCode(categoryUniqueCode + "");
        codeParam.setCheckCode(checkCode);
        RdfaResult<ArrayList<IotQualityControlCheckVo>> rdfaResult = iotQualityCheckDataDubboService.queryQualityControlCodeByCheckCode(codeParam);
        if (Objects.nonNull(rdfaResult) && rdfaResult.isSuccess() && CollectionUtils.isNotEmpty(rdfaResult.getData())) {
            return rdfaResult.getData().stream().map(x -> {
                IotCheckItemSceneBo sceneBo = BeanMapperUtils.copyProperties(x, IotCheckItemSceneBo.class);
                sceneBo.setCategoryUniqueCode(x.getCategoryCode());
                return sceneBo;
            }).collect(Collectors.toList());
        }
        return Lists.newArrayList();
    }


    /**
     * 类目下物联质控场景
     *
     * @param categoryUniqueCode
     * @return
     */
    public List<PlanControlSceneBo> selectCheckSceneByCategoryCode(String categoryUniqueCode, String remark) {
        IotQualityControlParam param = new IotQualityControlParam();
        param.setCategoryCode(categoryUniqueCode);
        param.setRemark(remark);
        RdfaResult<ArrayList<IotQualityControlVo>> rdfaResult = iotQualityCheckDataDubboService
                .queryQualityControlCodeByCategoryCode(param);
        log.info("selectCheckSceneByCategoryCode param:{},result:{}", JsonUtil.toJson(param), JsonUtil.toJson(rdfaResult));
        if (Objects.nonNull(rdfaResult) && rdfaResult.isSuccess() && CollectionUtils.isNotEmpty(rdfaResult.getData())) {
            return rdfaResult.getData().stream()
                    .collect(Collectors.toMap(x -> x.getQualityControlScenarioCode(), x -> x.getQualityControlScenarioName(), (k1, k2) -> k1))
                    .entrySet()
                    .stream()
                    .map(itemEntry -> {
                        PlanControlSceneBo sceneBo = new PlanControlSceneBo();
                        sceneBo.setScenarioName(itemEntry.getValue());
                        sceneBo.setScenarioCode(itemEntry.getKey());
                        return sceneBo;
                    }).collect(Collectors.toList());
        }
        return Lists.newArrayList();
    }


    public List<StandardItemBo> checkItemBySceneCode(String categoryUniqueCode, String sceneCode, String remark) {
        IotQualityControlCodeParam codeParam = new IotQualityControlCodeParam();
        codeParam.setCategoryCode(categoryUniqueCode);
        codeParam.setQualityControlScenarioCode(sceneCode);
        codeParam.setRemark(remark);
        RdfaResult<ArrayList<IotQualityControlCheckVo>> rdfaResult = iotQualityCheckDataDubboService
                .queryCheckCodeByQualityControlCode(codeParam);
        log.info("checkItemBySceneCode param categoryUniqueCode:{},sceneCode:{},result:{}", categoryUniqueCode, sceneCode, JsonUtil.toJson(rdfaResult));
        if (Objects.nonNull(rdfaResult) && rdfaResult.isSuccess() && CollectionUtils.isNotEmpty(rdfaResult.getData())) {
            return rdfaResult.getData().stream().map(x -> {
                StandardItemBo itemBo = new StandardItemBo();
                itemBo.setItemUniqueCode(x.getCheckCode());
                itemBo.setStandardItemName(x.getCheckItem());
                return itemBo;
            }).collect(Collectors.toList());
        }
        return Lists.newArrayList();
    }

    /**
     * 流通信息
     *
     * @param traceCode 跟踪代码
     */
    public TraceCodeCirculationVo circulationInfo(String traceCode, String eid, String goodsCode, String batchNo) {
        // 参数组装
        CirculationParam param = new CirculationParam();
        if (StringUtils.isNotBlank(traceCode)) {
            param.setTraceCode(traceCode);
        }
        param.setShipperCode(eid);
        param.setBatchNo(batchNo);
        param.setGoodsCode(goodsCode);
        // 请求
        log.info("请求大数据[getTraceCirculationInformation],获取流通信息入参：{}", JSON.toJSONString(param));
        RdfaResult<TraceCodeCirculationVo> result;
        try {
            result = qualityControlDubboService.getTraceCirculationInformation(param);
        } catch (Exception e) {
            log.error("circulationInfo-error", e);
            return null;
        }
        log.info("请求大数据[getTraceCirculationInformation],获取流通信息出参：{}", JSON.toJSONString(result));
        TraceCodeCirculationVo vo = null;
        if (result.isSuccess() && (vo = result.getData()) != null) {
            return vo;
        }
        return null;
    }

    /**
     * 根据追溯码查询生产质控数据
     *
     * @param traceCode
     * @return
     */
    public Optional<ProductionVo> getProductionQualityControl(String traceCode, String eid, String goodsCode, String batchNo) {
        // 分装请求数据
        CirculationParam param = new CirculationParam();
        if (StringUtils.isNotBlank(traceCode)) {
            param.setTraceCode(traceCode);
        }
        param.setShipperCode(eid);
        param.setBatchNo(batchNo);
        param.setGoodsCode(goodsCode);
        RdfaResult<ProductionVo> result;
        log.info("请求大数据[getProductionQualityControl],根据追溯码查询生产质控数据,入参：{}", JSON.toJSONString(param));
        try {
            result = qualityControlDubboService.getProductionQualityControl(param);
        } catch (Exception e) {
            log.error("getProductionQualityControl-error", e);
            return Optional.empty();
        }
        log.info("请求大数据[getProductionQualityControl],根据追溯码查询生产质控数据,出参：{}", JSON.toJSONString(result));
        if (result.isSuccess() && result.getData() != null) {
            return Optional.of(result.getData());
        }
        return Optional.empty();
    }

    /**
     * 查询全量在线运行数量
     *
     * @return
     */
    public IotQualityStatistical countStatistical(ClassTypeEnum classTypeEnum) {

        IotQualityStatisticalParam param = new IotQualityStatisticalParam();
        param.setCategoryType(classTypeEnum.getType());
        param.setCategoryCodes(StringUtil.getCategoryCodesByClassType(classTypeEnum));
        IotQualityStatisticalVo iotQualityStatisticalVo = null;
        log.info("countStatistical-param:{}", JsonUtil.toJson(param));
        try {
            iotQualityStatisticalVo = iotQualityStatisticalResultDubboService.countStatistical(param);
        } catch (Exception e) {
            log.error("countStatistical-error", e);
            return null;
        }
        log.info("countStatistical-result:{}", JsonUtil.toJson(iotQualityStatisticalVo));
        return BeanMapperUtils.copyProperties(iotQualityStatisticalVo, IotQualityStatistical.class);
    }


    /**
     * 全链质控统计
     *
     * @return
     */
    public IotQualityStatistical countDeviceStatistical(ClassTypeEnum classTypeEnum) {
        IotQualityDeviceStatisticalParam param = new IotQualityDeviceStatisticalParam();
        param.setCategoryType(classTypeEnum.getType());
        param.setCategoryCodes(StringUtil.getCategoryCodesByClassType(classTypeEnum));
        IotQualityStatisticalVo iotQualityStatisticalVo = null;
        log.info("countDeviceStatistical-param:{}", JsonUtil.toJson(param));
        try {
            iotQualityStatisticalVo = iotQualityStatisticalResultDubboService.countDeviceStatistical(param);
        } catch (Exception e) {
            log.error("countDeviceStatistical-error", e);
            return null;
        }
        log.info("countDeviceStatistical-result:{}", JsonUtil.toJson(iotQualityStatisticalVo));
        return BeanMapperUtils.copyProperties(iotQualityStatisticalVo, IotQualityStatistical.class);
    }


    /**
     * 按企业查询率
     *
     * @param enterpriseIds
     * @param classTypeEnum
     * @return
     */
    public List<IotQualityDeviceStatistical> queryDeviceStatistical(List<Long> enterpriseIds, ClassTypeEnum classTypeEnum) {
        IotQualityDeviceStatisticalParam param = new IotQualityDeviceStatisticalParam();
        param.setCategoryType(classTypeEnum.getType());
        param.setCategoryCodes(StringUtil.getCategoryCodesByClassType(classTypeEnum));
        param.setEnterpriseIds(enterpriseIds);
        log.info("queryDeviceStatistical-param:{}", JsonUtil.toJson(param));
        List<IotQualityDeviceStatisticalVo> iotQualityStatisticalVos = null;
        try {
            iotQualityStatisticalVos = iotQualityStatisticalResultDubboService.queryDeviceStatistical(param);
        } catch (Exception e) {
            log.error("queryDeviceStatistical-error", e);
            return new ArrayList<>();
        }
        log.info("queryDeviceStatistical-result:{}", JsonUtil.toJson(iotQualityStatisticalVos));
        return BeanMapperUtils.copyProperties(iotQualityStatisticalVos, IotQualityDeviceStatistical.class);
    }


    /**
     * 获取报警运营信息列表
     *
     * @param eid                    企业id
     * @param categoryUniqueCodeList 类目唯一编码集合
     * @param ennCodeList            追溯码集合
     * @param batchNoList            批号集合
     * @param pageNum
     * @param pageSize
     * @return {@link List}<{@link Object}>
     */
    public PagedResultVo<OperationInfoBo> alarmOperationList(long eid, List<String> categoryUniqueCodeList, List<String> ennCodeList, List<String> batchNoList, Integer pageNum, Integer pageSize) {
        IotQualityDeviceDataParam dataParam = new IotQualityDeviceDataParam();
        dataParam.setEnterpriseId(eid);
        dataParam.setCategoryCodeList(categoryUniqueCodeList);
        dataParam.setEnnCodeList(ennCodeList);
        dataParam.setScheduleBatchList(batchNoList);
        dataParam.setPageNum(pageNum);
        dataParam.setPageSize(pageSize);
        log.info("请求大数据-queryDeviceProjectData-param:{}", JsonUtil.toJson(dataParam));
        PageInfo<IotQualityDeviceDataVo> dataVoPageInfo = iotQualityDeviceDataDubboService.queryDeviceProjectData(dataParam);
        log.info("请求大数据-queryDeviceProjectData-result:{}", JsonUtil.toJson(dataVoPageInfo));
        if (CollectionUtils.isEmpty(dataVoPageInfo.getList())) {
            return PageConverter.pagedResult(dataVoPageInfo.getPageNum(), dataVoPageInfo.getPageSize());
        }
        List<OperationInfoBo> result = dataVoPageInfo.getList().stream().map(deviceDataVo -> {
            OperationInfoBo operationInfoBo = new OperationInfoBo();
            operationInfoBo.setOperationMainBody(deviceDataVo.getCompCodeTxt());
            operationInfoBo.setProjectName(deviceDataVo.getProjectDepict());
            operationInfoBo.setCustomerName(deviceDataVo.getCustomerDepict());
            operationInfoBo.setInstallDate(deviceDataVo.getCrtDate());
            operationInfoBo.setTraceCode(deviceDataVo.getEnnCode());
            operationInfoBo.setBatchNo(deviceDataVo.getScheduleBatchNumber());
            return operationInfoBo;
        }).collect(Collectors.toList());
        return PageConverter.pagedResult(result, dataVoPageInfo.getTotal(), dataVoPageInfo.getPageNum(), dataVoPageInfo.getPageSize());
    }


    /**
     * 获取PE应用信息列表
     *
     * @param param 参数
     * @return {@link List}<{@link EngineeringVo}>
     */
    private List<EngineeringVo> peApplyList(EngineeringDataParam param) {
        // 入参判断
        Assert.isNotTrue(param == null, "缺少参数", Level.INFO);
        // 请求
        log.info("请求大数据[-getEngineeringData-],获取PE应用信息列表，入参：{}", JsonUtil.toJson(param));
        RdfaResult<ArrayList<EngineeringVo>> result = this.qualityControlDubboService.getEngineeringData(param);
        log.info("请求大数据[-getEngineeringData-],获取PE应用信息列表，出参：{}", JSON.toJSONString(result));
        List<EngineeringVo> vo = null;
        if (result.isSuccess() && (vo = result.getData()) != null) {
            return vo;
        }
        return Lists.newArrayList();
    }

    /**
     * 获取PE应用信息列表 - 通过商品+批次
     *
     * @param eid               企业ID
     * @param goodsAndBatchList 商品和批次  k->商品，v->批次
     * @return {@link List}<{@link EngineeringVo}>
     */
    public List<EngineeringVo> peApplyListByBatch(long eid, List<Pair<String, String>> goodsAndBatchList) {
        // 入参判断
        Assert.isNotTrue(eid <= 0 || CollectionUtils.isEmpty(goodsAndBatchList), "缺少参数", Level.INFO);
        EngineeringDataParam param = new EngineeringDataParam();
        param.setEnterpriseId(eid);
        List<BindingParam> bindingParamList = goodsAndBatchList.stream().map(x -> {
            BindingParam bp = new BindingParam();
            bp.setGoodsCode(x.getKey());
            bp.setBatchNo(x.getValue());
            return bp;
        }).collect(Collectors.toList());
        param.setBindingParams(bindingParamList);
        // 请求
        return this.peApplyList(param);
    }

    /**
     * 获取PE应用信息列表 - 通过追溯码
     *
     * @param eid           企业ID
     * @param traceCodeList 追溯码列表
     * @return {@link List}<{@link EngineeringVo}>
     */
    public List<EngineeringVo> peApplyListByTraceCode(long eid, List<String> traceCodeList) {
        // 入参判断
        Assert.isNotTrue(eid <= 0 || CollectionUtils.isEmpty(traceCodeList), "缺少参数", Level.INFO);
        EngineeringDataParam param = new EngineeringDataParam();
        param.setEnterpriseId(eid);
        List<BindingParam> bindingParamList = traceCodeList.stream().map(x -> {
            BindingParam bp = new BindingParam();
            bp.setTraceCode(x);
            return bp;
        }).collect(Collectors.toList());
        param.setBindingParams(bindingParamList);
        // 请求
        return this.peApplyList(param);
    }

    /**
     * 质控检验偏差批次数量
     *
     * @param param
     * @return
     */
    public Long qualityDistortionBatchNumber(DistortionBatchNumberParam param) {

        // 请求
        log.info("请求大数据[-qualityDistortionBatchNumber-]，入参：{}", JsonUtil.toJson(param));
        try {
            RdfaResult<Long> longRdfaResult = iotSleuthDeviateStatisticsDubboService.qualityDistortionBatchNumber(param);
            log.info("请求大数据[-qualityDistortionBatchNumber-]，出参：{}", JSON.toJSONString(longRdfaResult));
            if (longRdfaResult.isSuccess() && (longRdfaResult.getData()) != null) {
                return longRdfaResult.getData();
            }
        } catch (Exception e) {
            log.error("请求大数据[-qualityDistortionBatchNumber-]-error", e);
        }
        return 0l;
    }

    /**
     * 批量查询质控超过偏差的数
     *
     * @param categoryCodeList
     * @return
     */
    public List<QualityDistortionVo> qualityDistortion(List<String> categoryCodeList, Long enterpriseId) {
        // 请求
        log.info("请求大数据[-qualityDistortion-]，入参：{},eid:{}", JsonUtil.toJson(categoryCodeList), enterpriseId);
        try {
            RdfaResult<ArrayList<QualityDistortionVo>> arrayListRdfaResult = iotSleuthDeviateStatisticsDubboService.qualityDistortion(categoryCodeList, enterpriseId);
            log.info("请求大数据[-qualityDistortion-]，出参：{}", JSON.toJSONString(arrayListRdfaResult));
            if (arrayListRdfaResult.isSuccess() && (arrayListRdfaResult.getData()) != null) {
                return arrayListRdfaResult.getData();
            }
        } catch (Exception e) {
            log.error("请求大数据[-qualityDistortion-]-error", e);
        }
        return new ArrayList<>();
    }

    /**
     * 商品概览列表
     *
     * @param param
     * @return
     */
    public PagedResultVo<DistortionSupervisionVo> distortionSupervisionSearch(DistortionSupervisionParam param) {

        log.info("请求大数据[-distortionSupervisionSearch-]，入参：{}", JsonUtil.toJson(param));
        RdfaResult<PagedResultVo<DistortionSupervisionVo>> pagedResultVoRdfaResult = iotSleuthDeviateStatisticsDubboService.qualityDistortionSupervision(param);
        log.info("请求大数据[-distortionSupervisionSearch-]，出参：{}", JSON.toJSONString(pagedResultVoRdfaResult));
        if (pagedResultVoRdfaResult.isSuccess()) {
            return pagedResultVoRdfaResult.getData();
        }
        return PageConverter.pagedResult(param.getPageNum(), param.getPageSize());
    }

    /**
     * 批次查询
     *
     * @param batchQueryCmd
     * @return
     */
    public List<String> queryBatchList(BatchQueryCmd batchQueryCmd) {
        log.info("请求大数据[-queryBatchList-]，入参：{},eid:{}", batchQueryCmd.getGoodsCode(), batchQueryCmd.getEnterpriseId());
        SleuthGoodsBatchParam sleuthGoodsBatchParam = BeanMapperUtils.copyProperties(batchQueryCmd, SleuthGoodsBatchParam.class);
        RdfaResult<ArrayList<String>> arrayListRdfaResult = iotSleuthDeviateStatisticsDubboService.queryBatchList(sleuthGoodsBatchParam);
        log.info("请求大数据[-qualityDistortion-]，出参：{}", JSON.toJSONString(arrayListRdfaResult));
        if (arrayListRdfaResult.isSuccess()) {
            return arrayListRdfaResult.getData();
        }
        return new ArrayList<>();
    }

    /**
     * 数据明细
     *
     * @param param
     * @return
     */
    public InspectionDataDetailVo queryInspectionDataDetail(InspectionDataDetailParam param) {

        log.info("请求大数据[-queryInspectionDataDetail-]，入参：{}", JsonUtil.toJson(param));
        RdfaResult<InspectionDataDetailVo> inspectionDataDetailVoRdfaResult = iotSleuthDeviateStatisticsDubboService.inspectionDataDetail(param);
        log.info("请求大数据[-qualityDistortion-]，出参：{}", JSON.toJSONString(inspectionDataDetailVoRdfaResult));
        if (inspectionDataDetailVoRdfaResult.isSuccess()) {
            return inspectionDataDetailVoRdfaResult.getData();
        }
        return null;
    }


    /**
     * 查询大数据各个仓的检测统计数据
     *
     * @param batchCmd
     * @return
     */
    public InStorageBatchStatisticsBo queryWareStatisticsData(InStorageBatchCmd batchCmd) {
        log.info("queryWareStatisticsData 参数:{}", JsonUtil.toJson(batchCmd));
        try {
            RdfaResult<InStorageBatchStatisticsVo> rdfaResult = iotSleuthDeviateStatisticsDubboService
                    .wareStatisticsData(BeanMapperUtils.copyProperties(batchCmd, InStorageBatchParam.class));
            log.info("queryWareStatisticsData param:{} result:{}", JsonUtil.toJson(batchCmd), JsonUtil.toJson(rdfaResult));
            if (rdfaResult.isSuccess()) {
                return BeanMapperUtils.copyProperties(rdfaResult.getData(), InStorageBatchStatisticsBo.class);
            }
        } catch (Exception e) {
            log.error("queryWareStatisticsData error:{}", JsonUtil.toJson(batchCmd), e);
        }
        return null;
    }

    /**
     * 商品数据对比
     *
     * @param param
     * @return
     */
    public PagedResultVo<GoodsDeviateContrastBo> queryGoodsDeviateContras(GoodsDeviateCmd param) {
        log.info("调用大数据接口-[queryGoodsDeviateInfo]-入参：{}", JsonUtil.toJson(param));
        GoodsDeviateStatisticsParam goodsDeviateStatisticsParam = BeanMapperUtils.copyProperties(param, GoodsDeviateStatisticsParam.class);
        PagedResultVo<GoodsDeviateStatisticsVo> resultVo = new PagedResultVo<>();

        try {
            resultVo = sleuthGoodsItemDeviateDubboService.queryGoodsDeviateInfo(goodsDeviateStatisticsParam);
            log.info("调用大数据接口-[queryGoodsDeviateInfo]-出参：{}", JsonUtil.toJson(resultVo));
        } catch (Exception e) {
            log.error("调用大数据接口-[queryGoodsDeviateInfo]-异常：{}，入参为：{}", e,JsonUtil.toJson(param));
            return PageConverter.pagedResult(param.getPageNum(),param.getPageSize());
        }
        List<GoodsDeviateContrastBo> bos = BeanMapperUtils.copyProperties(resultVo.getRecords(), GoodsDeviateContrastBo.class);
        return PageConverter.pagedResult(bos, resultVo.getTotal(), resultVo.getPageNum(), resultVo.getPageSize());
    }


    /**
     * 商品数据明细
     *
     * @param param
     * @return
     */
    public PagedResultVo<GoodsDeviateDataDetailBo> queryGoodsDeviateDetail(GoodsDeviateCmd param) {
        log.info("调用大数据接口-[queryGoodsDeviateDetail]-入参：{}", JsonUtil.toJson(param));
        GoodsDeviateStatisticsParam goodsDeviateStatisticsParam = BeanMapperUtils.copyProperties(param, GoodsDeviateStatisticsParam.class);
        PagedResultVo<GoodsDeviateDetailVo> resultVo = new PagedResultVo<>();

        try {
            resultVo = sleuthGoodsItemDeviateDubboService.queryGoodsDeviateDetail(goodsDeviateStatisticsParam);
            log.info("调用大数据接口-[queryGoodsDeviateDetail]-出参：{}", JsonUtil.toJson(resultVo));
        } catch (Exception e) {
            log.error("调用大数据接口-[queryGoodsDeviateDetail]-异常：{}，入参为：{}", e,JsonUtil.toJson(param));
            return PageConverter.pagedResult(param.getPageNum(),param.getPageSize());
        }

        List<GoodsDeviateDataDetailBo> bos = BeanMapperUtils.copyProperties(resultVo.getRecords(), GoodsDeviateDataDetailBo.class);
        return PageConverter.pagedResult(bos, resultVo.getTotal(), resultVo.getPageNum(), resultVo.getPageSize());
    }


    /**
     * 批次数据对比
     *
     * @param param
     * @return
     */
    public PagedResultVo<BatchDeviateContrastBo> queryBatchDeviateInfo(BatchDeviateCmd param) {
        log.info("调用大数据接口-[queryBatchDeviateInfo]-入参：{}", JsonUtil.toJson(param));
        BatchDeviateStatisticsParam batchDeviateStatisticsParam = BeanMapperUtils.copyProperties(param, BatchDeviateStatisticsParam.class);
        PagedResultVo<BatchDeviateStatisticsVo> resultVo = new PagedResultVo<>();

        try {
            resultVo = sleuthGoodsItemDeviateDubboService.queryBatchDeviateInfo(batchDeviateStatisticsParam);
            log.info("调用大数据接口-[queryBatchDeviateInfo]-出参：{}", JsonUtil.toJson(resultVo));
        } catch (Exception e) {
            log.error("调用大数据接口-[queryBatchDeviateInfo]-异常：{}，入参为：{}", e,JsonUtil.toJson(param));
            return PageConverter.pagedResult(param.getPageNum(),param.getPageSize());
        }

        List<BatchDeviateContrastBo> bos = BeanMapperUtils.copyProperties(resultVo.getRecords(), BatchDeviateContrastBo.class);
        return PageConverter.pagedResult(bos, resultVo.getTotal(), resultVo.getPageNum(), resultVo.getPageSize());
    }


    /**
     * 批次数据明细
     *
     * @param param
     * @return
     */
    public PagedResultVo<BatchDeviateDataDetailBo> queryBatchDeviateDetail(BatchDeviateCmd param) {
        log.info("调用大数据接口-[queryBatchDeviateDetail]-入参：{}", JsonUtil.toJson(param));
        BatchDeviateStatisticsParam batchDeviateStatisticsParam = BeanMapperUtils.copyProperties(param, BatchDeviateStatisticsParam.class);
        PagedResultVo<BatchDeviateDetailVo> resultVo = new PagedResultVo<>();

        try {
            resultVo = sleuthGoodsItemDeviateDubboService.queryBatchDeviateDetail(batchDeviateStatisticsParam);
            log.info("调用大数据接口-[queryBatchDeviateDetail]-出参：{}", JsonUtil.toJson(resultVo));
        } catch (Exception e) {
            log.error("调用大数据接口-[queryBatchDeviateDetail]-异常：{}，入参为：{}", e,JsonUtil.toJson(param));
            return PageConverter.pagedResult(param.getPageNum(),param.getPageSize());
        }

        List<BatchDeviateDataDetailBo> bos = BeanMapperUtils.copyProperties(resultVo.getRecords(), BatchDeviateDataDetailBo.class);
        return PageConverter.pagedResult(bos, resultVo.getTotal(), resultVo.getPageNum(), resultVo.getPageSize());
    }


    /**
     * 批次数据对比更新分析记录
     *
     * @param cmd
     */
    public void updateAnalysisRecord(UpdateAnalysisRecordInfoCmd cmd) {
        log.info("批次数据对比更新分析记录调用大数据接口-[updateAnalysisRecordById]-入参：{}", JsonUtil.toJson(cmd));
        UpdateAnalysisRecordParam param = BeanMapperUtils.copyProperties(cmd, UpdateAnalysisRecordParam.class);
        if(0 == sleuthGoodsItemDeviateDubboService.updateAnalysisRecordById(param)){
            log.info("调用大数据接口-[updateAnalysisRecord]-入参：{}", JsonUtil.toJson(cmd));
            Assert.throwException("更新偏差分析失败");
        }
    }
}
