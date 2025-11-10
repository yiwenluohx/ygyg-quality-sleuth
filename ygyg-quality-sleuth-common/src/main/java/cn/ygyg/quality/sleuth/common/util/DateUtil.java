package cn.ygyg.quality.sleuth.common.util;

import cn.quality.framework.core.utils.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/16 上午11:41
 * @menu
 */
public class DateUtil extends DateUtils {

    public final static String FMT_DEFAULT_DATA2 = "yyyy年MM月dd日";

    private static Logger logger = LoggerFactory.getLogger(DateUtil.class);

    private static Date DEFAULT_DATE_2020 = DateUtils.parseToDate("2020-01-01 00:00:00", FMT_Y_M_D_HM_POINT);


    public static Date parse(Long second) {
        if (second == null) {
            return DEFAULT_DATE_2020;
        }
        try {
            return new Date(second * 1000);
        } catch (Exception e) {
            logger.error("", e);
            return DEFAULT_DATE_2020;
        }
    }

    public static Date getStartOfDayToDate(Date date) {
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    public static void main(String[] args) {
        getStartOfDayToDate(new Date());
    }

    /**
     * 本地时间日期
     *
     * @param localDateTime 当地日期时间
     * @return {@link Date}
     */
    public static Date localDateTimeToDate(LocalDateTime localDateTime) {
        ZoneId zone = ZoneId.systemDefault();
        Instant instant = localDateTime.atZone(zone).toInstant();
        Date date = Date.from(instant);
        return date;
    }

    /**
     * 本地时间格式化成默认格式
     *
     * @param dateTime 日期时间
     * @return {@link String}
     */
    public static String localDateTimeFormatDefault(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return dateTime.format(DateTimeFormatter.ofPattern(FMT_DEFAULT_DATATIME));
    }

    /**
     * 日期格式化成默认格式
     *
     * @param date 日期时间
     * @return {@link String}
     */
    public static String dateFormatDefault(Date date) {
        if (date == null) return "";
        return format(date, FMT_DEFAULT_DATATIME);
    }
}
