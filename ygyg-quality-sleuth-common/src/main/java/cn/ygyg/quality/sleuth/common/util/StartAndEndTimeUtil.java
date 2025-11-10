package cn.ygyg.quality.sleuth.common.util;

import org.apache.commons.lang3.tuple.Pair;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * 开始和结束日期计算工具类
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/13 15:55
 * @menu 开始和结束日期计算工具类
 */
public class StartAndEndTimeUtil {
    /**
     * 开始和结束时间处理程序
     *
     * @param days 天 默认7天
     * @return {@link Pair}<{@link LocalDateTime}, {@link LocalDateTime}>
     */
    public static Pair<LocalDateTime, LocalDateTime> timeHandler(Integer days) {
        // 计算默认日期
        days = (days == null || days <= 0) ? 6 : days - 1;
        LocalDateTime endTime = LocalDateTime.now().with(LocalTime.MAX);
        LocalDateTime beginTime = endTime.minusDays(days).with(LocalTime.MIN);
        return Pair.of(beginTime, endTime);
    }

    /**
     * 开始和结束时间 字符串格式
     *
     * @param days 天 默认7天
     * @return {@link Pair}<{@link String}, {@link String}>
     */
    public static Pair<String, String> getStringTime(Integer days, String pattern) {
        // 计算默认日期
        days = (days == null || days <= 0 ? 7 : days) - 1;
        LocalDateTime endTime = LocalDateTime.now().with(LocalTime.MAX);
        LocalDateTime beginTime = endTime.minusDays(days).with(LocalTime.MIN);
        return Pair.of(beginTime.format(DateTimeFormatter.ofPattern(pattern)), endTime.format(DateTimeFormatter.ofPattern(pattern)));
    }
}
