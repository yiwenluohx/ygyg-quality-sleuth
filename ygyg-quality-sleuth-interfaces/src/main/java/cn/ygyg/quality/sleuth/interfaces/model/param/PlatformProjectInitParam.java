package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 上午9:56
 * @menu
 */
public class PlatformProjectInitParam implements Serializable {

    /**
     * 实例ID
     */
    private Long projectId;

    /**
     * 实例code
     */
    private String projectUniqueCode;

    /**
     * 实例名称
     */
    @NotBlank(message = "质控实例名称为空")
    private String projectName;

    /**
     * 类目code
     */
    @NotBlank(message = "类目编码为空")
    private String categoryUniqueCode;

    /**
     * 方案ID
     */
    @NotNull(message = "方案ID为空")
    private Long planId;

    /**
     * 方案code
     */
    @NotBlank(message = "方案编码为空")
    private String planUniqueCode;

    /**
     * 实施方 0 - 供应商
     */
    @NotNull(message = "实施方为空")
    private Integer achieveParty;

    /**
     * 企业ID
     */
    @NotNull(message = "供应商ID为空")
    private Long eid;

    /**
     * Gets the value of projectId. *
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId.
     *
     * <p>You can use getProjectId() to get the value of projectId</p>
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of projectName. *
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName.
     *
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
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
     * Gets the value of planUniqueCode. *
     *
     * @return the value of planUniqueCode
     */
    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    /**
     * Sets the planUniqueCode.
     *
     * <p>You can use getPlanUniqueCode() to get the value of planUniqueCode</p>
     *
     * @param planUniqueCode planUniqueCode
     */
    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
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
     * Gets the value of projectUniqueCode. *
     *
     * @return the value of projectUniqueCode
     */
    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    /**
     * Sets the projectUniqueCode.
     *
     * <p>You can use getProjectUniqueCode() to get the value of projectUniqueCode</p>
     *
     * @param projectUniqueCode projectUniqueCode
     */
    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
    }
}
