package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.quality.check.client.dto.CheckItemDetailStatisticsDto;
import cn.ygyg.quality.check.client.dto.CheckItemStatisticsDto;
import cn.ygyg.quality.check.client.dto.SampleStatisticsDto;
import cn.ygyg.quality.check.client.param.CheckItemStatisticsParam;
import cn.ygyg.quality.check.client.param.SampleStatisticsParam;
import cn.ygyg.quality.check.client.service.CheckSampleDubboService;
import cn.ygyg.quality.sleuth.application.model.bo.QualityCheckItemCountBo;
import cn.ygyg.quality.sleuth.application.model.bo.SampleStatisticsBo;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckItemCountCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.SampleStatisticsCmd;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 18:44
 * @menu
 */
@Component
public class CheckTaskHandler {
    private static Logger logger = LoggerFactory.getLogger(CheckTaskHandler.class);

    @DubboReference
    CheckSampleDubboService checkSampleDubboService;


    public List<SampleStatisticsBo> sampleStatistics(SampleStatisticsCmd sampleStatisticsCmd) {
        SampleStatisticsParam sampleStatisticsParam = BeanMapperUtils.copyProperties(sampleStatisticsCmd, SampleStatisticsParam.class);
        logger.info("[check-client - sampleStatistics] - 获取样品统计结果，入参：{}", JSON.toJSONString(sampleStatisticsParam));
        RdfaResult<ArrayList<SampleStatisticsDto>> arrayListRdfaResult = new RdfaResult<>();
        try {
            arrayListRdfaResult = checkSampleDubboService.selectSampleStatistics(sampleStatisticsParam);
        } catch (Exception e) {
            logger.error("sampleStatistics-error", e);
            return new ArrayList<>();
        }
        logger.info("[check-client - sampleStatistics] - 获取样品统计结果，出参：{}", JSON.toJSONString(arrayListRdfaResult));

        if (arrayListRdfaResult.isSuccess()) {
            List<SampleStatisticsBo> sampleStatisticsBos = BeanMapperUtils.copyProperties(arrayListRdfaResult.getData(), SampleStatisticsBo.class);
            return sampleStatisticsBos;
        }
        return Lists.newArrayList();
    }


    /**
     * 入库质检项统计
     *
     * @param countCmd
     * @return
     */
    public List<QualityCheckItemCountBo> checkItemStatistics(CheckItemCountCmd countCmd) {
        try {
            RdfaResult<ArrayList<CheckItemStatisticsDto>> rdfaResult = checkSampleDubboService.checkItemStatistic(BeanMapperUtils.copyProperties(countCmd, CheckItemStatisticsParam.class));
            if (rdfaResult.isSuccess() && !CollectionUtils.isEmpty(rdfaResult.getData())) {
                return BeanMapperUtils.copyProperties(rdfaResult.getData(), QualityCheckItemCountBo.class);
            }
        } catch (Exception e) {
            logger.error("checkItemStatistics error param:{}", JsonUtil.toJson(countCmd), e);
        }
        return Lists.newArrayList();
    }


    /**
     * 入库质检项统计
     *
     * @param countCmd
     * @return
     */
    public List<CheckItemDetailStatisticsDto> checkItemDetailStatistics(CheckItemCountCmd countCmd) {
        try {
            RdfaResult<ArrayList<CheckItemDetailStatisticsDto>> rdfaResult = checkSampleDubboService.itemDetailStatistics(BeanMapperUtils.copyProperties(countCmd, CheckItemStatisticsParam.class));
            if (rdfaResult.isSuccess() && !CollectionUtils.isEmpty(rdfaResult.getData())) {
                return rdfaResult.getData();
            }
        } catch (Exception e) {
            logger.error("checkItemStatistics error param:{}", JsonUtil.toJson(countCmd), e);
        }
        return Lists.newArrayList();
    }


}
