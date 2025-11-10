package cn.ygyg.quality.sleuth.interfaces.model.vo;

import java.io.Serializable;
import java.util.Date;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/27 15:15
 */
public class LinkedProjectInfoVo implements Serializable {
    /**
     * 方案 id
     */
    private Long planId;
    /**
     * 方案唯一编码
     */
    private String planUniqueCode;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 实例唯一编码
     */
    private String projectUniqueCode;
    /**
     * 供应商名称
     */
    private String enterpriseName;

    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 发布时间
     */
    private Date publishTime;
    /**
     * 状态 1--已生效，2--已失效
     */
    private Integer state;
    /**
     * 是否授权
     */
    private Boolean authed;

    public Boolean getAuthed() {
        return authed;
    }

    public void setAuthed(Boolean authed) {
        this.authed = authed;
    }


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Date getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(Date publishTime) {
        this.publishTime = publishTime;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }
}
