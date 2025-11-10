package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/12 11:26 AM
 * @menu
 */
public class ItemDetailValuesDetailVos implements Serializable {

    /**
     * 统计时间
     * Code generator automatic generation
     */
    private String statisticsTime;

    /**
     * 上四位值
     */
    private BigDecimal upFourBit;


    /**
     * 上四位值
     */
    private BigDecimal downFourBit;

    private BigDecimal midFourBit;

    /**
     * 最大值
     * Code generator automatic generation
     */
    private BigDecimal maxValue;
    /**
     * 最小值
     * Code generator automatic generation
     */
    private BigDecimal minValue;

    public String getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public BigDecimal getUpFourBit() {
        return upFourBit;
    }

    public void setUpFourBit(BigDecimal upFourBit) {
        this.upFourBit = upFourBit;
    }

    public BigDecimal getDownFourBit() {
        return downFourBit;
    }

    public void setDownFourBit(BigDecimal downFourBit) {
        this.downFourBit = downFourBit;
    }

    public BigDecimal getMidFourBit() {
        return midFourBit;
    }

    public void setMidFourBit(BigDecimal midFourBit) {
        this.midFourBit = midFourBit;
    }

    public BigDecimal getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(BigDecimal maxValue) {
        this.maxValue = maxValue;
    }

    public BigDecimal getMinValue() {
        return minValue;
    }

    public void setMinValue(BigDecimal minValue) {
        this.minValue = minValue;
    }


}
