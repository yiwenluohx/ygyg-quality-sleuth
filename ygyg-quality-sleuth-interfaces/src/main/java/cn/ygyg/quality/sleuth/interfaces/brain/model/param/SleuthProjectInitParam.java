package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 上午9:56
 * @menu
 */
public class SleuthProjectInitParam {


    /**
     * 实例名称
     */
    private String projectName;

    /**
     * 实例ID
     */
    private Long projectId;

    /**
     * 实例code
     */
    private String projectUniqueCode;

    /**
     *  类目code
     */
    private String categoryUniqueCode;

    /**
     * 方案ID
     */
    private Long planId;

    /**
     * 方案code
     */
    private String planUniqueCode;
    /**
     * 实施方
     */
    private Integer achieveParty;

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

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

    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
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
}
