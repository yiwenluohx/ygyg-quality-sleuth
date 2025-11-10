package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午1:39
 * @menu
 */
public class RationSetting {


    /**
     * 检测次数规则 0任一  1全部
     */
    private Integer checkNumRule;

    /**
     * 数据单位
     */
    private String dataUnit;

    /**
     * 单位
     */
    private String dataUnitName;


    /**
     * 小数点几位
     */
    private Integer decimalPlace;


    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public String getDataUnitName() {
        return dataUnitName;
    }

    public void setDataUnitName(String dataUnitName) {
        this.dataUnitName = dataUnitName;
    }

    public Integer getDecimalPlace() {
        return decimalPlace;
    }

    public void setDecimalPlace(Integer decimalPlace) {
        this.decimalPlace = decimalPlace;
    }


    public Integer getCheckNumRule() {
        return checkNumRule;
    }

    public void setCheckNumRule(Integer checkNumRule) {
        this.checkNumRule = checkNumRule;
    }
}
