package cn.ygyg.quality.sleuth.application.statistics.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.model.bo.InStorageBatchStatisticsBo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemDetailValuesDetailVos;
import cn.ygyg.quality.sleuth.application.model.cmd.InStorageBatchCmd;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemDetailStatisticsAppService;
import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemDetailStatistics;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.ItemDetailStatisticsValues;
import cn.ygyg.quality.sleuth.core.domain.model.ValueConfigSettingDetail;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemAnalysisGoodsCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckItemDetailStatisticsService;
import com.google.common.collect.Lists;
import io.swagger.models.auth.In;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cn.ygyg.quality.sleuth.application.model.bo.ItemDetailValuesBo;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/16 2:21 PM
 * @menu
 */
@Service
public class ItemDetailStatisticsAppServiceImpl implements ItemDetailStatisticsAppService {

    private  final  Integer  GOODS_TYPE = 1;
    private  final  Integer  NOT_GOODS_TYPE = 0;

    private static Logger logger = LoggerFactory.getLogger(ItemDetailStatisticsAppServiceImpl.class);


    @Autowired
    private SleuthCheckItemDetailStatisticsService itemDetailStatisticsService;

    @Autowired
    private SnowflakeHandler snowflakeHandler;


    @Autowired
    private BrainCheckItemTaskDetailService taskDetailService;

    @Autowired
    private ItemDetailStatisticsAppService itemDetailStatisticsAppService;

    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;


    /**
     * 得到组关键字
     *
     * @param itemDetailStatisticsValues 项目细节统计值
     * @return {@link String}
     */
    private String getGroupKey(ItemDetailStatisticsValues itemDetailStatisticsValues, Integer goodsFlag) {
        if(goodsFlag == GOODS_TYPE){
            return itemDetailStatisticsValues.getEnterpriseId() + "|" + itemDetailStatisticsValues.getGoodsCode() + "|" + itemDetailStatisticsValues.getClassType() + "|" + itemDetailStatisticsValues.getItemName() + "|" + itemDetailStatisticsValues.getItemDetailName();
        }else {
            return itemDetailStatisticsValues.getEnterpriseId() + "|" + itemDetailStatisticsValues.getClassType() + "|" + itemDetailStatisticsValues.getItemName() + "|" + itemDetailStatisticsValues.getItemDetailName();

        }
    }


    public void pullProdItemDetailStatisticsProcess(Date startTime, Date endTime, Integer goodsFlag) {

        List<ItemDetailStatisticsValues> itemDetailStatistics = taskDetailService.queryDetailStatistics(startTime, endTime, goodsFlag);

        if (CollectionUtils.isEmpty(itemDetailStatistics)) {
            logger.info("pullProdItemDetailStatistics-empty");
            return;
        }

        /**按关键字分组**/
        Map<String, List<ItemDetailStatisticsValues>> groupValues = itemDetailStatistics.stream().collect(Collectors.groupingBy(it -> getGroupKey(it, goodsFlag)));

        List<SleuthCheckItemDetailStatistics> data = Lists.newArrayList();

        String startTimeStr = DateUtil.format(startTime, DateUtil.FMT_DEFAULT_DATA);

        for (String groupKey : groupValues.keySet()) {
            try {
                List<ItemDetailStatisticsValues> itemDetails = groupValues.get(groupKey);
                ItemDetailStatisticsValues itemDetail = itemDetails.get(0);
                SleuthCheckItemDetailStatistics detail = new SleuthCheckItemDetailStatistics();

                detail.setItemDetailStatisticsId(snowflakeHandler.snowflakeId());
                detail.setItemName(itemDetail.getItemName());
                detail.setItemDetailName(itemDetail.getItemDetailName());
                ClassTypeEnum classTypeEnumCodeByCategoryUniqueCode = StringUtil.getClassTypeEnumCodeByCategoryUniqueCode(itemDetail.getCategoryUniqueCode());
                detail.setClassType(classTypeEnumCodeByCategoryUniqueCode.getType());
                detail.setEnterpriseId(itemDetail.getEnterpriseId());

                if(goodsFlag == GOODS_TYPE){
                    detail.setGoodsCode(itemDetail.getGoodsCode());
                    detail.setGoodsName(itemDetail.getGoodsName());
                }else {
                    detail.setGoodsCode("");
                    detail.setGoodsName("");
                }
                detail.setSceneType(SceneTypeEnum.FINISHED_PRODUCT.getCode());

                /**处理实测值**/
                List<BigDecimal> actualValue = itemDetails.stream().map(
                        it -> {
                            List<BigDecimal> doubles = Lists.newArrayList();
                            String[] split = StringUtils.split(it.getActualValue(), ",");
                            for (int i = 0; i < split.length; i++) {
                                try {
                                    doubles.add(new BigDecimal(split[i]));
                                } catch (Exception e) {
                                    logger.warn("pullProdItemDetailStatistics_error_groupKey={},startTime={},end={},split[i]={},", groupKey, startTime, endTime, split[i], e);
                                }
                            }
                            return doubles;
                        }
                ).flatMap(Collection::stream).sorted().collect(Collectors.toList());

                long size = actualValue.size();

                if(size == 0){
                    continue;
                }
                /**上四位*/
                Integer upFourBit = BigDecimal.valueOf(size).multiply(new BigDecimal("0.75")).intValue();
                /**下四位*/
                Integer downFourBit = BigDecimal.valueOf(size).multiply(new BigDecimal("0.25")).intValue();
                /**中四位*/
                Integer midFourBit = BigDecimal.valueOf(size).multiply(new BigDecimal("0.5")).intValue();
                detail.setUpFourBit(actualValue.get(upFourBit));
                detail.setDownFourBit(actualValue.get(downFourBit));
                detail.setMidFourBit(actualValue.get(midFourBit));
                detail.setMaxValue(actualValue.get(actualValue.size() - 1));
                detail.setMinValue(actualValue.get(0));
                detail.setSumValue(actualValue.stream().reduce(BigDecimal::add).get());
                detail.setTotalCount(size);

                /**获取详情*/
                ValueConfigSettingDetail valueConfigSettingDetail = new ValueConfigSettingDetail();
                String settingDetail = itemDetail.getSettingDetail();
                if (itemDetail.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                    StandardRationSetting standardRationSetting = JsonUtil.toBean(settingDetail, StandardRationSetting.class);
                    valueConfigSettingDetail.setDataUnitName(standardRationSetting.getDataUnitName());
                    valueConfigSettingDetail.setDataUnit(standardRationSetting.getDataUnit());
                    RationRuleSetting setting = standardRationSetting.getSetting();
                    valueConfigSettingDetail.setMax(setting.getMax());
                    valueConfigSettingDetail.setMaxBorder(setting.getMaxBorder());
                    valueConfigSettingDetail.setMin(setting.getMin());
                    valueConfigSettingDetail.setMinBorder(setting.getMinBorder());

                } else if (itemDetail.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                    AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(settingDetail, AttrSetRationSetting.class);
                    valueConfigSettingDetail.setDataUnitName(attrSetRationSetting.getDataUnitName());
                    valueConfigSettingDetail.setDataUnit(attrSetRationSetting.getDataUnit());
                    RationRuleSetting setting = attrSetRationSetting.getRationRuleSetting().get(0).getSetting();
                    valueConfigSettingDetail.setMax(setting.getMax());
                    valueConfigSettingDetail.setMaxBorder(setting.getMaxBorder());
                    valueConfigSettingDetail.setMin(setting.getMin());
                    valueConfigSettingDetail.setMinBorder(setting.getMinBorder());
                }

                detail.setSettingDetail(JsonUtil.toJson(valueConfigSettingDetail));
                detail.setStatisticsTime(DateUtil.format(startTime, DateUtil.FMT_DEFAULT_DATA));
                detail.setDeleteFlag(YesOrNo._0.getCode());
                detail.setCreateByEnterpriseId(-1L);
                detail.setUpdateByEnterpriseId(1L);
                detail.setCreateByUserId(-1L);
                detail.setUpdateByUserId(-1L);
                data.add(detail);
            } catch (Exception e) {
                logger.error("pullProdItemDetailStatistics_error_groupKey={},startTime={},end={},", groupKey, startTime, endTime, e);
            }

        }

        /**
         * 事务操作
         */
        itemDetailStatisticsAppService.insetItemDetailStatist(startTimeStr, data , goodsFlag);

    }

    @Override
    public void pullProdItemDetailStatistics(Date startTime, Date endTime) {

        //按商品的
        pullProdItemDetailStatisticsProcess(startTime, endTime, GOODS_TYPE);

        //不按商品的
        pullProdItemDetailStatisticsProcess(startTime, endTime, NOT_GOODS_TYPE);

    }


    @Transactional
    public void insetItemDetailStatist(String startTimeStr, List<SleuthCheckItemDetailStatistics> data,Integer goodsFlag) {
        itemDetailStatisticsService.deleteByStatisticsTime(startTimeStr,goodsFlag);
        itemDetailStatisticsService.insertList(data);
    }


    @Override
    public ItemDetailValuesBo queryItemDetailValues(Date startTime, Date endTime, String itemDetailName, Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum, String goodsCode) {

        ItemDetailValuesBo result = new ItemDetailValuesBo();

        List<SleuthCheckItemDetailStatistics> sleuthCheckItemDetailStatistics = itemDetailStatisticsService.queryItemDetailValues(startTime, endTime, itemDetailName, classType, enterpriseId, sceneTypeEnum, goodsCode);
        if (sleuthCheckItemDetailStatistics.isEmpty()) {
            return result;
        }
        SleuthCheckItemDetailStatistics lastDetailStatistics = sleuthCheckItemDetailStatistics.get(sleuthCheckItemDetailStatistics.size() - 1);
        String settingDetailStr = lastDetailStatistics.getSettingDetail();
        ValueConfigSettingDetail settingDetail = JsonUtil.toBean(settingDetailStr, ValueConfigSettingDetail.class);
        BeanMapperUtils.copyProperties(settingDetail, result);

        BigDecimal sum = sleuthCheckItemDetailStatistics.stream().map(it -> it.getSumValue()).reduce(BigDecimal::add).get();
        Long cont = sleuthCheckItemDetailStatistics.stream().mapToLong(it -> it.getTotalCount()).sum();
        /**算出平均值*/
        result.setAverageValue(sum.divide(new BigDecimal(cont), BigDecimal.ROUND_DOWN));

        List<ItemDetailValuesDetailVos> valuesInfo = BeanMapperUtils.copyProperties(sleuthCheckItemDetailStatistics, ItemDetailValuesDetailVos.class);

        result.setValues(valuesInfo);

        return result;

    }

    @Override
    public List<String> queryItemDetailName(Date startTime, Date endTime, List<String> itemNames, Integer classType, Long enterpriseId, SceneTypeEnum sceneTypeEnum, String goodsCode) {
        return itemDetailStatisticsService.queryItemDetailName(startTime, endTime, itemNames, classType, enterpriseId, sceneTypeEnum, goodsCode);
    }

    @Override
    public List<GoodsInfoBo> goodsInfo(ItemAnalysisGoodsCmd goodsCmd) {
        List<GoodsInfoBo> list =itemDetailStatisticsService.selectGoodsInfo(goodsCmd);
        return list.stream().filter(x->StringUtils.isNotBlank(x.getGoodsCode())&&StringUtils.isNotBlank(x.getGoodsName()))
                .collect(Collectors.toList());
    }


    @Override
    public InStorageBatchStatisticsBo queryWarehouseStatistics(InStorageBatchCmd batchCmd) {
        return bigDataSleuthHandler.queryWareStatisticsData(batchCmd);
    }

}
