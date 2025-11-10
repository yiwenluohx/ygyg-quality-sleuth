package cn.ygyg.quality.sleuth.job;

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
import top.rdfa.timer.client.handler.RdfaJobHandler;

import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/26 3:59 PM
 * @menu
 */
public abstract class AbstractStatisticsJob extends RdfaJobHandler {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(ItemOperationStatisticsTimeJob.class);

    @Autowired
    private RedisLock redisLock;

    protected abstract String jobName();

    protected abstract Integer statisticsType();

    protected abstract void exc(Date start,Date end,Date statisticsTime);

    @Override
    protected boolean doExecute(String s) {
        log.info(jobName() + "_start");
        ItemStatisticsParam itemStatisticsParam = null;

        if (!StringUtils.isEmpty(s)) {
            itemStatisticsParam = JsonUtil.toBean(s, ItemStatisticsParam.class);
        } else {
            itemStatisticsParam = new ItemStatisticsParam();
        }

        itemStatisticsParam.setStatisticsType(statisticsType());

        Pair<Date, Date> init = itemStatisticsParam.initDate();
        Date statisticsTime = DateUtil.getStartOfDayToDate(init.getValue());

        if (itemStatisticsParam.getStatisticsType() != CommonConstant.STATISTICS_TYPE_TIME) {
            statisticsTime = DateUtil.addDay(statisticsTime, -1);
        }

        Date finalStatisticsTime = statisticsTime;
        redisLock.syncHandle(jobName(), () -> {
            exc(init.getKey(), init.getValue(), finalStatisticsTime);
            return 1;
        }, "同一时间只能执行一次");
        log.info(jobName() + "_end");
        return true;


    }
}
