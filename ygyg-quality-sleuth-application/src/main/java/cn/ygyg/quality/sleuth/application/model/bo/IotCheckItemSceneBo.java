package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/2/23 19:43
 */
public class IotCheckItemSceneBo implements Serializable {

    private String categoryUniqueCode;

    private String qualityControlScenarioCode;

    private String qualityControlScenarioName;

    private String checkItem;

    private String checkCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getQualityControlScenarioCode() {
        return qualityControlScenarioCode;
    }

    public void setQualityControlScenarioCode(String qualityControlScenarioCode) {
        this.qualityControlScenarioCode = qualityControlScenarioCode;
    }

    public String getQualityControlScenarioName() {
        return qualityControlScenarioName;
    }

    public void setQualityControlScenarioName(String qualityControlScenarioName) {
        this.qualityControlScenarioName = qualityControlScenarioName;
    }

    public String getCheckItem() {
        return checkItem;
    }

    public void setCheckItem(String checkItem) {
        this.checkItem = checkItem;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }
}
