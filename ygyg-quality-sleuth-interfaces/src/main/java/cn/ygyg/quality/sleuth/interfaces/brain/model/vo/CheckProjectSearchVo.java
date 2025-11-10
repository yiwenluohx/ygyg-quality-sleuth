package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.persistence.Column;
import javax.persistence.Id;
import java.util.Date;

/**
 * 实例列表出参
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/3 18:07
 * @menu
 */
public class CheckProjectSearchVo {
    /**
     * 实例主键
     * Code generator automatic generation
     */
    private Long projectId;
    /**
     * 实例唯一code
     * Code generator automatic generation
     */
    private String projectUniqueCode;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 实例名称
     * Code generator automatic generation
     */
    private String projectName;
    /**
     * 版本号
     * Code generator automatic generation
     */
    private Integer dataVersion;
    /**
     * 方案状态 0-待生效, 1-已通过, 2-已失效
     * Code generator automatic generation
     */
    private Integer state;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    private String createTime;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    private String enterpriseName;
    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 已部署生产批次量
     */
    private Integer deployCount;
    /**
     * 实施方 0 - 供应商
     */
    private Integer achieveParty;
    /**
     * 授权状态 0未授权 1已授权
     */
    private Integer authStatus;

    public Integer getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(Integer authStatus) {
        this.authStatus = authStatus;
    }

    public Integer getDeployCount() {
        return deployCount;
    }

    public void setDeployCount(Integer deployCount) {
        this.deployCount = deployCount;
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

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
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
}
