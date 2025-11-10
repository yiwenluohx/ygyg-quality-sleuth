package cn.ygyg.quality.sleuth.interfaces.model.vo;

import java.io.Serializable;

/**
 * 编辑返回
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/4 19:01
 * @menu 编辑返回
 */
public class PlanCheckEditVo implements Serializable {

    private Long planId;

    private Integer state;

    public PlanCheckEditVo(Long planId, Integer state) {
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
