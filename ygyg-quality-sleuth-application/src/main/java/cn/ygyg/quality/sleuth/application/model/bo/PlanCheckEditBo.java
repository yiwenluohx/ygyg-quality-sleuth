package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 编辑返回
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/4 19:01
 * @menu 编辑返回
 */
public class PlanCheckEditBo implements Serializable {
    /**
     * 最大版本方案ID
     */
    private Long planId;
    /**
     * 0-待生效，1-已生效，2-待生效，且已有发布的版本
     */
    private Integer state;

    public PlanCheckEditBo(Long planId, Integer state) {
        this.planId = planId;
        this.state = state;
    }

    /**
     * Gets the value of planId. *
     *
     * @return the value of planId
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the planId.
     *
     * <p>You can use getPlanId() to get the value of planId</p>
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    /**
     * Gets the value of state. *
     *
     * @return the value of state
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the state.
     *
     * <p>You can use getState() to get the value of state</p>
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }
}
