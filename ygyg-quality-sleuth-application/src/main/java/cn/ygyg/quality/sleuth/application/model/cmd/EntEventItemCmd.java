package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 企业质量事件列表查询参数对象
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 */
public class EntEventItemCmd implements Serializable {
    /**
     * 页面大小
     */
    private Integer pageSize = 20;

    /**
     * 书页编号
     */
    private Integer pageNum = 1;
    /**
     * 企业ID
     */
    private Long enterpriseId;

    /**
     * 类目唯一编码集合
     */
    private List<String> categoryUniqueCodes;
    /**
     * 开始时间
     */
    private Date startTime;

    /**
     * 结束时间
     */
    private Date endTime;

    /**
     * 事件级别
     */
    private String eventLevel;

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getEventLevel() {
        return eventLevel;
    }

    public void setEventLevel(String eventLevel) {
        this.eventLevel = eventLevel;
    }
}
