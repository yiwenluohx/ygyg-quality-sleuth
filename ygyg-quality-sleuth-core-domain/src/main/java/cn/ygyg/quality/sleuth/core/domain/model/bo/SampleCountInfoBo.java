package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.Date;

/**
 * 质控项样品总数和不合格数
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/11 21:04
 * @menu 质控项样品总数和不合格数
 */
public class SampleCountInfoBo implements Serializable {
    /**
     * 实例项ID
     */
    private Long projectNodeSettingId;
    /**
     * 样本总数
     */
    private Integer sampleCount;
    /**
     * 不合格数
     */
    private Integer badCount;
    /**
     * 日期
     */
    private Date lastDate;
    /**
     * 日期
     */
    private Date createTime;

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public Integer getSampleCount() {
        return sampleCount;
    }

    public void setSampleCount(Integer sampleCount) {
        this.sampleCount = sampleCount;
    }

    public Integer getBadCount() {
        return badCount;
    }

    public void setBadCount(Integer badCount) {
        this.badCount = badCount;
    }

    public Date getLastDate() {
        return lastDate;
    }

    public void setLastDate(Date lastDate) {
        this.lastDate = lastDate;
    }
}
