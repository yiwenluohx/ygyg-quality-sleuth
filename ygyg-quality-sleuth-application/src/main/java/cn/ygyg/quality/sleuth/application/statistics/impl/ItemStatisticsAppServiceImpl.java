package cn.ygyg.quality.sleuth.application.statistics.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.data.yard.trace.client.dto.param.DistortionBatchNumberParam;
import cn.ygyg.data.yard.trace.client.dto.param.DistortionSupervisionParam;
import cn.ygyg.data.yard.trace.client.dto.param.InspectionDataDetailParam;
import cn.ygyg.data.yard.trace.client.dto.vo.DistortionSupervisionVo;
import cn.ygyg.data.yard.trace.client.dto.vo.InspectionDataDetailVo;
import cn.ygyg.data.yard.trace.client.dto.vo.QualityDistortionVo;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.PullDataModel;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.instorage.QualityItemDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.InstorageExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemErrorCountCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.trace.client.dto.TracePackSumOfBatchExtDto;
import com.alibaba.fastjson.JSON;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import javafx.util.Pair;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;

import cn.ygyg.quality.sleuth.application.handler.CheckTaskHandler;
import cn.ygyg.quality.sleuth.application.handler.*;
import cn.ygyg.quality.sleuth.application.model.IotQualityDeviceStatistical;
import cn.ygyg.quality.sleuth.application.model.IotQualityStatistical;
import cn.ygyg.quality.sleuth.application.model.bo.QualityIndexBo;
import cn.ygyg.quality.sleuth.application.model.bo.SampleStatisticsBo;
import cn.ygyg.quality.sleuth.application.model.bo.SupplierQualityBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.user.client.dto.enterprise.vo.EnterpriseIdNameDubboVO;
import com.alibaba.nacos.common.utils.Objects;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/16 2:21 PM
 * @menu
 */
@Service
public class ItemStatisticsAppServiceImpl implements ItemStatisticsAppService {
    private final static Logger log = LoggerFactory.getLogger(ItemStatisticsAppServiceImpl.class);


    @Autowired
    private BrainCheckItemTaskService brainCheckItemTaskService;

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private SleuthCheckItemStatisticsService itemStatisticsService;

    @Autowired
    private BrainOperateCheckItemTaskService brainOperateCheckItemTaskService;

    @Autowired
    private CheckTaskHandler checkTaskHandler;

    @Autowired
    private ItemStatisticsAppService itemStatisticsAppService;

    @Autowired
    private SleuthCheckItemStatisticsService sleuthCheckItemStatisticsService;

    @Autowired
    private SleuthCheckStatisticsService sleuthCheckStatisticsService;

    @Autowired
    private CheckEventHandler checkEventHandler;

    @Autowired
    private QualityTraceHandler qualityTraceHandler;
    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private EnterpriseHandler enterpriseHandler;
    @Autowired
    private PerformanceDeliveryHandler performanceDeliveryHandler;
    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;
    @Autowired
    private ApolloConfigUtil apolloConfigUtil;
    @Autowired
    private BrainOperateCheckItemTaskService operateCheckItemTaskService;
    @Autowired
    private BrainCheckItemTaskDetailService checkItemTaskDetailService;

    @Override
    public List<CheckItemErrorCountBo> countQualityItemError(ItemErrorCountCmd countCmd) {
        if (CollectionUtils.isEmpty(countCmd.getCategoryUniqueCodes())) {
            return Lists.newArrayList();
        }
        List<CheckItemErrorCountBo> countBos = sleuthCheckItemStatisticsService.countInstorageItemError(countCmd);
        if (CollectionUtils.isEmpty(countBos)) {
            return Lists.newArrayList();
        }
        countBos.forEach(item -> {
            BigDecimal falseBigDecimal = new BigDecimal(item.getFalseNum());
            BigDecimal totalBigDecimal = new BigDecimal(item.getTotalNum());
            DecimalFormat decimalFormat = new DecimalFormat("#.##%");
            String value = decimalFormat.format(falseBigDecimal.divide(totalBigDecimal, 5, BigDecimal.ROUND_HALF_UP));
            item.setErrorRate(value);
        });
        return countBos;
    }

    @Override
    public List<CheckItemMonitorBo> selectQualityItemMonitorList(CheckItemErrorBaseCmd baseCmd) {
        if (CollectionUtils.isEmpty(baseCmd.getItemNameList()) || CollectionUtils.isEmpty(baseCmd.getCategoryUniqueCodes())) {
            return Lists.newArrayList();
        }
        return sleuthCheckItemStatisticsService.selectItemListByParam(baseCmd, String.valueOf(SceneTypeEnum.WAREHOUSING_INSPECTION.getCode()));
    }

    @Override
    public PagedResultVo<QualityItemDetailBo> pageQualityItem(ItemDetailCmd itemDetailCmd) {
        if (CollectionUtils.isEmpty(itemDetailCmd.getCategoryUniqueCodes()) || CollectionUtils.isEmpty(itemDetailCmd.getItemNameList())) {
            return PageConverter.pagedResult(itemDetailCmd.getPageNum(), itemDetailCmd.getPageSize());
        }
        Page<SleuthCheckItemStatistics> page = sleuthCheckItemStatisticsService.pageQualityItem(itemDetailCmd);
        if (page.isEmpty()) {
            return PageConverter.pagedResult(page.getPageNum(), page.getPageSize());
        }
        String warning = "不符合质量标准要求";
        List<QualityItemDetailBo> detailBos = page.getResult().stream().map(item -> {
            InstorageExtInfo instorageExtInfo = JsonUtil.toBean(item.getExtInfo(), InstorageExtInfo.class);
            QualityItemDetailBo detailBo = new QualityItemDetailBo();
            detailBo.setCheckTime(item.getStatisticsTime());
            detailBo.setItemName(item.getItemName());
            detailBo.setBatchNo(item.getBatchNo());
            detailBo.setSampleNum(item.getFalseNum());
            detailBo.setReceiveNo(instorageExtInfo.getReceiveNo());
            detailBo.setWareHouseName(instorageExtInfo.getWareHouseName());
            detailBo.setWarning(warning);
            return detailBo;
        }).collect(Collectors.toList());

        return PageConverter.pagedResult(detailBos, page.getTotal(), page.getPageNum(), page.getPageSize());
    }


    @Override
    public List<ErrorItemInfoBo> selectErrorItemInfo(CheckItemErrorBaseCmd baseCmd) {
        if (CollectionUtils.isEmpty(baseCmd.getItemNameList()) || CollectionUtils.isEmpty(baseCmd.getCategoryUniqueCodes())) {
            return Lists.newArrayList();
        }
        return sleuthCheckItemStatisticsService.selectErrorItemInfo(baseCmd);
    }


    @Override
    public List<String> qualityItemList(ItemErrorCountCmd countCmd) {
        return sleuthCheckItemStatisticsService.selectQualityItemInfo(countCmd)
                .stream().map(x -> x.getItemName()).distinct().collect(Collectors.toList());
    }


    @Override
    public void pullProdDataByTime(Date startTime, Date endTime, int statisticsType, Date statisticsTime) {
        log.info("pullProdDataByTime-startTime={},endTime={},statisticsType={},statisticsTime={}", startTime, endTime, statisticsType, statisticsTime);
        List<SleuthCheckItemStatisticsBo> sleuthCheckItemStatistics = brainCheckItemTaskService.queryStatistics(startTime, endTime);
        if (sleuthCheckItemStatistics.isEmpty()) {
            //todo日志
            log.info("pullProdDataByTime-empty");
            return;
        }

        /**过滤出已经统计的处理 以及不需要处理的数据*/
        PullDataModel pullDataModel = eqDataHandler(sleuthCheckItemStatistics, SceneTypeEnum.FINISHED_PRODUCT, statisticsType, statisticsTime);

        /**插入数据*/
        itemStatisticsAppService.insertList(pullDataModel);
    }


    @Override
    public void pullOperationDataByTime(Date startTime, Date endTime, int statisticsType, Date statisticsTime) {
        log.info("pullOperationDataByTime-startTime={},endTime={},statisticsType={},statisticsTime={}", startTime, endTime, statisticsType, statisticsTime);
        List<SleuthCheckItemStatisticsBo> sleuthCheckItemStatistics = brainOperateCheckItemTaskService.queryStatistics(startTime, endTime);

        if (sleuthCheckItemStatistics.isEmpty()) {
            log.info("pullOperationDataByTime-empty");
            return;
        }
        /**过滤出已经统计的处理 以及不需要处理的数据*/
        PullDataModel pullDataModel = eqDataHandler(sleuthCheckItemStatistics, SceneTypeEnum.OPERATION, statisticsType, statisticsTime);

        itemStatisticsAppService.insertList(pullDataModel);
    }

    /**
     * 不包含
     * enterprise_id,
     * category_unique_code,
     * batch_no,
     * item_name 分组
     *
     * @param sleuthCheckItemStatistics 侦探检查项目统计
     * @param sceneTypeEnum             现场枚举类型
     * @param statisticsType            数据类型
     * @param statisticsTime            统计时间
     * @return {@link Pair}<{@link List}<{@link SleuthCheckItemStatistics}>, {@link Set}<{@link Long}>>
     * <p>
     * SleuthCheckItemStatistics 需要插入的数据
     * value 需要变更为不处理的数据
     * w
     */
    private PullDataModel eqDataHandler(List<SleuthCheckItemStatisticsBo> sleuthCheckItemStatistics, SceneTypeEnum sceneTypeEnum, int statisticsType, Date statisticsTime) {


        /** 查询已经统计过的数据需要过滤 */
        SleuthCheckItemStatistics parm = new SleuthCheckItemStatistics();
        parm.setStatisticsTime(DateUtil.format(statisticsTime, DateUtil.FMT_DEFAULT_DATA));
        parm.setDeleteFlag(YesOrNo._0.getCode());
        parm.setSceneType(sceneTypeEnum.getCode());
        List<SleuthCheckItemStatistics> exitList = itemStatisticsService.selectList(parm);


        List<SleuthCheckItemStatistics> result = Lists.newArrayList();
        Set<Long> updateItemStatisticsIds = new HashSet<>();
        Set<Long> updateCreateTimeStatisticsIds = new HashSet<>();


        Map<String, List<SleuthCheckItemStatistics>> collect = exitList.stream().collect(Collectors.groupingBy(it -> getKey(it)));
        for (SleuthCheckItemStatisticsBo statistics : sleuthCheckItemStatistics) {

            statistics.setItemStatisticsId(snowflakeHandler.nextId());
            statistics.setClassType(StringUtil.getClassTypeEnumCodeByCategoryUniqueCode(statistics.getCategoryUniqueCode()).getType());
            statistics.setStatisticsTime(DateUtil.format(statisticsTime, DateUtil.FMT_DEFAULT_DATA));
            statistics.setDisposeStatus(DisposeStateEnum.DEFAULT.getCode());
            if (statistics.getFalseNum() > 0) {
                statistics.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
            }
            statistics.setSceneType(sceneTypeEnum.getCode());
            statistics.setDisposeResult(-1);
            statistics.setDisposeInfoId(0L);
            statistics.setDisposeResultType(-1);
            statistics.setStatisticsType(statisticsType);
            statistics.setDeleteFlag(YesOrNo._0.getCode());
            statistics.setCreateByUserId(-1L);
            statistics.setCreateByEnterpriseId(-1L);
            statistics.setUpdateByUserId(-1L);
            statistics.setUpdateByEnterpriseId(-1L);
            String key = getKey(statistics);
            List<SleuthCheckItemStatistics> hasStatisList = collect.get(key);

            if (!CollectionUtils.isEmpty(hasStatisList)) {
                long totalNum = hasStatisList.stream().mapToLong(it -> it.getTotalNum()).sum();
                long falseNum = hasStatisList.stream().mapToLong(it -> it.getFalseNum()).sum();
                long trueNum = hasStatisList.stream().mapToLong(it -> it.getTrueNum()).sum();
                long insertTotal = statistics.getTotalNum() - totalNum;
                long insertFalseNum = statistics.getFalseNum() - falseNum;
                long insertTrueNum = statistics.getTrueNum() - trueNum;
                if (insertTotal != 0 || insertFalseNum != 0 || insertTrueNum != 0) {

                    if (insertTotal < 0 && sceneTypeEnum == SceneTypeEnum.FINISHED_PRODUCT) {
                        //如果插入小于0 可能数据有问题
                        // 统计表已存在的ids
                        List<Long> longs = brainCheckItemTaskService.queryItemNameInfo(statistics.getEnterpriseId(), statistics.getItemName(), statisticsTime, DateUtil.addDay(statisticsTime, 1));
                        log.error("eqDataHandler_insertTotal_error,baseTotalNum={},totalNum={},hasStatisIds={},hasStatisSize={},baseIds={},baseIdSize={}",
                                statistics.getTotalNum(), totalNum, hasStatisList.stream().map(it -> it.getItemStatisticsId() + "").collect(Collectors.joining(",")),
                                StringUtils.join(longs, ","), longs.size()
                        );

                    }

                    SleuthCheckItemStatistics resultBo = BeanMapperUtils.copyProperties(statistics, SleuthCheckItemStatistics.class);
                    resultBo.setFalseNum(insertFalseNum);
                    resultBo.setTotalNum(insertTotal);
                    resultBo.setTrueNum(insertTrueNum);
                    if (sceneTypeEnum == SceneTypeEnum.FINISHED_PRODUCT) {
                        if (insertFalseNum > 0) {
                            resultBo.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
                        } else if (insertFalseNum < 0 && statistics.getDisposeNum() > 0) {
                            resultBo.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
                        } else {
                          /*  List<SleuthCheckItemStatistics> processed = hasStatisList.stream().filter(it -> it.getDisposeStatus() == 1).collect(Collectors.toList());
                            if (processed.size() > 0) {
                                SleuthCheckItemStatistics statistics1 = processed.get(processed.size() - 1);
                                resultBo.setDisposeStatus(DisposeStateEnum.HANDLED.getCode());
                                resultBo.setDisposeResultType(statistics1.getDisposeResultType());
                                resultBo.setDisposeResult(statistics1.getDisposeResult());
                            } else {*/
                            resultBo.setDisposeStatus(DisposeStateEnum.DEFAULT.getCode());
                            /*}*/
                        }
                        if (statistics.getDisposeNum() <= 0) {
                            //未处理改成 无需处理
                            List<Long> itemStatisticsIds = hasStatisList.stream().filter(it -> it.getDisposeStatus() == DisposeStateEnum.NOT_HANDLE.getCode()).map(it -> it.getItemStatisticsId()).collect(Collectors.toList());
                            if (CollectionUtils.isNotEmpty(itemStatisticsIds))
                                updateItemStatisticsIds.addAll(itemStatisticsIds);
                        }
                    } else if (sceneTypeEnum == SceneTypeEnum.OPERATION) {
                        if (insertFalseNum >= 0) {
                            resultBo.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
                        } else {
                            resultBo.setDisposeStatus(DisposeStateEnum.DEFAULT.getCode());
                        }
                    }

                    result.add(resultBo);
                } else {
                    if (sceneTypeEnum == SceneTypeEnum.FINISHED_PRODUCT) {

                        SleuthCheckItemStatistics update = hasStatisList.stream().filter(it -> it.getDisposeStatus() == DisposeStateEnum.NOT_HANDLE.getCode()).max(Comparator.comparing(SleuthCheckItemStatistics::getItemStatisticsId)).orElse(null);
                        //有处理
                        if (update != null) {
                            updateCreateTimeStatisticsIds.add(update.getItemStatisticsId());
                        } else {
                            //没处理
                            //补偿
                            if (statistics.getDisposeNum() > 0) {
                                SleuthCheckItemStatistics resultBo1 = BeanMapperUtils.copyProperties(statistics, SleuthCheckItemStatistics.class);
                                resultBo1.setFalseNum(0 - statistics.getDisposeNum());
                                resultBo1.setTotalNum(0L);
                                resultBo1.setTrueNum(0L);
                                resultBo1.setDisposeStatus(DisposeStateEnum.HANDLED.getCode());
                                result.add(resultBo1);

                                SleuthCheckItemStatistics resultBo2 = BeanMapperUtils.copyProperties(statistics, SleuthCheckItemStatistics.class);
                                resultBo2.setFalseNum(statistics.getDisposeNum());
                                resultBo2.setTotalNum(0L);
                                resultBo2.setTrueNum(0L);
                                resultBo2.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
                                resultBo2.setItemStatisticsId(snowflakeHandler.nextId());
                                result.add(resultBo2);
                            }
                        }

                    }
                }
            } else {
                result.add(statistics);
            }
        }
        return new PullDataModel(result, updateItemStatisticsIds, updateCreateTimeStatisticsIds);
    }

    private String getKey(SleuthCheckItemStatistics statistics) {
        return statistics.getEnterpriseId() + "|" + statistics.getCategoryUniqueCode() + "|" +
                statistics.getSceneType() + "|" + statistics.getBatchNo() + "|" + statistics.getItemName() + "|" + statistics.getGoodsCode();

    }


    @Transactional
    public void insertList(PullDataModel pullDataModel) {

        List<SleuthCheckItemStatistics> key = pullDataModel.getSleuthCheckItemStatistics();
        Set<Long> itemStatisticsIds = pullDataModel.getUpdateItemStatisticsIds();
        Set<Long> updateCreateTimeStatisticsIds = pullDataModel.getUpdateCreateTimeStatisticsIds();
        if (CollectionUtils.isNotEmpty(key)) {
            itemStatisticsService.insertList(key);
        }
        if (CollectionUtils.isNotEmpty(itemStatisticsIds)) {
            itemStatisticsService.updateDisposeDefaultStatistics(itemStatisticsIds);
        }
        if (CollectionUtils.isNotEmpty(updateCreateTimeStatisticsIds)) {
            itemStatisticsService.updateCreateTimeStatisticsIds(updateCreateTimeStatisticsIds);
        }
    }


    @Override
    public PagedResultVo<SupplierQualityBo> supplierQualitySearch(SupplierQualityCmd supplierQualityCmd) {
        SupplierQualitySearchCmd supplierQualitySearchCmd = BeanMapperUtils.copyProperties(supplierQualityCmd, SupplierQualitySearchCmd.class);
        //获取分页的企业数据
        if (ClassTypeEnum.pe.getType() == supplierQualityCmd.getClassType()) {
            //获取这些企业下的所有聚合数据,如果品类为pe管时统计排除原料的质控项
            supplierQualitySearchCmd.setItemNameGroup(apolloConfigUtil.getYlStaticItemNames());
        }
        Page<SleuthCheckItemStatistics> sleuthCheckItemStatistics = itemStatisticsService.supplierQualitySearch(supplierQualitySearchCmd);
        if (sleuthCheckItemStatistics.isEmpty()) {
            return PageConverter.pagedResult(supplierQualityCmd.getPageNum(), supplierQualityCmd.getPageSize());
        }
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        List<Long> enterpriseIds = sleuthCheckItemStatistics.getResult().stream().map(SleuthCheckItemStatistics::getEnterpriseId).collect(Collectors.toList());
        //原材料,静液压
        Map<Long, SupplierQualityStatisticBo> peMap = new HashMap<>();
        Map<Long, QualityDistortionVo> distortionMap = new HashMap<>();
        if (ClassTypeEnum.pe.getType() == supplierQualityCmd.getClassType()) {
            List<SupplierQualityStatisticBo> peStatisticBo = queryPeStatistic(supplierQualityCmd, enterpriseIds);
            peMap = peStatisticBo.stream().collect(Collectors.toMap(a -> a.getEnterpriseId(), b -> b, (k1, k2) -> k1));
            //调用大数据接口获取pe管  质控偏差失真率
            List<QualityDistortionVo> qualityDistortionVos = bigDataSleuthHandler.qualityDistortion(categoryCodesByClassType, null);
            distortionMap = qualityDistortionVos.stream().collect(Collectors.toMap(a -> a.getEnterpriseId(), x -> x, (k1, k2) -> k1));
        }
        //批量获取待处理数总数合格数
        supplierQualitySearchCmd.setEnterpriseIds(enterpriseIds);
        List<SupplierQualitySearchBo> supplierQualitySearchBos = itemStatisticsService.selectListByEnterpriseIds(supplierQualitySearchCmd);
        Map<Long, List<SupplierQualitySearchBo>> enterpriseMap = supplierQualitySearchBos.stream().collect(Collectors.groupingBy(SupplierQualitySearchBo::getEnterpriseId));
        //批量获取企业logo相关信息
        List<EnterpriseIdNameDubboVO> enterpriseIdNameDubboVOS = enterpriseHandler.queryEnterpriseInfoByIds(enterpriseIds);
        Map<Long, String> enterpriseLogoMap = enterpriseIdNameDubboVOS.stream().collect(Collectors.toMap(a -> a.getEnterpriseId(), b -> b.getEnterpriseLogo(), (k1, k2) -> k1));
        //获取交付质控数据
        Map<Long, SampleStatisticsBo> checkMap = CheckAssemblyData(supplierQualityCmd, enterpriseIds, categoryCodesByClassType);
        //获取质量问题数
        List<CheckEventEntBo> checkEventEntBos = getCheckEvent(enterpriseIds, categoryCodesByClassType, supplierQualityCmd);
        //调用大数据接口获取数据
        List<IotQualityDeviceStatistical> iotQualityDeviceStatisticals = bigDataSleuthHandler.queryDeviceStatistical(enterpriseIds, ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        Map<Long, IotQualityDeviceStatistical> iotMap = new HashMap<>();
        if (!CollectionUtils.isEmpty(iotQualityDeviceStatisticals)) {
            iotMap = iotQualityDeviceStatisticals.stream().collect(Collectors.toMap(a -> a.getEnterpriseId(), b -> b, (k1, k2) -> k1));
        }

        //组装数据
        List<SupplierQualityBo> supplierQualityBos = new ArrayList<>();
        Map<Long, IotQualityDeviceStatistical> finalIotMap = iotMap;
        Map<Long, SupplierQualityStatisticBo> finalYlMap = peMap;
        Map<Long, QualityDistortionVo> finalDistortionMap = distortionMap;
        sleuthCheckItemStatistics.getResult().stream().forEach(x -> {
            List<SupplierQualitySearchBo> supplierQualityList = enterpriseMap.get(x.getEnterpriseId());
            SupplierQualityBo supplierQualityBo = getSupplierQualityBo(x, supplierQualityList, supplierQualityCmd.getClassType(), checkEventEntBos);
            supplierQualityBo.setEnterpriseLogo(enterpriseLogoMap.get(x.getEnterpriseId()));
            //交付质控
            SampleStatisticsBo sampleStatisticsBo = checkMap.get(x.getEnterpriseId());
            if (Objects.nonNull(sampleStatisticsBo)) {
                supplierQualityBo.setQualityPassRate(getRate(sampleStatisticsBo.getTrueNum(), sampleStatisticsBo.getTotalNum()));
            }
            //组装静液压和原料数据
            assembleSupplierQuality(supplierQualityBo, finalYlMap, x.getEnterpriseId(), finalDistortionMap);
            supplierQualityBo.setStatisticsTime(DateUtil.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
            //运营效果
            operationEffect(finalIotMap, x.getEnterpriseId(), supplierQualityBo);
            supplierQualityBos.add(supplierQualityBo);
        });
        return PageConverter.pagedResult(supplierQualityBos, sleuthCheckItemStatistics.getTotal(), supplierQualityCmd.getPageNum(), supplierQualityCmd.getPageSize());
    }

    @Override
    public List<QualityIndexBo> qualityIndexQuery(QualityIndexCmd qualityIndexCmd) {
        List<QualityIndexBo> qualityIndexBos = new ArrayList<>();
        if (qualityIndexCmd.getClassType() == ClassTypeEnum.pe.getType()) {
            //获取pe管数据
            qualityIndexBos = qualityIndexPeQuery(qualityIndexCmd);

        } else {
            //获取报警器数据
            qualityIndexBos = qualityIndexAlarmQuery(qualityIndexCmd);
        }
        return qualityIndexBos;
    }

    /**
     * 获取项分组
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/26
     */
    private List<String> getItemNameList(String desc, Integer classType) {
        ItemGroupEnum parse = ItemGroupEnum.parse(desc);
        List<String> itemNameByGroup = StringUtil.getItemNameByGroup(ClassTypeEnum.parse(classType), parse);
        return itemNameByGroup;
    }

    @Override
    public CommodityStatisticsBo commodityStatisticsQuery(QualityIndexCmd qualityIndexCmd) {
        //赋码数量
        CommodityStatisticsBo commodityStatisticsBo = new CommodityStatisticsBo();
        long codedGoodsTotal = qualityTraceHandler.activationCodeSummation(qualityIndexCmd.getEnterpriseId(), qualityIndexCmd.getCategoryUniqueCodeList());
        commodityStatisticsBo.setCodedGoodsTotal(codedGoodsTotal);
        //质控异常数量
        Long abnormalCount = queryAbnormalCount(qualityIndexCmd);
        commodityStatisticsBo.setQualityAbnormalTotal(abnormalCount);
        //采购商收货数量
        BigDecimal receivingCount = performanceDeliveryHandler.getReceivingCount(qualityIndexCmd.getEnterpriseId(), qualityIndexCmd.getCategoryUniqueCodeList());
        commodityStatisticsBo.setPurchasingAgentTotal(receivingCount);
        //使用总量
        List<Long> eidList = new ArrayList<>();
        eidList.add(qualityIndexCmd.getEnterpriseId());
        if (qualityIndexCmd.getClassType() == ClassTypeEnum.pe.getType()) {
            QualityIndexQueryCmd peGoodsCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
            Long count = operateCheckItemTaskService.queryGoodsCount(peGoodsCmd);
            commodityStatisticsBo.setTotal(count);
            //质控检验偏差批次数量
            DistortionBatchNumberParam param = new DistortionBatchNumberParam();
            param.setEnterpriseId(qualityIndexCmd.getEnterpriseId());
            param.setCategoryCodeList(qualityIndexCmd.getCategoryUniqueCodeList());
            commodityStatisticsBo.setDeviationBatchNumber(bigDataSleuthHandler.qualityDistortionBatchNumber(param));
        } else {
            List<IotQualityDeviceStatistical> iotQuality = bigDataSleuthHandler.queryDeviceStatistical(eidList, ClassTypeEnum.parse(qualityIndexCmd.getClassType()));
            if (!CollectionUtils.isEmpty(iotQuality)) {
                commodityStatisticsBo.setTotal(iotQuality.get(0).getOnlineDeviceNum());
            }
        }
        //质量问题次数
        CheckEventCmd checkEventCmd = new CheckEventCmd();
        checkEventCmd.setEnterpriseIds(eidList);
        checkEventCmd.setCategoryUniqueCodes(qualityIndexCmd.getCategoryUniqueCodeList());
        Integer eventTotal = checkEventHandler.selectEventCount(checkEventCmd);
        commodityStatisticsBo.setCheckEventTotal(eventTotal);

        //设置完检商品数量
        commodityStatisticsBo.setFinishedQualityTotal(sleuthCheckStatisticsService.queryCheckedCount(qualityIndexCmd.getEnterpriseId(), StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(qualityIndexCmd.getClassType()))));

        return commodityStatisticsBo;
    }


    @Override
    public QualityIndexDetailBo qualityIndexDetail(QualityIndexCmd qualityIndexCmd) {
        QualityIndexDetailBo qualityIndexDetailBo = new QualityIndexDetailBo();
        SupplierQualitySearchCmd supplierQualitySearchCmd = new SupplierQualitySearchCmd();
        supplierQualitySearchCmd.setClassType(qualityIndexCmd.getClassType());
        List<Long> eidList = new ArrayList<>();
        eidList.add(qualityIndexCmd.getEnterpriseId());
        supplierQualitySearchCmd.setEnterpriseIds(eidList);
        //获取企业下的所有聚合数据
        if (ClassTypeEnum.pe.getType() == qualityIndexCmd.getClassType()) {
            //获取这些企业下的所有聚合数据,如果品类为pe管时统计排除原料的质控项
            supplierQualitySearchCmd.setItemNameGroup(apolloConfigUtil.getYlStaticItemNames());
        }
        List<SupplierQualitySearchBo> supplierQualitySearchBos = itemStatisticsService.selectListByEnterpriseIds(supplierQualitySearchCmd);
        Map<Integer, List<SupplierQualitySearchBo>> enterpriseMap = supplierQualitySearchBos.stream().collect(Collectors.groupingBy(SupplierQualitySearchBo::getSceneType));
        if (qualityIndexCmd.getClassType() == ClassTypeEnum.pe.getType()) {
            //组装pe数据
            queryIndexDetailPeBo(qualityIndexDetailBo, qualityIndexCmd, enterpriseMap);
        }
        //生产质控
        List<SupplierQualitySearchBo> productList = enterpriseMap.get(SceneTypeEnum.FINISHED_PRODUCT.getCode());
        if (!CollectionUtils.isEmpty(productList)) {
            SupplierQualitySearchBo productBo = productList.get(0);
            qualityIndexDetailBo.setProductionQualityRate(getRate(productBo.getTrueNum(), productBo.getRawAllCount()));
        }
        //交付质控
        SampleStatisticsCmd sampleStatisticsCmd = new SampleStatisticsCmd();
        sampleStatisticsCmd.setCategoryUniqueCode(qualityIndexCmd.getCategoryUniqueCodeList());
        sampleStatisticsCmd.setEnterpriseIds(eidList);
        List<SampleStatisticsBo> sampleStatisticsBos = checkTaskHandler.sampleStatistics(sampleStatisticsCmd);
        if (!CollectionUtils.isEmpty(sampleStatisticsBos)) {
            SampleStatisticsBo sampleStatisticsBo = sampleStatisticsBos.get(0);
            qualityIndexDetailBo.setQualityPassRate(getRate(sampleStatisticsBo.getTrueNum(), sampleStatisticsBo.getTotalNum()));
        }
        return qualityIndexDetailBo;
    }


    @Override
    public List<qualityDetailQueryBo> qualityDetailQuery(SupplierQualityCmd supplierQualityCmd) {
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        if (CollectionUtils.isEmpty(categoryCodesByClassType)) {
            return new ArrayList<>();
        }
        //获取企业名称
        String entName = enterpriseHandler.getEntName(supplierQualityCmd.getEnterpriseId());
        List<qualityDetailQueryBo> qualityCategoryBos = new ArrayList<>();
        //获取类目信息
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(categoryCodesByClassType);
        Map<String, CategoryBaseBo> categoryBaseBoMap = categoryBaseBos.stream().collect(Collectors.toMap(CategoryBaseBo::getCategoryUniqueCode, Function.identity()));
        //查询异常项
        QualityIndexQueryCmd param = new QualityIndexQueryCmd();
        param.setCategoryUniqueCodeList(categoryCodesByClassType);
        List<Long> eIds = new ArrayList<>();
        eIds.add(supplierQualityCmd.getEnterpriseId());
        param.setEnterpriseIds(eIds);
        List<SleuthCheckItemStatistics> checkItemStatistics = itemStatisticsService.abnormalModuleQuery(param);
        //组装数据
        categoryCodesByClassType.stream().forEach(x -> {
            qualityDetailQueryBo qualityCategoryBo = new qualityDetailQueryBo();
            qualityCategoryBo.setCategoryName(categoryBaseBoMap.get(x).getCategoryName());
            qualityCategoryBo.setCategoryUniqueCode(x);
            qualityCategoryBo.setEnterpriseName(entName);
            if (!CollectionUtils.isEmpty(checkItemStatistics)) {
                qualityCategoryBo.setStatisticsTime(DateUtil.format(checkItemStatistics.get(0).getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
            }
            qualityCategoryBos.add(qualityCategoryBo);
        });
        return qualityCategoryBos;
    }

    @Override
    public List<QualityMonitoringBo> alarmMonitoringQuery(SupplierQualityCmd supplierQualityCmd) {
        List<QualityMonitoringBo> qualityMonitoringBos = new ArrayList<>();
        if (supplierQualityCmd.getClassType() == ClassTypeEnum.pe.getType()) {
            List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
            //原料合格率
            QualityMonitoringBo ycBo = rawRateBo(categoryCodesByClassType);
            qualityMonitoringBos.add(ycBo);
            //静液压合格率
            QualityMonitoringBo jyyBo = jyyRateBo(categoryCodesByClassType);
            qualityMonitoringBos.add(jyyBo);
            //中心仓质检合格率
            QualityMonitoringBo zjBo = checkRateBo(categoryCodesByClassType);
            qualityMonitoringBos.add(zjBo);
            //质量问题数
            QualityMonitoringBo eventBo = eventRateBo(categoryCodesByClassType);
            qualityMonitoringBos.add(eventBo);
        } else {
            //报警器
            qualityMonitoringBos = getQualityMonitoringBo(supplierQualityCmd);
        }
        return qualityMonitoringBos;
    }


    @Override
    public QualityAbnormalBo qualityAbnormalQuery(SupplierQualityCmd supplierQualityCmd) {
        QualityAbnormalBo qualityAbnormalBo = BeanMapperUtils.copyProperties(supplierQualityCmd, QualityAbnormalBo.class);

        qualityAbnormalBo.setEnterpriseName(enterpriseHandler.getEntName(supplierQualityCmd.getEnterpriseId()));
        //待处理异常和异常总量
        QualityIndexQueryCmd rawCmd = BeanMapperUtils.copyProperties(supplierQualityCmd, QualityIndexQueryCmd.class);
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        rawCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
        //过滤入库检异常数
        rawCmd.setSceneType(SceneTypeEnum.UNKNOWN.getCode());
        QualityIndexQueryBo qualityIndex = itemStatisticsService.selectQualityIndex(rawCmd);
        if (Objects.nonNull(qualityIndex)) {
            qualityAbnormalBo.setAllNumber(qualityIndex.getAllNumber());
            qualityAbnormalBo.setPendingNumber(qualityIndex.getPendingNumber());
            qualityAbnormalBo.setStatisticsTime(DateUtil.format(qualityIndex.getStatisticsTime(), DateUtils.FMT_DEFAULT_DATATIME));
        }
        //质控影响范围
        //批次
        BatchStatisticsCmd param = new BatchStatisticsCmd();
        param.setCategoryUniqueCodeList(categoryCodesByClassType);
        param.setEnterpriseId(supplierQualityCmd.getEnterpriseId());
        Long batchNumber = itemStatisticsService.selectBatchNumber(param);
        qualityAbnormalBo.setQualityControlBatch(batchNumber);
        //商品数
        QualityIndexQueryCmd cmd = new QualityIndexQueryCmd();
        cmd.setEnterpriseId(supplierQualityCmd.getEnterpriseId());
        cmd.setCategoryUniqueCodeList(categoryCodesByClassType);
        Long productCount = brainCheckItemTaskService.qualityAbnormalTotal(cmd);
        qualityAbnormalBo.setQualityControlGoods(productCount);
        //质量问题影响范围
        EntEventAffectCountBo entEventAffectCountBo = checkEventHandler.selectEntEventSummaryCount(supplierQualityCmd.getEnterpriseId(), categoryCodesByClassType);
        if (Objects.nonNull(entEventAffectCountBo)) {
            qualityAbnormalBo.setCheckEventBatch(entEventAffectCountBo.getBatchCount());
            qualityAbnormalBo.setCheckEventGoods(entEventAffectCountBo.getGoodsCount());
        }
        return qualityAbnormalBo;
    }

    @Override
    public List<AbnormalModuleBo> abnormalModuleQuery(SupplierQualityCmd supplierQualityCmd) {
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        //获取所有项下已处理和未处理的数据
        QualityIndexQueryCmd rawCmd = new QualityIndexQueryCmd();
        rawCmd.setEnterpriseId(supplierQualityCmd.getEnterpriseId());
        rawCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
        List<SleuthCheckItemStatistics> unStatistics = itemStatisticsService.abnormalModuleQuery(rawCmd);
        if (CollectionUtils.isEmpty(unStatistics)) {
            return new ArrayList<>();
        }
        Map<String, SleuthCheckItemStatistics> allMap = new HashMap<>();
        List<AbnormalModuleBo> unList = BeanMapperUtils.copyProperties(unStatistics, AbnormalModuleBo.class);
        if (!CollectionUtils.isEmpty(unStatistics)) {
            //如果未处理有数据
            allMap = unStatistics.stream().collect(Collectors.toMap(a -> a.getSceneType() + a.getItemName(), b -> b));
        }
        //获取质控项下所有的异常批次商品集合
        List<SleuthCheckItemStatistics> itemCategoryList = queryBatchAndGoodsCode(supplierQualityCmd, DisposeStateEnum.NOT_HANDLE.getCode(), categoryCodesByClassType);
        List<SleuthCheckItemStatistics> itemAllBatchList = queryBatchAndGoodsCode(supplierQualityCmd, null, categoryCodesByClassType);

        //组装数据
        Map<String, SleuthCheckItemStatistics> finalAllMap = allMap;
        unList.stream().forEach(x -> {
            x.setEnterpriseId(supplierQualityCmd.getEnterpriseId());
            x.setClassType(supplierQualityCmd.getClassType());
            //组装商品和批次信息
            assembleBatchGoodsList(x, itemCategoryList, itemAllBatchList);
            if (!finalAllMap.isEmpty()) {
                SleuthCheckItemStatistics statistics = finalAllMap.get(x.getSceneType() + x.getItemName());
                x.setPendingNumber(statistics.getFalseNum());
                x.setProcessedNumber(statistics.getTrueNum());
                x.setStatisticsTime(DateUtil.format(statistics.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
                x.setMaxCreateTime(DateUtil.format(statistics.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
            }
        });
        return unList;
    }

    @Override
    public InfluenceRangeBo influenceRangeQuery(InfluenceRangeCmd influenceRangeCmd) {
        InfluenceRangeBo influenceRangeBo = new InfluenceRangeBo();
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(influenceRangeCmd.getClassType()));
        //查询待处理的批次数量
        BatchStatisticsCmd param = BeanMapperUtils.copyProperties(influenceRangeCmd, BatchStatisticsCmd.class);
        param.setCategoryUniqueCodeList(categoryCodesByClassType);
        param.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
        Long batchNumber = itemStatisticsService.selectBatchNumber(param);
        influenceRangeBo.setBatchNumber(batchNumber);
        List<Pair<String, String>> categoryCodeAndBatchNoList = new ArrayList<>();
        List<AbnormalModuleCategoryBo> moduleCategoryVoList = influenceRangeCmd.getModuleCategoryVoList();
        if (CollectionUtils.isEmpty(moduleCategoryVoList)) {
            return null;
        }
        //组装一码追溯dubbo接口的入参
        moduleCategoryVoList.stream().forEach(x -> {
            Pair<String, String> pair = new Pair(x.getGoodsCode(), x.getBatchNo());
            categoryCodeAndBatchNoList.add(pair);
        });
        //质控商品异常数量
        long productCount = 0l;
        List<String> batchNoList = moduleCategoryVoList.stream().map(AbnormalModuleCategoryBo::getBatchNo).collect(Collectors.toList());
        if (influenceRangeCmd.getNodeScope() == PlanNodeSettingScopeEnum.ENN_CODE.getCode()) {
            //成品
            if (influenceRangeCmd.getSceneType() == SceneTypeEnum.FINISHED_PRODUCT.getCode()) {
                QualityIndexQueryCmd cmd = BeanMapperUtils.copyProperties(influenceRangeCmd, QualityIndexQueryCmd.class);
                cmd.setCategoryUniqueCodeList(categoryCodesByClassType);
                cmd.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
                cmd.setBatchList(batchNoList);

                productCount = brainCheckItemTaskService.qualityAbnormalTotal(cmd);
            }
            //半成品暂空
            //运营
            if (influenceRangeCmd.getSceneType() == SceneTypeEnum.OPERATION.getCode()) {
                QualityIndexQueryCmd peGoodsCmd = BeanMapperUtils.copyProperties(influenceRangeCmd, QualityIndexQueryCmd.class);
                peGoodsCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
                peGoodsCmd.setBatchList(batchNoList);

                productCount = operateCheckItemTaskService.queryGoodsCount(peGoodsCmd);
            }
        } else {
            //当质控项是批次时通过一码追溯获取影响商品数
            productCount = qualityTraceHandler.activationCodeSummationByBatch(influenceRangeCmd.getEnterpriseId(), categoryCodeAndBatchNoList);
        }
        //获取采购收货数量和收货方
        influenceRangeBo.setGoodsNumber(productCount);
        Pair<BigDecimal, String> receivingCountByBatch = performanceDeliveryHandler.getReceivingCountByBatch(influenceRangeCmd.getEnterpriseId(), categoryCodeAndBatchNoList);
        influenceRangeBo.setPurchaseNumber(receivingCountByBatch.getKey());
        influenceRangeBo.setReceivingParty(receivingCountByBatch.getValue());

        return influenceRangeBo;
    }

    @Override
    public List<ClassifyQueryBo> classifyQuery(Long enterpriseId) {
        //查询企业下所有的管理分类
        List<SleuthCheckItemStatistics> rawStatistics = itemStatisticsService.classifyQuery(enterpriseId);
        if (CollectionUtils.isEmpty(rawStatistics)) {
            return new ArrayList<>();
        }
        List<ClassifyQueryBo> classifyQueryBos = new ArrayList<>();
        rawStatistics.stream().forEach(x -> {
            ClassifyQueryBo classifyQueryBo = new ClassifyQueryBo();
            classifyQueryBo.setCode(x.getClassType());
            classifyQueryBo.setName(ClassTypeEnum.parse(x.getClassType()).getDesc());
            classifyQueryBo.setStatisticsTime(x.getStatisticsTime());
            classifyQueryBo.setCategoryUniqueCodes(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(x.getClassType())));
            classifyQueryBos.add(classifyQueryBo);
        });
        return classifyQueryBos;
    }

    @Override
    public List<ScreenSearchBo> queryScreenSearch(Integer classType) {
        return sleuthCheckItemStatisticsService.queryScreenSearch(classType);
    }

    @Override
    public Date getMaxCheckTimeByItemName(Long enterpriseId, String batchNo, String itemName) {

        return brainCheckItemTaskService.getMaxCheckTimeByItemName(enterpriseId, batchNo, itemName);
    }

    @Override
    public void processBugDeCrease() {

        List<SleuthCheckItemStatistics> exitList = itemStatisticsService.findBugDeCrease();

        List<SleuthCheckItemStatistics> uplist = Lists.newArrayList();

        for (SleuthCheckItemStatistics statistics : exitList) {

            SleuthCheckItemStatistics param = new SleuthCheckItemStatistics();
            param.setStatisticsTime(statistics.getStatisticsTime());
            param.setItemName(statistics.getItemName());
            param.setEnterpriseId(statistics.getEnterpriseId());
            param.setCategoryUniqueCode(statistics.getCategoryUniqueCode());
            param.setBatchNo(statistics.getBatchNo());
            param.setGoodsCode(statistics.getGoodsCode());
            param.setSceneType(statistics.getSceneType());
            param.setDeleteFlag(YesOrNo._0.getCode());
            List<SleuthCheckItemStatistics> hasStatisList = itemStatisticsService.selectList(param);


            long noDisNum = hasStatisList.stream().filter(it -> (it.getDisposeStatus() == 2)).mapToLong(it -> it.getFalseNum()).sum();

            List<SleuthCheckItemStatistics> collect = hasStatisList.stream().filter(it -> it.getDisposeStatus() == 1).collect(Collectors.toList());


            if (noDisNum > 0) {
                statistics.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
            } else {
                if (collect.size() > 0) {
                    SleuthCheckItemStatistics statistics1 = collect.get(collect.size() - 1);
                    statistics.setDisposeStatus(DisposeStateEnum.HANDLED.getCode());
                    statistics.setDisposeResultType(statistics1.getDisposeResultType());
                    statistics.setDisposeInfoId(statistics1.getDisposeInfoId());
                    statistics.setDisposeResult(statistics1.getDisposeResult());
                } else {
                    continue;
                }
            }
            uplist.add(statistics);
        }
        if (!uplist.isEmpty()) {
            itemStatisticsService.updateList(uplist);
        }

    }

    @Override
    public PagedResultVo<DistortionSearchBo> deviationSearch(DeviationSearchCmd deviationSearchCmd) {
        //查询列表
        DistortionSupervisionParam distortionSupervisionParam = BeanMapperUtils.copyProperties(deviationSearchCmd, DistortionSupervisionParam.class);
        distortionSupervisionParam.setCategoryCodeList(deviationSearchCmd.getCategoryCodeList());
        PagedResultVo<DistortionSupervisionVo> supervisionVoPagedResultVo = bigDataSleuthHandler.distortionSupervisionSearch(distortionSupervisionParam);
        if (CollectionUtils.isEmpty(supervisionVoPagedResultVo.getRecords())) {
            return PageConverter.pagedResult(deviationSearchCmd.getPageNum(), deviationSearchCmd.getPageSize());
        }
        //获取赋码数量
        Map<String, Integer> traceCodeNumber = getTraceSum(deviationSearchCmd.getEnterpriseId(), deviationSearchCmd.getCategoryCodeList());

        //组装数据
        List<DistortionSearchBo> distortionSearchBos = BeanMapperUtils.copyProperties(supervisionVoPagedResultVo.getRecords(), DistortionSearchBo.class);
        Map<String, Integer> finalTraceCodeNumber = traceCodeNumber;
        distortionSearchBos.forEach(x -> {
            x.setTraceCodeNum(finalTraceCodeNumber.get(x.getGoodsCode()));
        });
        return PageConverter.pagedResult(distortionSearchBos, supervisionVoPagedResultVo.getTotal(), supervisionVoPagedResultVo.getPageNum(), supervisionVoPagedResultVo.getPageSize());
    }

    @Override
    public List<String> batchQuery(BatchQueryCmd batchQueryCmd) {
        List<String> batchList = bigDataSleuthHandler.queryBatchList(batchQueryCmd);
        return batchList;
    }

    @Override
    public InspectionDataDetailBo inspectionDataDetail(InspectionDataDetailCmd inspectionDataDetailCmd) {
        InspectionDataDetailParam inspectionDataDetailParam = BeanMapperUtils.copyProperties(inspectionDataDetailCmd, InspectionDataDetailParam.class);
        //获取折线图数据
        InspectionDataDetailVo inspectionDataDetailVo = bigDataSleuthHandler.queryInspectionDataDetail(inspectionDataDetailParam);

        InspectionDataDetailBo inspectionDataDetailBo = BeanMapperUtils.copyProperties(inspectionDataDetailVo, InspectionDataDetailBo.class);
        //查询最大上限和最小上限
        getMaxMinValue(inspectionDataDetailBo, inspectionDataDetailCmd, inspectionDataDetailVo);

        return inspectionDataDetailBo;
    }

    /**
     * 获取质控上限和质控下限
     *
     * @param inspectionDataDetailBo
     * @param inspectionDataDetailCmd
     * @param inspectionDataDetailVo
     */
    private void getMaxMinValue(InspectionDataDetailBo inspectionDataDetailBo, InspectionDataDetailCmd inspectionDataDetailCmd, InspectionDataDetailVo inspectionDataDetailVo) {
        //查询最大上限和最小上限
        BrainCheckItemTask param = BeanMapperUtils.copyProperties(inspectionDataDetailCmd, BrainCheckItemTask.class);
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setMessageUuid(inspectionDataDetailVo.getUuid());
        //查询任务
        List<BrainCheckItemTask> brainCheckItemTask = brainCheckItemTaskService.selectList(param);
        if (CollectionUtils.isEmpty(brainCheckItemTask)) {
            return;
        }//过滤出壁厚或者平均外径的任务
        List<BrainCheckItemTask> taskList = new ArrayList<>();
        if (inspectionDataDetailCmd.getMeasureItemType() == MeasureItemTypeEnum.WALL_THICKNESS.getCode()) {
            taskList = brainCheckItemTask.stream().filter(a -> a.getItemName().contains(MeasureItemTypeEnum.WALL_THICKNESS.getDesc())).collect(Collectors.toList());
        } else {
            taskList = brainCheckItemTask.stream().filter(a -> a.getItemName().contains(MeasureItemTypeEnum.MEAN_OUTSIDE_DIAMETER.getDesc())).collect(Collectors.toList());
        }
        if (CollectionUtils.isEmpty(taskList)) {
            return;
        }
        BrainCheckItemTask checkItemTask = taskList.get(0);
        BrainCheckItemTaskDetail taskDetail = new BrainCheckItemTaskDetail();
        taskDetail.setDeleteFlag(YesOrNo._0.getCode());
        taskDetail.setItemTaskId(checkItemTask.getItemTaskId());
        //根据任务查询详情并获取所有的标准
        List<BrainCheckItemTaskDetail> brainCheckItemTaskDetails = checkItemTaskDetailService.selectList(taskDetail);
        List<BigDecimal> maxValue = new ArrayList<>();
        List<BigDecimal> minValue = new ArrayList<>();
        //序列化对象获取所有的最大值最小值并得到最终的最大值最小值
        brainCheckItemTaskDetails.forEach(x -> {
            ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(x.getRuleConfig(), ProjectItemRuleConfig.class);
            StandardItemSetting setting = projectItemRuleConfig.getStandardItemSetting();
            if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                if (Objects.nonNull(standardRationSetting) && Objects.nonNull(standardRationSetting.getSetting())) {
                    if (null != standardRationSetting.getSetting().getMax()) {
                        maxValue.add(standardRationSetting.getSetting().getMax());
                    }
                    if (null != standardRationSetting.getSetting().getMin()) {
                        minValue.add(standardRationSetting.getSetting().getMin());
                    }
                }
            }
            if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                if (Objects.nonNull(attrSetRationSetting) && !CollectionUtils.isEmpty(attrSetRationSetting.getRationRuleSetting())) {
                    if (null != attrSetRationSetting.getRationRuleSetting().get(0).getSetting().getMax()) {
                        maxValue.add(attrSetRationSetting.getRationRuleSetting().get(0).getSetting().getMax());
                    }
                    if (null != attrSetRationSetting.getRationRuleSetting().get(0).getSetting().getMin()) {
                        minValue.add(attrSetRationSetting.getRationRuleSetting().get(0).getSetting().getMin());
                    }
                }
            }
        });
        //质控上限和下限赋值
        if (!CollectionUtils.isEmpty(maxValue)) {
            BigDecimal maxDecimal = maxValue.stream().filter(Objects::nonNull).max(BigDecimal::compareTo).orElse(new BigDecimal(0));
            inspectionDataDetailBo.setMaxProd(maxDecimal.doubleValue());
        }
        if (!CollectionUtils.isEmpty(minValue)) {
            BigDecimal minDecimal = minValue.stream().filter(Objects::nonNull).min(BigDecimal::compareTo).orElse(new BigDecimal(0));
            inspectionDataDetailBo.setMinProd(minDecimal.doubleValue());
        }

    }

    /**
     * pe管数据查询
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityIndexBo getPeVo(QualityIndexQueryCmd rawCmd) {
        QualityIndexQueryBo qualityIndex = itemStatisticsService.selectQualityIndex(rawCmd);
        QualityIndexBo qualityIndexBo = BeanMapperUtils.copyProperties(qualityIndex, QualityIndexBo.class);
        if (Objects.nonNull(qualityIndexBo)) {
            qualityIndexBo.setRate(getRate(qualityIndexBo.getFrequency(), qualityIndexBo.getRunningTotal()));
            qualityIndexBo.setAllNumber(qualityIndexBo.getAllNumber() == 0 ? null : qualityIndexBo.getAllNumber());
            qualityIndexBo.setPendingNumber(qualityIndexBo.getAllNumber() == null ? null : qualityIndexBo.getPendingNumber());
        } else {
            qualityIndexBo = new QualityIndexBo();
        }
        return qualityIndexBo;
    }

    /**
     * 质量指标-报警器 组装数据公共方法
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityIndexBo getQualityIndexVo(List<String> itemNameByGroup, String desc, QualityIndexCmd qualityIndexCmd, IotQualityDeviceStatistical iotResultDto) {
        QualityIndexQueryCmd qualityIndexQueryCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
        qualityIndexQueryCmd.setItemNameByGroup(itemNameByGroup);
        //全部数量
        if (desc == qualityIndexViewEnum.other.getDesc()) {
            qualityIndexQueryCmd.setStatus(qualityIndexViewEnum.other.getCode());
            qualityIndexQueryCmd.setSceneType(SceneTypeEnum.UNKNOWN.getCode());
        }
        QualityIndexQueryBo qualityIndex = itemStatisticsService.selectQualityIndex(qualityIndexQueryCmd);
        QualityIndexBo qualityIndexBo = new QualityIndexBo();
        if (Objects.nonNull(iotResultDto)) {
            //根据传入 的类型分别赋值
            if (desc.equals(qualityIndexViewEnum.wb.getDesc())) {
                qualityIndexBo.setRate(getRate(iotResultDto.getFalseAlarmNum(), iotResultDto.getOnlineDeviceNum()));
                qualityIndexBo.setFrequency(iotResultDto.getFalseAlarmNum());
            }
            if (desc.equals(qualityIndexViewEnum.lb.getDesc())) {
                qualityIndexBo.setRate(getRate(iotResultDto.getLeakageAlarmNum(), iotResultDto.getOnlineDeviceNum()));
                qualityIndexBo.setFrequency(iotResultDto.getLeakageAlarmNum());
            }
            if (desc.equals(qualityIndexViewEnum.dx.getDesc())) {
                qualityIndexBo.setRate(getRate(iotResultDto.getOffStreamDeviceNum(), iotResultDto.getOnlineDeviceNum()));
                qualityIndexBo.setFrequency(iotResultDto.getOffStreamDeviceNum());
            }
            qualityIndexBo.setRunningTotal(iotResultDto.getOnlineDeviceNum());
        }
        if (Objects.nonNull(qualityIndex)) {
            qualityIndexBo.setPendingNumber(qualityIndex.getPendingNumber());
            qualityIndexBo.setAllNumber(qualityIndex.getAllNumber());
        }
        //其他
        if (!qualityIndexViewEnum.other.getDesc().equals(desc)) {
            qualityIndexBo.setItemNameList(itemNameByGroup);
        } else {
            QualityIndexQueryCmd otherParam = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
            otherParam.setStatus(qualityIndexViewEnum.other.getCode());
            otherParam.setItemNameByGroup(itemNameByGroup);
            otherParam.setCategoryUniqueCodeList(qualityIndexCmd.getCategoryUniqueCodeList());
            List<String> itemNames = queryOtherItemsName(otherParam);
            qualityIndexBo.setItemNameList(itemNames);
        }
        return qualityIndexBo;
    }

    /**
     * 供应商质量监督组装数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private SupplierQualityBo getSupplierQualityBo(SleuthCheckItemStatistics x, List<SupplierQualitySearchBo> supplierQualityList, Integer classType, List<CheckEventEntBo> checkEventEntBos) {
        SupplierQualityBo supplierQualityBo = new SupplierQualityBo();
        supplierQualityBo.setEnterpriseId(x.getEnterpriseId());
        supplierQualityBo.setEnterpriseName(x.getEnterpriseName());
        if (CollectionUtils.isEmpty(supplierQualityList)) {
            return supplierQualityBo;
        }
        Map<Integer, List<SupplierQualitySearchBo>> dataMap = supplierQualityList.stream().collect(Collectors.groupingBy(SupplierQualitySearchBo::getSceneType));
        //pe管施工质控(运营)
        List<SupplierQualitySearchBo> operationList = dataMap.get(SceneTypeEnum.OPERATION.getCode());
        if (!CollectionUtils.isEmpty(operationList)) {
            SupplierQualitySearchBo operationBo = operationList.get(0);
            supplierQualityBo.setWeldPassRate(getRate(operationBo.getTrueNum(), operationBo.getRawAllCount()));
            supplierQualityBo.setWeldPendingNumber(operationBo.getFalseNum());
            supplierQualityBo.setWeldNumber(operationBo.getTotalNum());
        }
        //生产质控
        List<SupplierQualitySearchBo> productList = dataMap.get(SceneTypeEnum.FINISHED_PRODUCT.getCode());
        if (!CollectionUtils.isEmpty(productList)) {
            SupplierQualitySearchBo productBo = productList.get(0);
            supplierQualityBo.setProductionQualityRate(getRate(productBo.getTrueNum(), productBo.getRawAllCount()));
            supplierQualityBo.setProductionPendingNumber(productBo.getFalseNum());
            supplierQualityBo.setProductionQualityNumber(productBo.getTotalNum());
        }

        if (!CollectionUtils.isEmpty(checkEventEntBos)) {
            Map<Long, Integer> eventMap = checkEventEntBos.stream().collect(Collectors.toMap(a -> a.getEnterpriseId(), b -> b.getEventCount()));
            supplierQualityBo.setQualityProblemNumber(eventMap.get(x.getEnterpriseId()) == null ? 0 : eventMap.get(x.getEnterpriseId()));
        } else {
            supplierQualityBo.setQualityProblemNumber(0);
        }
        return supplierQualityBo;
    }

    /**
     * 报警器数据组合
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private List<QualityMonitoringBo> getQualityMonitoringBo(SupplierQualityCmd supplierQualityCmd) {
        List<QualityMonitoringBo> qualityMonitoringBos = new ArrayList<>();
        //在线运行
        IotQualityStatistical onLineStatistical = bigDataSleuthHandler.countStatistical(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        //全链质控
        IotQualityStatistical iotQualityStatistical = bigDataSleuthHandler.countDeviceStatistical(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        if (Objects.isNull(onLineStatistical)) {
            onLineStatistical = new IotQualityStatistical();
        }
        if (Objects.isNull(iotQualityStatistical)) {
            iotQualityStatistical = new IotQualityStatistical();
        }
        //误报率
        QualityMonitoringBo wbBo = new QualityMonitoringBo(qualityIndexViewEnum.wb.getCode(), getRate(onLineStatistical.getFalseAlarmNum(), onLineStatistical.getOnlineDeviceNum()), getRate(iotQualityStatistical.getFalseAlarmNum(), iotQualityStatistical.getOnlineDeviceNum()),
                onLineStatistical.getFalseAlarmNum(), onLineStatistical.getOnlineDeviceNum(), iotQualityStatistical.getFalseAlarmNum(), iotQualityStatistical.getOnlineDeviceNum());
        qualityMonitoringBos.add(wbBo);
        //漏报率
        QualityMonitoringBo lbBo = new QualityMonitoringBo(qualityIndexViewEnum.lb.getCode(), getRate(onLineStatistical.getLeakageAlarmNum(), onLineStatistical.getOnlineDeviceNum()), getRate(iotQualityStatistical.getLeakageAlarmNum(), iotQualityStatistical.getOnlineDeviceNum()),
                onLineStatistical.getLeakageAlarmNum(), onLineStatistical.getOnlineDeviceNum(), iotQualityStatistical.getLeakageAlarmNum(), iotQualityStatistical.getOnlineDeviceNum());
        qualityMonitoringBos.add(lbBo);
        //掉线率
        QualityMonitoringBo dxBo = new QualityMonitoringBo(qualityIndexViewEnum.dx.getCode(), getRate(onLineStatistical.getOffStreamDeviceNum(), onLineStatistical.getOnlineDeviceNum()), getRate(iotQualityStatistical.getOffStreamDeviceNum(), iotQualityStatistical.getOnlineDeviceNum()),
                onLineStatistical.getOffStreamDeviceNum(), onLineStatistical.getOnlineDeviceNum(), iotQualityStatistical.getOffStreamDeviceNum(), iotQualityStatistical.getOnlineDeviceNum());
        qualityMonitoringBos.add(dxBo);
        //质量问题率
        CheckEventCmd checkEventCmd = new CheckEventCmd();
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(supplierQualityCmd.getClassType()));
        checkEventCmd.setCategoryUniqueCodes(categoryCodesByClassType);
        Integer eventCount = checkEventHandler.selectEventCount(checkEventCmd);
        Long checkEventCount = eventCount == null ? null : eventCount.longValue();
        QualityMonitoringBo eventBo = new QualityMonitoringBo(3, getRate(checkEventCount, onLineStatistical.getOnlineDeviceNum()), getRate(0l, iotQualityStatistical.getOnlineDeviceNum()),
                checkEventCount, onLineStatistical.getOnlineDeviceNum(), 0l, iotQualityStatistical.getOnlineDeviceNum());
        qualityMonitoringBos.add(eventBo);
        return qualityMonitoringBos;
    }

    /**
     * 计算率
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private String getRate(Long numerator, Long denominator) {
        if ((numerator == null || numerator == 0l) && denominator != null && denominator != 0l) {
            return 0 + "%";
        }
        if (denominator == null || denominator == 0l) {
            return null;
        }
        if (numerator != null && numerator != 0l && denominator != null && denominator != 0l) {
            DecimalFormat df = new DecimalFormat("0.00");
            df.setRoundingMode(RoundingMode.DOWN);
            double rate = Double.valueOf(numerator) / Double.valueOf(denominator) * 100;
            return df.format(rate) + "%";
        }
        return null;
    }

    /**
     * 中心仓质检数据组装
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityIndexBo getCheckBo(QualityIndexCmd qualityIndexCmd, List<String> checkGroup, QualityIndexQueryCmd checkCmd) {
        QualityIndexBo zxcBo = new QualityIndexBo();
        SampleStatisticsCmd sampleStatisticsCmd = new SampleStatisticsCmd();
        sampleStatisticsCmd.setCategoryUniqueCode(qualityIndexCmd.getCategoryUniqueCodeList());
        List<Long> eIds = new ArrayList<>();
        eIds.add(qualityIndexCmd.getEnterpriseId());
        sampleStatisticsCmd.setEnterpriseIds(eIds);
        List<SampleStatisticsBo> sampleStatisticsBos = checkTaskHandler.sampleStatistics(sampleStatisticsCmd);
        if (!CollectionUtils.isEmpty(sampleStatisticsBos)) {
            SampleStatisticsBo sampleStatisticsBo = sampleStatisticsBos.get(0);
            zxcBo.setRate(getRate(sampleStatisticsBo.getTrueNum(), sampleStatisticsBo.getTotalNum()));
            zxcBo.setRunningTotal(sampleStatisticsBo.getTotalNum());
            zxcBo.setFrequency(sampleStatisticsBo.getTrueNum());
        }
        checkCmd.setItemNameByGroup(checkGroup);
        checkCmd.setEnterpriseIds(eIds);
        List<QualityIndexBo> peCheckStatisticsListVo = getPeStatisticsListVo(checkCmd);
        if (!CollectionUtils.isEmpty(peCheckStatisticsListVo)) {
            zxcBo.setAllNumber(peCheckStatisticsListVo.get(0).getAllNumber());
            zxcBo.setPendingNumber(peCheckStatisticsListVo.get(0).getPendingNumber());
        }
        zxcBo.setType(qualityIndexViewEnum.zxc.getCode());
        zxcBo.setItemNameList(checkGroup);
        return zxcBo;
    }

    /**
     * 其他质量控制组装数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityIndexBo getPeOtherBo(QualityIndexCmd qualityIndexCmd, List<String> allItemList) {
        QualityIndexQueryCmd otherCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
        otherCmd.setStatus(qualityIndexViewEnum.other.getCode());
        otherCmd.setItemNameByGroup(allItemList);
        otherCmd.setSceneType(SceneTypeEnum.UNKNOWN.getCode());
        QualityIndexBo otherBo = getPeVo(otherCmd);
        otherBo.setType(qualityIndexViewEnum.other.getCode());
        QualityIndexQueryCmd otherParam = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
        otherParam.setStatus(qualityIndexViewEnum.other.getCode());
        otherParam.setItemNameByGroup(allItemList);
        otherParam.setCategoryUniqueCodeList(qualityIndexCmd.getCategoryUniqueCodeList());
        List<String> itemNames = queryOtherItemsName(otherParam);
        otherBo.setItemNameList(itemNames);

        return otherBo;
    }


    /**
     * pe管数据统计(静液压和原料)
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private List<QualityIndexBo> getPeStatisticsListVo(QualityIndexQueryCmd rawCmd) {
        List<QualityIndexQueryBo> qualityIndex = itemStatisticsService.selectPeStatisticsListVo(rawCmd);
        List<QualityIndexBo> qualityIndexBo = BeanMapperUtils.copyProperties(qualityIndex, QualityIndexBo.class);
        if (Objects.nonNull(qualityIndexBo)) {
            qualityIndexBo.stream().forEach(x -> {
                x.setRate(getRate(x.getFrequency(), x.getRunningTotal()));

            });
        }
        return qualityIndexBo;
    }

    /**
     * 获取交付质控数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private Map<Long, SampleStatisticsBo> CheckAssemblyData(SupplierQualityCmd supplierQualityCmd, List<Long> enterpriseIds, List<String> categoryCodesByClassType) {
        SampleStatisticsCmd sampleStatisticsCmd = BeanMapperUtils.copyProperties(supplierQualityCmd, SampleStatisticsCmd.class);
        sampleStatisticsCmd.setCategoryUniqueCode(categoryCodesByClassType);
        sampleStatisticsCmd.setEnterpriseIds(enterpriseIds);
        List<SampleStatisticsBo> sampleStatisticsBos = checkTaskHandler.sampleStatistics(sampleStatisticsCmd);
        Map<Long, SampleStatisticsBo> checkMap = new HashMap<>();
        if (!CollectionUtils.isEmpty(sampleStatisticsBos)) {
            checkMap = sampleStatisticsBos.stream().collect(Collectors.toMap(a -> a.getEnterpriseId(), a -> a));
        }
        return checkMap;
    }

    /**
     * 报警器 漏报率、
     *
     * @param finalIotMap
     * @param enterpriseId
     * @return
     */
    private void operationEffect(Map<Long, IotQualityDeviceStatistical> finalIotMap, Long enterpriseId, SupplierQualityBo supplierQualityBo) {
        if (!finalIotMap.isEmpty()) {
            IotQualityDeviceStatistical iotQualityDeviceStatistical = finalIotMap.get(enterpriseId);
            if (Objects.nonNull(iotQualityDeviceStatistical)) {
                String falerRate = getRate(iotQualityDeviceStatistical.getFalseAlarmNum(), iotQualityDeviceStatistical.getOnlineDeviceNum());
                supplierQualityBo.setFalseAlarmRate(falerRate);
                String dropRate = getRate(iotQualityDeviceStatistical.getOffStreamDeviceNum(), iotQualityDeviceStatistical.getOnlineDeviceNum());
                supplierQualityBo.setDropOutRate(dropRate);
                String missRate = getRate(iotQualityDeviceStatistical.getLeakageAlarmNum(), iotQualityDeviceStatistical.getOnlineDeviceNum());
                supplierQualityBo.setMissingReportRate(missRate);
            }
        }
    }

    /**
     * 质量指标的原材料数据组装
     *
     * @param rawCmd
     * @return
     */
    private QualityIndexBo rawQualityIndex(QualityIndexQueryCmd rawCmd) {
        List<String> ylItemNameGroup = apolloConfigUtil.getYlItemNameGroup();

        rawCmd.setItemNameByGroup(ylItemNameGroup);
        QualityIndexBo rawBo = getPeVo(rawCmd);
        rawBo.setType(qualityIndexViewEnum.YL.getCode());
        rawBo.setItemNameList(ylItemNameGroup);
        rawCmd.setItemNameByGroup(apolloConfigUtil.getYlStaticItemNames());
        List<Long> eIds = new ArrayList<>();
        eIds.add(rawCmd.getEnterpriseId());
        rawCmd.setEnterpriseIds(eIds);
        List<QualityIndexBo> peYlStatisticsListVo = getPeStatisticsListVo(rawCmd);
        if (!CollectionUtils.isEmpty(peYlStatisticsListVo)) {
            QualityIndexBo qualityIndexBo = peYlStatisticsListVo.get(0);
            rawBo.setRate(qualityIndexBo.getRate());
            rawBo.setFrequency(qualityIndexBo.getFrequency());
            rawBo.setRunningTotal(qualityIndexBo.getRunningTotal());
        }
        return rawBo;
    }

    /**
     * 获取其他项名称集合
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private List<String> queryOtherItemsName(QualityIndexQueryCmd otherParam) {
        List<SleuthCheckItemStatistics> otherItems = itemStatisticsService.queryItemNames(otherParam);
        List<String> itemNames = new ArrayList<>();
        if (!CollectionUtils.isEmpty(otherItems)) {
            itemNames = otherItems.stream().distinct().map(SleuthCheckItemStatistics::getItemName).collect(Collectors.toList());
        }
        return itemNames;
    }

    /**
     * 质量监控原材料组装数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityMonitoringBo rawRateBo(List<String> categoryCodesByClassType) {
        QualityIndexQueryCmd rawCmd = new QualityIndexQueryCmd();
        rawCmd.setSceneType(SceneTypeEnum.FINISHED_PRODUCT.getCode());
        rawCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
        rawCmd.setItemNameGroup(apolloConfigUtil.getYlStaticItemNames());
        SleuthCheckItemStatistics ycItems = itemStatisticsService.queryCountGroupByScene(rawCmd);
        if (Objects.isNull(ycItems)) {
            ycItems = new SleuthCheckItemStatistics();
        }
        String rate = getRate(ycItems.getTrueNum(), ycItems.getTotalNum());
        QualityMonitoringBo ycBo = new QualityMonitoringBo(qualityIndexViewEnum.YL.getCode(), null, rate, null, null, ycItems.getTrueNum(), ycItems.getTotalNum());
        return ycBo;
    }


    /**
     * 质量监控静液压组装数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityMonitoringBo jyyRateBo(List<String> categoryCodesByClassType) {
        QualityIndexQueryCmd jyCmd = new QualityIndexQueryCmd();
        jyCmd.setItemNameGroup(apolloConfigUtil.getJjyStaticItemNames());
        jyCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
        log.info("jyyRateBo，入参:{}", JSON.toJSONString(jyCmd));
        SleuthCheckItemStatistics jyItems = itemStatisticsService.queryCountGroupByScene(jyCmd);
        if (Objects.isNull(jyItems)) {
            jyItems = new SleuthCheckItemStatistics();
        }
        String jyRate = getRate(jyItems.getTrueNum(), jyItems.getTotalNum());
        QualityMonitoringBo jyBo = new QualityMonitoringBo(qualityIndexViewEnum.JY.getCode(), null, jyRate, null, null, jyItems.getTrueNum(), jyItems.getTotalNum());
        return jyBo;
    }

    /**
     * 质量监控质检组装数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityMonitoringBo checkRateBo(List<String> categoryCodesByClassType) {
        SampleStatisticsCmd sampleStatisticsCmd = new SampleStatisticsCmd();
        sampleStatisticsCmd.setCategoryUniqueCode(categoryCodesByClassType);
        List<SampleStatisticsBo> sampleStatisticsBos = checkTaskHandler.sampleStatistics(sampleStatisticsCmd);
        if (!CollectionUtils.isEmpty(sampleStatisticsBos)) {
            SampleStatisticsBo sampleStatisticsBo = sampleStatisticsBos.get(0);
            String zjRate = getRate(sampleStatisticsBo.getTrueNum(), sampleStatisticsBo.getTotalNum());
            QualityMonitoringBo zjBo = new QualityMonitoringBo(qualityIndexViewEnum.zxc.getCode(), zjRate, null, sampleStatisticsBo.getTrueNum(), sampleStatisticsBo.getTotalNum(), null, null);
            return zjBo;
        }
        return null;
    }

    /**
     * 质量监控质量数组装数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private QualityMonitoringBo eventRateBo(List<String> categoryCodesByClassType) {
        CheckEventCmd checkEventCmd = new CheckEventCmd();
        checkEventCmd.setCategoryUniqueCodes(categoryCodesByClassType);
        Integer eventCount = checkEventHandler.selectEventCount(checkEventCmd);
        String count = eventCount == null ? null : String.valueOf(eventCount);
        QualityMonitoringBo eventBo = new QualityMonitoringBo(qualityIndexViewEnum.QUALITY_PROBLEM.getCode(), count, "0", null, null, null, null);
        return eventBo;
    }


    /**
     * 成品和运营质量异常总数
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private Long queryAbnormalCount(QualityIndexCmd qualityIndexCmd) {
        QualityIndexQueryCmd param = new QualityIndexQueryCmd();
        param.setEnterpriseId(qualityIndexCmd.getEnterpriseId());
        param.setCategoryUniqueCodeList(qualityIndexCmd.getCategoryUniqueCodeList());
        Long productCount = brainCheckItemTaskService.qualityAbnormalTotal(param);
        QualityIndexQueryCmd queryCmd = BeanMapperUtils.copyProperties(param, QualityIndexQueryCmd.class);
        queryCmd.setResultCode(ItemResultCodeEnum.UNQUALIFIED.getCode());
        Long noPassCount = operateCheckItemTaskService.queryGoodsCount(queryCmd);
        BigDecimal abnormalCount = new BigDecimal(productCount).add(new BigDecimal(noPassCount));
        return abnormalCount == null ? null : abnormalCount.longValue();
    }

    /**
     * 质量指标pe管
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private List<QualityIndexBo> qualityIndexPeQuery(QualityIndexCmd qualityIndexCmd) {
        List<QualityIndexBo> qualityIndexBos = new ArrayList<>();
        //原料合格率
        List<String> allItemList = new ArrayList<>();
        QualityIndexQueryCmd rawCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
        QualityIndexBo rawBo = rawQualityIndex(rawCmd);
        List<String> ylItemNameGroup = apolloConfigUtil.getYlItemNameGroup();
        allItemList.addAll(ylItemNameGroup);
        qualityIndexBos.add(rawBo);
        //静液压合格率
        QualityIndexQueryCmd hydrostaticCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
        List<String> jyyItemNameGroup = apolloConfigUtil.getJyyItemNameGroup();
        hydrostaticCmd.setItemNameByGroup(jyyItemNameGroup);
        QualityIndexBo hydrostaticBo = getPeVo(hydrostaticCmd);
        hydrostaticBo.setType(qualityIndexViewEnum.JY.getCode());
        hydrostaticBo.setItemNameList(jyyItemNameGroup);
        rawCmd.setItemNameByGroup(apolloConfigUtil.getJjyStaticItemNames());
        List<QualityIndexBo> peJyyStatisticsListVo = getPeStatisticsListVo(rawCmd);
        if (!CollectionUtils.isEmpty(peJyyStatisticsListVo)) {
            hydrostaticBo.setRate(peJyyStatisticsListVo.get(0).getRate());
            hydrostaticBo.setFrequency(peJyyStatisticsListVo.get(0).getFrequency());
            hydrostaticBo.setRunningTotal(peJyyStatisticsListVo.get(0).getRunningTotal());
        }
        allItemList.addAll(jyyItemNameGroup);
        qualityIndexBos.add(hydrostaticBo);
        //中心仓质检
        List<String> checkGroup = StringUtil.getItemNameByGroup(ClassTypeEnum.parse(qualityIndexCmd.getClassType()), ItemGroupEnum.parse(ItemGroupEnum.zxc.getDesc()));
        QualityIndexQueryCmd checkCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);

        QualityIndexBo zxcBo = getCheckBo(qualityIndexCmd, checkGroup, checkCmd);
        allItemList.addAll(checkGroup);
        qualityIndexBos.add(zxcBo);
        //其他质量控制项
        QualityIndexBo otherBo = getPeOtherBo(qualityIndexCmd, allItemList);
        qualityIndexBos.add(otherBo);
        return qualityIndexBos;
    }

    private List<QualityIndexBo> qualityIndexAlarmQuery(QualityIndexCmd qualityIndexCmd) {
        List<QualityIndexBo> qualityIndexBos = new ArrayList<>();
        //调用大数据接口获取数据
        List<Long> eidList = new ArrayList<>();
        eidList.add(qualityIndexCmd.getEnterpriseId());
        List<IotQualityDeviceStatistical> iotQualityDeviceStatisticals = bigDataSleuthHandler.queryDeviceStatistical(eidList, ClassTypeEnum.parse(qualityIndexCmd.getClassType()));
        IotQualityDeviceStatistical iotResultDto = null;
        if (!CollectionUtils.isEmpty(iotQualityDeviceStatisticals)) {
            iotResultDto = iotQualityDeviceStatisticals.get(0);
        }
        List<String> otherItemList = new ArrayList<>();
        //误报率
        List<String> wbList = getItemNameList(ItemGroupEnum.wb.getDesc(), qualityIndexCmd.getClassType());
        QualityIndexBo wbBo = getQualityIndexVo(wbList, qualityIndexViewEnum.wb.desc, qualityIndexCmd, iotResultDto);
        wbBo.setType(qualityIndexViewEnum.wb.getCode());
        qualityIndexBos.add(wbBo);
        //漏报率
        List<String> lbList = getItemNameList(ItemGroupEnum.lb.getDesc(), qualityIndexCmd.getClassType());
        QualityIndexBo lbBo = getQualityIndexVo(lbList, ItemGroupEnum.lb.getDesc(), qualityIndexCmd, iotResultDto);
        lbBo.setType(qualityIndexViewEnum.lb.getCode());
        qualityIndexBos.add(lbBo);
        //掉线率
        List<String> dxList = getItemNameList(ItemGroupEnum.dx.getDesc(), qualityIndexCmd.getClassType());
        QualityIndexBo dxBo = getQualityIndexVo(dxList, ItemGroupEnum.dx.getDesc(), qualityIndexCmd, iotResultDto);
        dxBo.setType(qualityIndexViewEnum.dx.getCode());
        dxBo.setItemNameList(dxList);
        qualityIndexBos.add(dxBo);
        //其他质量
        otherItemList.addAll(wbList);
        otherItemList.addAll(lbList);
        otherItemList.addAll(dxList);
        QualityIndexBo otherBo = getQualityIndexVo(otherItemList, ItemGroupEnum.other.getDesc(), qualityIndexCmd, iotResultDto);
        otherBo.setType(qualityIndexViewEnum.other.getCode());
        qualityIndexBos.add(otherBo);
        return qualityIndexBos;
    }

    /**
     * 供应商质量监督 批量获取质量问题数
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private List<CheckEventEntBo> getCheckEvent(List<Long> enterpriseIds, List<String> categoryCodesByClassType, SupplierQualityCmd supplierQualityCmd) {
        CheckEventCmd checkEventCmd = new CheckEventCmd();
        checkEventCmd.setEnterpriseIds(enterpriseIds);
        checkEventCmd.setCategoryUniqueCodes(categoryCodesByClassType);
        checkEventCmd.setStartTime(supplierQualityCmd.getBeginTime() == null ? null : DateUtils.parseToDate(supplierQualityCmd.getBeginTime(), DateUtils.FMT_DEFAULT_DATATIME));
        checkEventCmd.setEndTime(supplierQualityCmd.getEndTime() == null ? null : DateUtils.parseToDate(supplierQualityCmd.getEndTime(), DateUtils.FMT_DEFAULT_DATATIME));
        List<CheckEventEntBo> checkEventEntBos = checkEventHandler.selectEnterpriseEventCount(checkEventCmd);
        return checkEventEntBos;
    }

    /**
     * 组装商品和批次信息
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private void assembleBatchGoodsList(AbnormalModuleBo x, List<SleuthCheckItemStatistics> itemCategoryList, List<SleuthCheckItemStatistics> itemAllBatchList) {

        if (!CollectionUtils.isEmpty(itemCategoryList)) {
            Map<String, List<SleuthCheckItemStatistics>> noPassMap = itemCategoryList.stream().collect(Collectors.groupingBy(a -> a.getSceneType() + a.getItemName()));
            List<SleuthCheckItemStatistics> noPassItemStatistics = noPassMap.get(x.getSceneType() + x.getItemName());
            if (CollectionUtils.isEmpty(noPassItemStatistics)) {
                noPassItemStatistics = new ArrayList<>();
            }
            List<AbnormalModuleCategoryBo> noPassList = BeanMapperUtils.copyProperties(noPassItemStatistics, AbnormalModuleCategoryBo.class);
            x.setModuleCategoryVoList(noPassList);
        }
        if (!CollectionUtils.isEmpty(itemAllBatchList)) {
            Map<String, List<SleuthCheckItemStatistics>> allListMap = itemAllBatchList.stream().collect(Collectors.groupingBy(a -> a.getSceneType() + a.getItemName()));
            List<SleuthCheckItemStatistics> checkItemAllStatistics = allListMap.get(x.getSceneType() + x.getItemName());
            if (CollectionUtils.isEmpty(checkItemAllStatistics)) {
                checkItemAllStatistics = new ArrayList<>();
            }
            List<AbnormalModuleCategoryBo> allList = BeanMapperUtils.copyProperties(checkItemAllStatistics, AbnormalModuleCategoryBo.class);
            x.setModuleAllBatchList(allList);
        }

    }

    /**
     * 组装静液压和原料数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private void assembleSupplierQuality(SupplierQualityBo
                                                 supplierQualityBo, Map<Long, SupplierQualityStatisticBo> finalYlMap, Long enterpriseId, Map<Long, QualityDistortionVo> finalDistortionMap) {
        if (!finalYlMap.isEmpty()) {
            SupplierQualityStatisticBo supplierQualityStatisticBo = finalYlMap.get(enterpriseId);
            if (Objects.nonNull(supplierQualityStatisticBo)) {
                supplierQualityBo.setRawPassRate(getRate(supplierQualityStatisticBo.getRawTrueNum(), supplierQualityStatisticBo.getRawAllNumber()));
                supplierQualityBo.setCheckNumber(supplierQualityStatisticBo.getCheckNumber() == 0 ? null : supplierQualityStatisticBo.getCheckNumber());
                supplierQualityBo.setRawPendingNumber(supplierQualityStatisticBo.getCheckNumber() == 0 ? null : supplierQualityStatisticBo.getRawPendingNumber());
                supplierQualityBo.setHydrostaticPassRate(getRate(supplierQualityStatisticBo.getHydroTrueNum(), supplierQualityStatisticBo.getHydroTotalNum()));
            }
        }
        if (!finalDistortionMap.isEmpty()) {
            if (Objects.nonNull(finalDistortionMap.get(enterpriseId))) {
                supplierQualityBo.setDistortionRate(getRate(finalDistortionMap.get(enterpriseId).getDeviationCount(), finalDistortionMap.get(enterpriseId).getAllCount()));
            }
        }
    }

    /**
     * 查询静液压和原料数据
     *
     * @author czy
     * @version 1.0.0
     * @date 2023/05/25
     */
    private List<SupplierQualityStatisticBo> queryPeStatistic(SupplierQualityCmd
                                                                      supplierQualityCmd, List<Long> enterpriseIds) {
        List<String> ylItemNameGroup = apolloConfigUtil.getJjyStaticItemNames();
        QualityIndexQueryCmd rawCmd = BeanMapperUtils.copyProperties(supplierQualityCmd, QualityIndexQueryCmd.class);
        List<String> ylStaticItemNames = apolloConfigUtil.getYlStaticItemNames();
        rawCmd.setRawItemNameGroup(ylStaticItemNames);
        rawCmd.setEnterpriseIds(enterpriseIds);
        rawCmd.setJyyItemNameGroup(ylItemNameGroup);
        ylItemNameGroup.addAll(ylStaticItemNames);
        rawCmd.setItemNameGroup(ylItemNameGroup);
        List<SupplierQualityStatisticBo> peStatisticBo = itemStatisticsService.peStatistic(rawCmd);
        return peStatisticBo;
    }


    @Override
    public List<SleuthScreenItemDetailBo> checkDetail(ScreenDetailCmd detailCmd) {
        detailCmd.setItemNames(SleuthClassItemEnum.getNameListByType(detailCmd.getClassType()));
        List<ScreenDetailBo> detailBos = itemStatisticsService.checkedDetail(detailCmd);
        if (CollectionUtils.isEmpty(detailBos)) {
            return Lists.newArrayList();
        }
        Map<String, List<ScreenDetailBo>> itemNameMapCount = detailBos.stream().collect(Collectors.groupingBy(item -> ItemNameAliasEnum.covertAliasName(item.getItemName())));

        List<SleuthScreenItemDetailBo> resultList = SleuthClassItemEnum.getPresentNamesByType(detailCmd.getClassType()).stream()
                .map(presentName -> {
                    List<ScreenDetailBo> boList = itemNameMapCount.get(presentName);
                    if (CollectionUtils.isEmpty(boList)) {
                        return initDetailBo(presentName, detailCmd.getClassType());
                    } else {
                        return covertDetailBo(presentName, boList);
                    }
                }).collect(Collectors.toList());

        return resultList;
    }

    /**
     * 实体统计结果转化
     *
     * @param aliasName
     * @param boList
     * @return
     */
    private SleuthScreenItemDetailBo covertDetailBo(String aliasName, List<ScreenDetailBo> boList) {
        Long sumtotalNum = boList.stream().mapToLong(ScreenDetailBo::getTotalNum).sum();
        Long sumTrueNum = boList.stream().mapToLong(ScreenDetailBo::getTrueNum).sum();
        Long sumHandleTureNum = boList.stream().mapToLong(ScreenDetailBo::getHandleTrueNum).sum();
        int scopeType = boList.stream().findAny().get().getNodeScope();

        Long tureNum1 = (sumTrueNum + sumHandleTureNum) > sumtotalNum ? sumtotalNum : (sumTrueNum + sumHandleTureNum);
        SleuthScreenItemDetailBo detailBo = new SleuthScreenItemDetailBo();
        detailBo.setItemName(aliasName);
        detailBo.setTotalNum(sumtotalNum);
        detailBo.setTrueNum(tureNum1);
        detailBo.setScopeType(scopeType);

        DecimalFormat decimalFormat = new DecimalFormat("#.##%");
        String rate = scopeType == 1 ? "" : decimalFormat.format(new BigDecimal(detailBo.getTrueNum())
                .divide(new BigDecimal(detailBo.getTotalNum()), 3, BigDecimal.ROUND_HALF_UP));
        detailBo.setRate(rate);
        int status = detailBo.getTotalNum().compareTo(detailBo.getTrueNum()) == 0 ? 1 : 2;
        detailBo.setStatus(status);
        return detailBo;
    }


    /**
     * 统计结果默认值
     *
     * @param name
     * @param classType
     * @return
     */
    private SleuthScreenItemDetailBo initDetailBo(String name, int classType) {
        SleuthScreenItemDetailBo detailBo = new SleuthScreenItemDetailBo();
        detailBo.setItemName(name);
        detailBo.setTrueNum(0L);
        detailBo.setTotalNum(0L);
        ItemNameAliasEnum aliasEnum = ItemNameAliasEnum.getScopeType(name, classType);
        int scopeType = aliasEnum == null ? -1 : aliasEnum.getScopeType();
        int status = scopeType == 1 ? 3 : 1;
        String rate = scopeType == 0 ? "0%" : "";
        detailBo.setRate(rate);
        detailBo.setStatus(status);
        detailBo.setScopeType(scopeType);
        return detailBo;
    }

    /**
     * 查询批次商品code集合
     *
     * @param supplierQualityCmd
     * @param disposeStatus
     * @param categoryCodesByClassType
     * @return
     */
    private List<SleuthCheckItemStatistics> queryBatchAndGoodsCode(SupplierQualityCmd supplierQualityCmd, Integer
            disposeStatus, List<String> categoryCodesByClassType) {
        QualityIndexQueryCmd qualityIndexQueryCmd = BeanMapperUtils.copyProperties(supplierQualityCmd, QualityIndexQueryCmd.class);
        qualityIndexQueryCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
        qualityIndexQueryCmd.setDisposeStatus(disposeStatus);
        List<SleuthCheckItemStatistics> itemCategoryList = itemStatisticsService.selectItemCategoryList(qualityIndexQueryCmd);
        return itemCategoryList;
    }

    /**
     * |赋码数量查询
     *
     * @param enterpriseId
     * @param categoryCodeList
     * @return
     */
    private Map<String, Integer> getTraceSum(Long enterpriseId, List<String> categoryCodeList) {
        List<TracePackSumOfBatchExtDto> traceLists = new ArrayList<>();
        try {
            traceLists = qualityTraceHandler.activationCodeSummationOfBatch(enterpriseId, categoryCodeList, null);
        } catch (Exception e) {
            log.error("getTraceSum-error", e);

        }
        Map<String, Integer> traceCodeNumber = new HashMap<>();
        //根据goodsCode分组
        if (!CollectionUtils.isEmpty(traceLists)) {
            Map<String, List<TracePackSumOfBatchExtDto>> goodsAllMap = traceLists.stream().collect(Collectors.groupingBy(TracePackSumOfBatchExtDto::getGoodsCode));
            //获取同一商品下的赋码总量并放进map
            for (String code : goodsAllMap.keySet()) {
                List<TracePackSumOfBatchExtDto> goodsSumList = goodsAllMap.get(code);
                int sum = goodsSumList.stream().mapToInt(TracePackSumOfBatchExtDto::getCountSum).sum();
                traceCodeNumber.put(code, sum);

            }
        }
        return traceCodeNumber;
    }

    /**
     * 质量指标详情pe管相关数据组装
     *
     * @param qualityIndexDetailBo
     * @param qualityIndexCmd
     * @param enterpriseMap
     */
    private void queryIndexDetailPeBo(QualityIndexDetailBo qualityIndexDetailBo, QualityIndexCmd qualityIndexCmd, Map<Integer, List<SupplierQualitySearchBo>> enterpriseMap) {
        //原材料
        List<String> ylItemNameGroup = apolloConfigUtil.getYlItemNameGroup();
        QualityIndexQueryCmd rawCmd = BeanMapperUtils.copyProperties(qualityIndexCmd, QualityIndexQueryCmd.class);
        rawCmd.setItemNameByGroup(ylItemNameGroup);
        QualityIndexBo peVo = getPeVo(rawCmd);
        if (Objects.nonNull(peVo)) {
            qualityIndexDetailBo.setRawPassRate(peVo.getRate());
        }
        //施工质控
        List<SupplierQualitySearchBo> operateList = enterpriseMap.get(SceneTypeEnum.OPERATION.getCode());
        if (!CollectionUtils.isEmpty(operateList)) {
            SupplierQualitySearchBo operateListBo = operateList.get(0);
            qualityIndexDetailBo.setWeldPassRate(getRate(operateListBo.getTrueNum(), operateListBo.getRawAllCount()));
        }
        //调用大数据接口获取pe管  质控偏差失真率
        List<QualityDistortionVo> qualityDistortionVos = bigDataSleuthHandler.qualityDistortion(qualityIndexCmd.getCategoryUniqueCodeList(), qualityIndexCmd.getEnterpriseId());
        if (!CollectionUtils.isEmpty(qualityDistortionVos)) {
            qualityIndexDetailBo.setDistortionRate(getRate(qualityDistortionVos.get(0).getDeviationCount(), qualityDistortionVos.get(0).getAllCount()));
        }
    }

}


