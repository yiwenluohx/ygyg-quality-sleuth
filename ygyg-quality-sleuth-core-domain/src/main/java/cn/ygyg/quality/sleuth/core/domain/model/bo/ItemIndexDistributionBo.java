package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 指标分布 折线图
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/7 13:44
 * @menu 指标分布 折线图
 */
public class ItemIndexDistributionBo implements Serializable {
    /**
     * ennCode
     */
    private String ennCode;

    /**
     * 实测值
     */
    private String actualValue;

    /**
     * 单位
     */
    private String dataUnit;
    /**
     * 规则
     */
    private String ruleConfig;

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

    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public String getRuleConfig() {
        return ruleConfig;
    }

    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
    }
}
