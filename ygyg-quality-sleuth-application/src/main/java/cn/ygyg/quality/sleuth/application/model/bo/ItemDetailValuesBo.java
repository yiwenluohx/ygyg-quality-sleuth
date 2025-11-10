package cn.ygyg.quality.sleuth.application.model.bo;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/8 10:13 AM
 * @menu
 */
public class ItemDetailValuesBo {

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
    private List<ItemDetailValuesDetailVos> values;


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

    public List<ItemDetailValuesDetailVos> getValues() {
        return values;
    }

    public void setValues(List<ItemDetailValuesDetailVos> values) {
        this.values = values;
    }
}
