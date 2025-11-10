package cn.ygyg.quality.sleuth.application.model.cmd;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 上午9:56
 * @menu
 */
public class SleuthProjectInitCmd {

    private String projectName;

    private Long projectId;

    private String projectUniqueCode;

    private String categoryUniqueCode;

    private Long planId;

    private String planUniqueCode;

    /**
     * 实施方
     */
    private Integer achieveParty;
    /**
     * 企业ID
     */
    private Long eid;


    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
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


    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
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
}
