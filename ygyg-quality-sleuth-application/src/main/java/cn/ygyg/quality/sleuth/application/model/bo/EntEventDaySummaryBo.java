package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 企业质量问题数量对象
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 */
public class EntEventDaySummaryBo implements Serializable {
    /**
     * 日期时间，年月日
     */
    private String dateTime;

    /**
     * 质量问题数量
     */
    private Integer eventCount;

    public String getDateTime() {
        return dateTime;
    }

    public void setDateTime(String dateTime) {
        this.dateTime = dateTime;
    }

    public Integer getEventCount() {
        return eventCount;
    }

    public void setEventCount(Integer eventCount) {
        this.eventCount = eventCount;
    }
}
