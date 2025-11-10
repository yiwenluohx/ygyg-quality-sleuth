package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import javax.persistence.Column;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 企业标准申请分页列表cmd
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 10:50
 * @menu 企业标准申请分页列表cmd
 */
public class EnterpriseStandardApplyPageCmd extends PagerModel implements Serializable {

    /**
     * 申请名称
     */
    private String applyName;
    /**
     * 申请编码
     */
    private String applyCode;
    /**
     * 申请状态 1-已提交，2-已受理，3-已反馈
     */
    private Integer applyState;
    /** 一类独特代码 */
    private String categoryUniqueCode;
    /** 开始日期 */
    private LocalDate startDate;
    /** 结束日期 */
    private LocalDate endDate;
    /**
     * 企业ID
     */
    private Long eid;

    /**
     * 排序 创建时间
     * 0 倒序  1 正序
     */
    private int sortCreateTime;

    /**
     * Gets the value of applyName. *
     *
     * @return the value of applyName
     */
    public String getApplyName() {
        return applyName;
    }

    /**
     * Sets the applyName.
     *
     * <p>You can use getApplyName() to get the value of applyName</p>
     *
     * @param applyName applyName
     */
    public void setApplyName(String applyName) {
        this.applyName = applyName;
    }

    /**
     * Gets the value of categoryUniqueCode. *
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode.
     *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of startDate. *
     *
     * @return the value of startDate
     */
    public LocalDate getStartDate() {
        return startDate;
    }

    /**
     * Sets the startDate.
     *
     * <p>You can use getStartDate() to get the value of startDate</p>
     *
     * @param startDate startDate
     */
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    /**
     * Gets the value of endDate. *
     *
     * @return the value of endDate
     */
    public LocalDate getEndDate() {
        return endDate;
    }

    /**
     * Sets the endDate.
     *
     * <p>You can use getEndDate() to get the value of endDate</p>
     *
     * @param endDate endDate
     */
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the value of applyCode. *
     *
     * @return the value of applyCode
     */
    public String getApplyCode() {
        return applyCode;
    }

    /**
     * Sets the applyCode.
     *
     * <p>You can use getApplyCode() to get the value of applyCode</p>
     *
     * @param applyCode applyCode
     */
    public void setApplyCode(String applyCode) {
        this.applyCode = applyCode;
    }

    /**
     * Gets the value of eid. *
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid.
     *
     * <p>You can use getEid() to get the value of eid</p>
     *
     * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }

    /**
     * Gets the value of applyState. *
     *
     * @return the value of applyState
     */
    public Integer getApplyState() {
        return applyState;
    }

    /**
     * Sets the applyState.
     *
     * <p>You can use getApplyState() to get the value of applyState</p>
     *
     * @param applyState applyState
     */
    public void setApplyState(Integer applyState) {
        this.applyState = applyState;
    }

    /**
     * Gets the value of sortCreateTime. *
     *
     * @return the value of sortCreateTime
     */
    public int getSortCreateTime() {
        return sortCreateTime;
    }

    /**
     * Sets the sortCreateTime.
     *
     * <p>You can use getSortCreateTime() to get the value of sortCreateTime</p>
     *
     * @param sortCreateTime sortCreateTime
     */
    public void setSortCreateTime(int sortCreateTime) {
        this.sortCreateTime = sortCreateTime;
    }
}
