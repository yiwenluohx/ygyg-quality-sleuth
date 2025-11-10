package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/8 10:13 AM
 * @menu
 */
public class ItemDetailValuesVo implements Serializable {

    private String itemDetailName;


    /**
     * 平均数
     * Code generator automatic generation
     */
    private BigDecimal averageValue;

    /**
     * 单位
     */
    private String dataUnitName;

    /**
     * 单位
     */
    private String dataUnit;

    /**
     * 最大值
     */
    private BigDecimal max;
    /**
     * 是否包含
     */
    private int maxBorder;
    /**
     * 最小值
     */
    private BigDecimal min ;

    /**
     * 是否包含
     */
    private int minBorder;

    /**
     * 值
     */
    private List<Values> values;

    static public class Values{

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


    public String getItemDetailName() {
        return itemDetailName;
    }

    public void setItemDetailName(String itemDetailName) {
        this.itemDetailName = itemDetailName;
    }

    public BigDecimal getAverageValue() {
        return averageValue;
    }

    public void setAverageValue(BigDecimal averageValue) {
        this.averageValue = averageValue;
    }

    public String getDataUnitName() {
        return dataUnitName;
    }

    public void setDataUnitName(String dataUnitName) {
        this.dataUnitName = dataUnitName;
    }

    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public BigDecimal getMax() {
        return max;
    }

    public void setMax(BigDecimal max) {
        this.max = max;
    }

    public int getMaxBorder() {
        return maxBorder;
    }

    public void setMaxBorder(int maxBorder) {
        this.maxBorder = maxBorder;
    }

    public BigDecimal getMin() {
        return min;
    }

    public void setMin(BigDecimal min) {
        this.min = min;
    }

    public int getMinBorder() {
        return minBorder;
    }

    public void setMinBorder(int minBorder) {
        this.minBorder = minBorder;
    }

    public List<Values> getValues() {
        return values;
    }

    public void setValues(List<Values> values) {
        this.values = values;
    }
}
