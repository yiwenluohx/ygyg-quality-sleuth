package cn.ygyg.quality.sleuth.interfaces.model.param;

import java.io.Serializable;

/**
 * iot场景下实测项参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/2/23 14:15
 */
public class ScenarioItemsParam implements Serializable {
    /**
     * 类目编码
     */
    private String categoryUniqueCode;
    /**
     * 场景编码
     */
    private String qualityControlScenarioType;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getQualityControlScenarioType() {
        return qualityControlScenarioType;
    }

    public void setQualityControlScenarioType(String qualityControlScenarioType) {
        this.qualityControlScenarioType = qualityControlScenarioType;
    }
}
