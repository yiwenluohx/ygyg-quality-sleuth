package cn.ygyg.quality.sleuth.job;

import cn.ygyg.quality.sleuth.application.statistics.api.ItemDetailStatisticsAppService;
import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import top.rdfa.timer.client.annotation.RdfaJob;

import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/7 7:31 PM
 * @menu
 */

@Component
@RdfaJob("itemDetailProdStatisticsJob")
public class ItemDetailProdStatisticsJob extends AbstractStatisticsJob{

    @Autowired
    private ItemDetailStatisticsAppService itemDetailStatisticsAppService;

    @Override
    protected String jobName() {
        return "itemDetailProdStatisticsJob";
    }

    @Override
    protected Integer statisticsType() {
        return CommonConstant.STATISTICS_TYPE_DAY;
    }

    @Override
    protected void exc(Date start, Date end, Date statisticsTime) {
        itemDetailStatisticsAppService.pullProdItemDetailStatistics(start,end);
    }
}
