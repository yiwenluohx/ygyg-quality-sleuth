package cn.ygyg.quality.sleuth.application.eventlocal.event;

import org.springframework.context.ApplicationEvent;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/1 14:46
 * @menu 告警规则对应方案质控项变动事件
 */
public class WarnConfigChangeEvent extends ApplicationEvent {

    /**
     * 方案id
     */
    private Long planId;

    /**
     * 方案code
     */
    private String planUniqueCode;

    /**
     * Gets the value of planUniqueCode
     *
     * @return the value of planUniqueCode
     */
    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    /**
     * Sets the planUniqueCode
     * <p>You can use getPlanUniqueCode() to get the value of planUniqueCode</p>
     *
     * @param planUniqueCode planUniqueCode
     */
    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    /**
     * Gets the value of planId
     *
     * @return the value of planId
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the planId
     * <p>You can use getPlanId() to get the value of planId</p>
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public WarnConfigChangeEvent(Object source, Long planId, String planUniqueCode) {
        super(source);
        this.planId = planId;
        this.planUniqueCode = planUniqueCode;
    }

}
