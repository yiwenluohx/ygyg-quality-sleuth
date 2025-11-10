package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.Date;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 13:39
 * @menu
 */
public class CheckProjectOverViewBo implements Serializable {
    /**
     * 实例主键
     */
    private Long projectId;
    /**
     * 实例唯一code
     */
    private String projectUniqueCode;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 版本号
     */
    private Integer dataVersion;
    /**
     * 方案状态 0-待生效, 1-已通过, 2-已失效
     */
    private Integer state;
    /**
     * 创建时间
     */
    private String createTime;
    /**
     * 历史质控批次
     */
    private Integer batchCheckCount;

    /**
     * Gets the value of projectId
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId
     * <p>You can use getProjectId() to get the value of projectId</p>
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of projectUniqueCode
     *
     * @return the value of projectUniqueCode
     */
    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    /**
     * Sets the projectUniqueCode
     * <p>You can use getProjectUniqueCode() to get the value of projectUniqueCode</p>
     *
     * @param projectUniqueCode projectUniqueCode
     */
    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
    }

    /**
     * Gets the value of categoryUniqueCode
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of categoryName
     *
     * @return the value of categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Sets the categoryName
     * <p>You can use getCategoryName() to get the value of categoryName</p>
     *
     * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * Gets the value of projectName
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of dataVersion
     *
     * @return the value of dataVersion
     */
    public Integer getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the dataVersion
     * <p>You can use getDataVersion() to get the value of dataVersion</p>
     *
     * @param dataVersion dataVersion
     */
    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    /**
     * Gets the value of state
     *
     * @return the value of state
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the state
     * <p>You can use getState() to get the value of state</p>
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }

    /**
     * Gets the value of createTime
     *
     * @return the value of createTime
     */
    public String getCreateTime() {
        return createTime;
    }

    /**
     * Sets the createTime
     * <p>You can use getCreateTime() to get the value of createTime</p>
     *
     * @param createTime createTime
     */
    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    /**
     * Gets the value of batchCheckCount
     *
     * @return the value of batchCheckCount
     */
    public Integer getBatchCheckCount() {
        return batchCheckCount;
    }

    /**
     * Sets the batchCheckCount
     * <p>You can use getBatchCheckCount() to get the value of batchCheckCount</p>
     *
     * @param batchCheckCount batchCheckCount
     */
    public void setBatchCheckCount(Integer batchCheckCount) {
        this.batchCheckCount = batchCheckCount;
    }
}
