package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 指标分布 折线图
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/7 13:44
 * @menu 指标分布 折线图
 */
public class ItemIndexDistributionVo implements Serializable {

    /**
     * 数值信息
     */
    private List<EnnCodeActualValue> values;
    /**
     * 单位
     */
    private String dataUnit;


    /**
     * 最大值
     */
    private BigDecimal max;

    /**
     * 最小值
     */
    private BigDecimal min;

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

    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public List<EnnCodeActualValue> getValues() {
        return values;
    }

    public void setValues(List<EnnCodeActualValue> values) {
        this.values = values;
    }

    public static class EnnCodeActualValue{
        /**
         * ennCode
         */
        private String ennCode;

        /**
         * 实测值
         */
        private String actualValue;

        public String getEnnCode() {
            return ennCode;
        }

        public void setEnnCode(String ennCode) {
            this.ennCode = ennCode;
        }

        public String getActualValue() {
            return actualValue;
        }

        public void setActualValue(String actualValue) {
            this.actualValue = actualValue;
        }
    }
}
