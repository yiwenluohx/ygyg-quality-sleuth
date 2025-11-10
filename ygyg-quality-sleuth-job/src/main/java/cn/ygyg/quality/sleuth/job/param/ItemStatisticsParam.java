package cn.ygyg.quality.sleuth.job.param;


import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;

import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/17 5:14 PM
 * @menu
 */
public class ItemStatisticsParam {

    private String day;

    /**
     * @See CommonConstant
     */
    private Integer statisticsType = 0;

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public Integer getStatisticsType() {
        return statisticsType;
    }

    public void setStatisticsType(Integer statisticsType) {
        this.statisticsType = statisticsType;
    }

    public Pair<Date, Date> initDate() {
        Date start = null;
        Date end = null;

        if (statisticsType == CommonConstant.STATISTICS_TYPE_TIME) {
            end = new Date();
            if (day != null) {
                end = DateUtil.parseToDate(day, DateUtil.FMT_DEFAULT_DATATIME);
            }
            start = DateUtil.getStartOfDayToDate(end);
            return Pair.of(start, end);
        }
        if (StringUtils.isEmpty(day)) {
            end = DateUtil.getStartOfDayToDate(new Date());
        } else {
            end = DateUtil.parseToDate(day);
        }
        if (statisticsType == CommonConstant.STATISTICS_TYPE_DAY) { // 天
            return Pair.of(DateUtil.addDay(end, -1), end);
        } else if (statisticsType == CommonConstant.STATISTICS_TYPE_MONTH) { //月
            return Pair.of(DateUtil.addMonth(end, -1), end);
        }
        return null;
    }
}
