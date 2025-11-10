package cn.ygyg.quality.sleuth.job;

import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import cn.ygyg.quality.sleuth.job.param.ItemStatisticsParam;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.rdfa.timer.client.annotation.RdfaJob;
import top.rdfa.timer.client.handler.RdfaJobHandler;

import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/17 5:11 PM
 * @menu
 */
@Component
@RdfaJob("itemOperationStatisticsTimeJob")
public class ItemOperationStatisticsTimeJob extends AbstractStatisticsJob{


    @Autowired
    private ItemStatisticsAppService itemStatisticsAppService;


    @Override
    protected String jobName() {
        return "itemOperationStatisticsTimeJob";
    }

    @Override
    protected Integer statisticsType() {
        return CommonConstant.STATISTICS_TYPE_TIME;
    }

    @Override
    protected void exc(Date start, Date end, Date statisticsTime) {
        itemStatisticsAppService.pullOperationDataByTime(start, end, statisticsType(), statisticsTime);
    }
}
