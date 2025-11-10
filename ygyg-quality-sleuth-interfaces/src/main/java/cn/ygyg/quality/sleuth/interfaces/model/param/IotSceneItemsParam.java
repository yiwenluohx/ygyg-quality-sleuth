package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/2/23 18:49
 */
public class IotSceneItemsParam implements Serializable {

    @NotNull(message = "类目唯一编码必传")
    private String categoryUniqueCode;
    @NotNull(message = "场景编码")
    private String scenarioCode;

    /**
     * 生产端物联采集 ：PROD_IOT
     * 施工运营安装 ：OPERATION_IOT
     */
    @NotNull(message = "场景类型必传")
    private String sceneType;

    public String getSceneType() {
        return sceneType;
    }

    public void setSceneType(String sceneType) {
        this.sceneType = sceneType;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getScenarioCode() {
        return scenarioCode;
    }

    public void setScenarioCode(String scenarioCode) {
        this.scenarioCode = scenarioCode;
    }
}
