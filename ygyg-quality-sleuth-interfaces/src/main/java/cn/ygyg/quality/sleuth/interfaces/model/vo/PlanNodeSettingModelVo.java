package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingModelCmd;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlanNodeSettingModelParam;

import java.io.Serializable;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午4:59
 * @menu
 */
public class PlanNodeSettingModelVo extends PlanNodeSettingModelCmd implements Serializable {


    private String achievePartyName;

    public String getAchievePartyName() {
        return achievePartyName;
    }

    public void setAchievePartyName(String achievePartyName) {
        this.achievePartyName = achievePartyName;
    }
}
