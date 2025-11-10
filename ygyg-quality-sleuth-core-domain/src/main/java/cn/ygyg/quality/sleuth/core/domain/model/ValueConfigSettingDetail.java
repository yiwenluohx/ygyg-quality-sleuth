package cn.ygyg.quality.sleuth.core.domain.model;

import java.math.BigDecimal;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/7 6:06 PM
 * @menu
 */
public class ValueConfigSettingDetail {

    /**
     * 单位i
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

    public BigDecimal getMin() {
        return min;
    }

    public void setMin(BigDecimal min) {
        this.min = min;
    }

    public int getMaxBorder() {
        return maxBorder;
    }

    public void setMaxBorder(int maxBorder) {
        this.maxBorder = maxBorder;
    }


    public int getMinBorder() {
        return minBorder;
    }

    public void setMinBorder(int minBorder) {
        this.minBorder = minBorder;
    }
}
