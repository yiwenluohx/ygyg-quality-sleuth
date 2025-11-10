package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 企业质量问题数量对象
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 */
public class EntEventRateBo implements Serializable {
    /**
     * 质量问题等级
     */
    private String eventLevel;

    /**
     * 质量问题数量
     */
    private Integer eventCount;

    /**
     * 问题占比
     */
    private BigDecimal eventRate;

    public String getEventLevel() {
        return eventLevel;
    }

    public void setEventLevel(String eventLevel) {
        this.eventLevel = eventLevel;
    }

    public Integer getEventCount() {
        return eventCount;
    }

    public void setEventCount(Integer eventCount) {
        this.eventCount = eventCount;
    }

    public BigDecimal getEventRate() {
        return eventRate;
    }

    public void setEventRate(BigDecimal eventRate) {
        this.eventRate = eventRate;
    }
}
