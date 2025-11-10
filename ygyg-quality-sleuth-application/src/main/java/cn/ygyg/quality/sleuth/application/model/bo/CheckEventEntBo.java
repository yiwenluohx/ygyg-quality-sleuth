package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 14:32
 * @menu
 */
public class CheckEventEntBo {
    private Long enterpriseId;
    private Integer eventCount;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getEventCount() {
        return eventCount;
    }

    public void setEventCount(Integer eventCount) {
        this.eventCount = eventCount;
    }
}
