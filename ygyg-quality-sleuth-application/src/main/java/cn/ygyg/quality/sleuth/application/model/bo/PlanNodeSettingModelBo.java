package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingModelCmd;

import java.io.Serializable;

/**
 * 方案模块详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/27 14:05
 */
public class PlanNodeSettingModelBo extends PlanNodeSettingModelCmd implements Serializable {

    private String achievePartyName;

    public String getAchievePartyName() {
        return achievePartyName;
    }

    public void setAchievePartyName(String achievePartyName) {
        this.achievePartyName = achievePartyName;
    }
}
