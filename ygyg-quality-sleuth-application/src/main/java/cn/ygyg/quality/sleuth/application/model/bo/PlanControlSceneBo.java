package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 物联检测项所属场景
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/2/23 11:11
 */
public class PlanControlSceneBo implements Serializable {

    private String scenarioCode;

    private String scenarioName;

    public String getScenarioCode() {
        return scenarioCode;
    }

    public void setScenarioCode(String scenarioCode) {
        this.scenarioCode = scenarioCode;
    }

    public String getScenarioName() {
        return scenarioName;
    }

    public void setScenarioName(String scenarioName) {
        this.scenarioName = scenarioName;
    }
}
