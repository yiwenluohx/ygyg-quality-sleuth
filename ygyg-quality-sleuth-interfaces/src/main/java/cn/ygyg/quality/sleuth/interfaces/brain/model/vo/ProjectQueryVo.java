package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * 获取企业类目下的实例列表出参
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/15 22:03
 * @menu 获取企业类目下的实例列表出参
 */
public class ProjectQueryVo implements Serializable {

    /** 项目id */
    private Long projectId;

    /** 项目名称 */
    private String projectName;

    private Long planId;

    /** 计划名称 */
    private String planName;

    /** 版本 */
    private Integer version;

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
     * Gets the value of planName. *
     *
     * @return the value of planName
     */
    public String getPlanName() {
        return planName;
    }

    /**
     * Sets the planName.
     *
     * <p>You can use getPlanName() to get the value of planName</p>
     *
     * @param planName planName
     */
    public void setPlanName(String planName) {
        this.planName = planName;
    }

    /**
     * Gets the value of version. *
     *
     * @return the value of version
     */
    public Integer getVersion() {
        return version;
    }

    /**
     * Sets the version.
     *
     * <p>You can use getVersion() to get the value of version</p>
     *
     * @param version version
     */
    public void setVersion(Integer version) {
        this.version = version;
    }
}
