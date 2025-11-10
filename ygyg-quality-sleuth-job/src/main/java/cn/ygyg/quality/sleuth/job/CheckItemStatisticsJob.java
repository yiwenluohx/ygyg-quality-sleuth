package cn.ygyg.quality.sleuth.job;


import cn.hutool.core.date.DateTime;
import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.ygyg.quality.sleuth.application.handler.CheckTaskHandler;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.model.bo.QualityCheckItemCountBo;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckItemCountCmd;
import cn.ygyg.quality.sleuth.common.enums.ClassTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckItemStatisticsService;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 入库检质检项统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/18 17:57
 */


@Component
@RdfaJob("checkItemStatisticsJob")
public class CheckItemStatisticsJob extends RdfaJobHandler {


    private static Logger logger = LoggerFactory.getLogger(CheckItemStatisticsJob.class);

    @Autowired
    CheckTaskHandler checkTaskHandler;

    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Autowired
    SleuthCheckItemStatisticsService sleuthCheckItemStatisticsService;

    @Autowired
    CustomerHandler customerHandler;

    @Autowired
    ApolloConfigUtil apolloConfigUtil;


    @Override
    protected boolean doExecute(String s) {
        countQualityData(s);
        return true;
    }

    /**
     * 处理质检的统计数据
     * @param s
     */
    @Transactional
    void countQualityData(String s){
        List<String> categoryUniqueCodes = apolloConfigUtil.getMonitorCategoryCodes();
        CheckItemCountCmd itemCountCmd = new CheckItemCountCmd();
        itemCountCmd.setCategoryUniqueCodes(categoryUniqueCodes);
        String endDate = DateUtil.format(new Date(), DateUtils.FMT_DEFAULT_DATA);
        String startDate = DateUtil.format(DateUtil.addDay(new Date(),-1),DateUtils.FMT_DEFAULT_DATA);
        itemCountCmd.setStartDate(startDate);
        itemCountCmd.setEndDate(endDate);
        if(!StringUtils.isBlank(s)){
            itemCountCmd = JsonUtil.toBean(s,CheckItemCountCmd.class);
        }
        if(StringUtils.isBlank(itemCountCmd.getStartDate())||StringUtils.isBlank(itemCountCmd.getEndDate())){
            return;
        }
        logger.info("质检收集参数：{}",JsonUtil.toJson(itemCountCmd));

        Long days = (new DateTime(endDate).getTime()-new DateTime(startDate).getTime())/ (1000L*60*60*24);
        if(days>31L){
            logger.info("handle check item data dayTime is to long,param:{}",JsonUtil.toJson(itemCountCmd));
            return;
        }
        //每次执行之前先删除对应时间段的数据
        updateForDeleted(itemCountCmd.getStartDate(),itemCountCmd.getEndDate());

        List<QualityCheckItemCountBo> countBoList = checkTaskHandler.checkItemStatistics(itemCountCmd);
        if(!CollectionUtils.isEmpty(countBoList)) {
            List<Long> entIds = countBoList.stream().map(x -> Long.valueOf(x.getEnterpriseId())).distinct()
                    .collect(Collectors.toList());
            Map<Long, String> entIdMapNames = customerHandler.batchEntName(entIds);
            List<SleuthCheckItemStatistics> itemStatisticsList = countBoList.stream().map(item -> {
                SleuthCheckItemStatistics itemStatistics = BeanMapperUtils.copyProperties(item, SleuthCheckItemStatistics.class);
                itemStatistics.setItemStatisticsId(snowflakeHandler.nextId());
                ClassTypeEnum classTypeEnum = StringUtil.getClassTypeEnumCodeByCategoryUniqueCode(item.getCategoryUniqueCode());
                itemStatistics.setClassType(classTypeEnum == null ? -1 : classTypeEnum.getType());
                itemStatistics.setGoodsCode("");
                itemStatistics.setNodeScope(0);
                itemStatistics.setStatisticsType(0);
                itemStatistics.setEnterpriseName(entIdMapNames.getOrDefault(Long.valueOf(item.getEnterpriseId()),""));
                itemStatistics.setSceneType(SceneTypeEnum.WAREHOUSING_INSPECTION.getCode());
                String extInfo = JsonUtil.toJson(ImmutableMap.of("receiveNo", item.getReceiveNo(), "sampleFalseNum", item.getSampleFalseNum(), "sampleTrueNum", item.getSampleTrueNum(),
                        "wareHouseName",item.getWareHouseName()));
                itemStatistics.setExtInfo(extInfo);
                itemStatistics.setStatisticsTime(item.getCheckTime());
                itemStatistics.setDisposeStatus(-1);
                itemStatistics.setDisposeResultType(-1);
                itemStatistics.setDisposeInfoId(-1L);
                itemStatistics.setDeleteFlag(0);
                itemStatistics.setCreateByUserId(0L);
                itemStatistics.setCreateByEnterpriseId(0L);
                itemStatistics.setUpdateByUserId(0L);
                itemStatistics.setUpdateByEnterpriseId(0L);
                return itemStatistics;
            }).collect(Collectors.toList());

            sleuthCheckItemStatisticsService.insertList(itemStatisticsList);
        }
    }

    /**
     * 逻辑删除数据（防止任务多次执行造成数据重复）
     * @param startDate
     * @param endDate
     */
    private void updateForDeleted(String startDate,String endDate){
        sleuthCheckItemStatisticsService.updateCheckData(startDate,endDate);
    }
}
