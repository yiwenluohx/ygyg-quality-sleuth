package cn.ygyg.quality.sleuth.interfaces.model.vo;

import java.io.Serializable;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/30 下午12:13
 * @menu
 */
public class PlanNodeSettingUAVo implements Serializable {

    private  Long planNodeSettingId;

    private Integer globalLock;

    public Long getPlanNodeSettingId() {
        return planNodeSettingId;
    }

    public void setPlanNodeSettingId(Long planNodeSettingId) {
        this.planNodeSettingId = planNodeSettingId;
    }

    public Integer getGlobalLock() {
        return globalLock;
    }

    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
    }
}
