package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.persistence.Column;
import java.io.Serializable;

/** 实例基本信息出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/4 16:24
 * @menu
 */
public class ProjectDetailVo implements Serializable {
    /**
     * 实例主键
     */
    private Long projectId;
    /**
     * 实例唯一code
     * Code generator automatic generation
     */
    private String projectUniqueCode;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 方案唯一code
     */
    private String planUniqueCode;
    /**
     * 方案ID
     */
    private Long planId;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 版本号
     */
    private Integer dataVersion;
    /**
     * 实施方 0 - 供应商
     */
    private Integer achieveParty;
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String enterpriseName;

    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Integer getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    /**
     * Gets the value of achieveParty. *
     *
     * @return the value of achieveParty
     */
    public Integer getAchieveParty() {
        return achieveParty;
    }

    /**
     * Sets the achieveParty.
     *
     * <p>You can use getAchieveParty() to get the value of achieveParty</p>
     *
     * @param achieveParty achieveParty
     */
    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    /**
     * Gets the value of enterpriseId. *
     *
     * @return the value of enterpriseId
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the enterpriseId.
     *
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p>
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of enterpriseName. *
     *
     * @return the value of enterpriseName
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the enterpriseName.
     *
     * <p>You can use getEnterpriseName() to get the value of enterpriseName</p>
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }
}
