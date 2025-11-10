package cn.ygyg.quality.sleuth.job;

import cn.hutool.core.date.DateTime;
import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.ygyg.quality.check.client.dto.CheckItemDetailStatisticsDto;
import cn.ygyg.quality.sleuth.application.handler.CheckTaskHandler;
import cn.ygyg.quality.sleuth.application.model.ItemDetailCheckedStatistics;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckItemCountCmd;
import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemDetailStatistics;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.ApplyOptContent;
import cn.ygyg.quality.sleuth.core.domain.model.ValueConfigSettingDetail;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckItemDetailStatisticsService;
import com.google.common.collect.Lists;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 质检项详情统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/8 17:38
 */
@Component
@RdfaJob("checkItemDetailStatisticsJob")
public class CheckItemDetailStatisticsJob extends RdfaJobHandler {

    private static Logger logger = LoggerFactory.getLogger(CheckItemDetailStatisticsJob.class);

    @Autowired
    ApolloConfigUtil apolloConfigUtil;


    @Autowired
    CheckTaskHandler checkTaskHandler;

    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Autowired
    SleuthCheckItemDetailStatisticsService sleuthCheckItemDetailStatisticsService;


    private static final String NUMBER_REGEX = "(^[+-]?[0-9]+)|(^[+-]?[0-9]+\\.[0-9]+)";

    private static Integer BATCH_SIZE = 500;

    @Override
    public boolean doExecute(String s) {
        if(StringUtils.isBlank(s)){
            //pe 管
            handleWithClassType(defaultParam(ClassTypeEnum.pe.getType()));
            //非pe
            handleWithClassType(defaultParam(ClassTypeEnum.none.getType()));
        }else{
            CheckItemCountCmd checkItemCountCmd =JsonUtil.toBean(s,CheckItemCountCmd.class);
            handleWithClassType(checkItemCountCmd);
        }

        return true;
    }

    /**
     * 默认处理前一天数据的参数
     * @param classType
     * @return
     */
    private CheckItemCountCmd defaultParam(Integer classType){
        CheckItemCountCmd itemCountCmd = new CheckItemCountCmd();
        itemCountCmd.setCategoryUniqueCodes(apolloConfigUtil.categoryCodesByClassType(classType));
        String endDate = DateUtil.format(new Date(), DateUtils.FMT_DEFAULT_DATA);
        String startDate = DateUtil.format(DateUtil.addDay(new Date(), -1), DateUtils.FMT_DEFAULT_DATA);
        itemCountCmd.setStartDate(startDate);
        itemCountCmd.setEndDate(endDate);
        itemCountCmd.setClassType(classType);
        return itemCountCmd;
    }


    /**
     * 按照品类分开处理 区分pe管和非pe管
     * @param itemCountCmd
     */
    private void handleWithClassType(CheckItemCountCmd itemCountCmd){
        Integer classType = itemCountCmd.getClassType();
        if(classType == null){
            logger.info("handleWithClassType classType is null");
            return;
        }
        //先删除指定时间段内的数据
        sleuthCheckItemDetailStatisticsService.updateForDeletedByTime(itemCountCmd.getStartDate(),itemCountCmd.getEndDate(),itemCountCmd.getClassType());

        List<CheckItemDetailStatisticsDto> dtoList = checkTaskHandler.checkItemDetailStatistics(itemCountCmd);
        if (CollectionUtils.isEmpty(dtoList)) {
            return;
        }
        List<ItemDetailCheckedStatistics> statistics = dtoList.stream().map(y -> {
            ItemDetailCheckedStatistics checkedStatistics = BeanMapperUtils.copyProperties(y, ItemDetailCheckedStatistics.class);
            checkedStatistics.setClassType(StringUtil.getClassTypeEnumCodeByCategoryUniqueCode(y.getCategoryUniqueCode()).getType());
            return checkedStatistics;
        }).collect(Collectors.toList());
        List<SleuthCheckItemDetailStatistics> detailList = Lists.newArrayList();

        if (classType == ClassTypeEnum.pe.getType()) {
            //pe管
            Map<String, List<ItemDetailCheckedStatistics>> peMap = statistics.stream().collect(Collectors.groupingBy(
                    item -> item.getEnterpriseId() + "#" + item.getGoodsCode() + "#" + item.getGoodsName()
                            + "#" + item.getClassType() + "#" + item.getItemName() + "#" + item.getCheckTime()
            ));
            detailList = peMap.entrySet().stream().map(itemEntry ->
                    covert(itemEntry, ClassTypeEnum.pe.getType())).collect(Collectors.toList());
        } else {
            //非pe
            Map<String, List<ItemDetailCheckedStatistics>> nonePeMap = statistics.stream().collect(Collectors.groupingBy(
                    item -> item.getEnterpriseId() + "#" + item.getClassType() + "#" + item.getItemName() + "#" + item.getCheckTime()
            ));
            detailList = nonePeMap.entrySet().stream().map(itemEntry ->
                    covert(itemEntry, ClassTypeEnum.gb.getType())).collect(Collectors.toList());
        }

        if (!CollectionUtils.isEmpty(detailList)) {
            Lists.partition(detailList, BATCH_SIZE)
                    .forEach(itemList -> sleuthCheckItemDetailStatisticsService.insertList(itemList)
            );
        }
    }


    /**
     * 实例转化
     * @param itemEntry
     * @return
     */
    private SleuthCheckItemDetailStatistics covert(Map.Entry<String,List<ItemDetailCheckedStatistics>> itemEntry,Integer classType1){
        List<ItemDetailCheckedStatistics> valueList = itemEntry.getValue();
        //最大标准值
        BigDecimal maxValue = valueList.stream()
                .filter(item->StringUtils.isNotBlank(item.getMaxStandardValue()))
                .filter(item->item.getMaxStandardValue().matches(NUMBER_REGEX))
                .map(item->new BigDecimal(item.getMaxStandardValue()))
                .max((o1,o2)->o1.compareTo(o2)).orElse(null);
        //最小标准值
        BigDecimal minValue = valueList.stream()
                .filter(item->StringUtils.isNotBlank(item.getMinStandardValue()))
                .filter(item->item.getMinStandardValue().matches(NUMBER_REGEX))
                .map(item->new BigDecimal(item.getMinStandardValue()))
                .min((o1,o2)->o1.compareTo(o2)).orElse(null);
        //总次数
        Integer totalCount = valueList.stream().mapToInt(item->item.getComputeNum()).sum();
        //所有的测量值
        List<BigDecimal> bigDecimalList = valueList.stream().map(item->item.getCheckResultList())
                .flatMap(Collection::stream).sorted((o1,o2)->o2.compareTo(o1)).collect(Collectors.toList());
        //求和
        BigDecimal sumValue = bigDecimalList.stream().reduce(BigDecimal.ZERO,(a,b)->a.add(b));

        //中位数
        BigDecimal midValue = bigDecimalList.get(bigDecimalList.size()/2);
        //上四分位
        BigDecimal upFourBit = bigDecimalList.get(bigDecimalList.size()/4);

        BigDecimal downFourBit = bigDecimalList.get(bigDecimalList.size()*3/4);

        List<String> keyArray = Arrays.stream(itemEntry.getKey().split("#")).collect(Collectors.toList());
        Long enterpriseId = Long.valueOf(keyArray.get(0));
        String goodsCode ="";
        String goodsName ="";
        Integer classType =-1;
        String itemName ="";
        String checkTime ="";
        if(classType1 == ClassTypeEnum.pe.getType()){
            //pe 管
            goodsCode = keyArray.get(1);
            goodsName = keyArray.get(2);
            classType = Integer.valueOf(keyArray.get(3));
            itemName = keyArray.get(4);
            checkTime = keyArray.get(5);
        }else {
            //非pe管
            classType = Integer.valueOf(keyArray.get(1));
            itemName = keyArray.get(2);
            checkTime = keyArray.get(3);
        }
        SleuthCheckItemDetailStatistics detailStatistics = new SleuthCheckItemDetailStatistics();
        detailStatistics.setItemDetailStatisticsId(snowflakeHandler.nextId());
        detailStatistics.setGoodsCode(goodsCode);
        detailStatistics.setGoodsName(goodsName);
        detailStatistics.setItemName(itemName);
        detailStatistics.setItemDetailName(itemName);
        detailStatistics.setEnterpriseId(enterpriseId);
        detailStatistics.setClassType(classType);
        detailStatistics.setSceneType(SceneTypeEnum.WAREHOUSING_INSPECTION.getCode());
        detailStatistics.setMaxValue(bigDecimalList.get(0));
        detailStatistics.setMinValue(bigDecimalList.get(bigDecimalList.size()-1));
        detailStatistics.setMidFourBit(midValue);
        detailStatistics.setUpFourBit(upFourBit);
        detailStatistics.setDownFourBit(downFourBit);
        detailStatistics.setSumValue(sumValue);
        detailStatistics.setTotalCount(Long.valueOf(totalCount));
        detailStatistics.setStatisticsTime(checkTime);
        detailStatistics.setDeleteFlag(YesOrNo._0.getCode());
        detailStatistics.setCreateByUserId(0L);
        detailStatistics.setCreateByEnterpriseId(0L);
        detailStatistics.setUpdateByUserId(0L);
        detailStatistics.setUpdateByEnterpriseId(0L);

        ValueConfigSettingDetail settingDetail = new ValueConfigSettingDetail();
        settingDetail.setMax(maxValue);
        settingDetail.setMin(minValue);
        settingDetail.setDataUnit(valueList.get(0).getDataUnit());
        settingDetail.setDataUnitName(valueList.get(0).getDataUnitName());
        detailStatistics.setSettingDetail(JsonUtil.toJson(settingDetail));
        return detailStatistics;

    }


}
