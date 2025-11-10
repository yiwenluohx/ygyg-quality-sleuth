package cn.ygyg.quality.sleuth.common.constant;

import java.math.BigDecimal;

/**
 * ClassName: CommonConstant
 * Description: 系统常量
 * Author: songdi
 * Date: 2021/12/18 下午12:59
 * History:
 * <author>          <time>          <version>          <desc>
 * songdi            2021/12/18          1.0
 */
public interface CommonConstant {

    /**
     * 最小值
     */
    BigDecimal min = new BigDecimal("-9999999.99999");

    /**
     * 最大值
     */
    BigDecimal max = new BigDecimal("9999999.99999");

    /**
     * ql表达式保留位数
     */
    int decimal_place = 5;

    /**
     * 已选择
     */
    int SELECTED = 0;

    /**
     * 未选择
     */
    int NOT_SELECTED = 1;


    /**
     * 时间断
     */
    int STATISTICS_TYPE_TIME = 2;

    /**
     * 天
     */
    int STATISTICS_TYPE_DAY = 0;

    /**
     * 月
     */
    int STATISTICS_TYPE_MONTH = 1;
}
