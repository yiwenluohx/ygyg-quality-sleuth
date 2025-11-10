package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project - SleuthCheckProject
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2023/03/14 15:41
 */
@Table(name = "sleuth_check_project")
public class SleuthCheckProject extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckProject";

    /**
     * 实例主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "project_id")
    private Long projectId;
    /**
     * 实例唯一code
     * Code generator automatic generation
     */
    @Column(name = "project_unique_code")
    private String projectUniqueCode;
    /**
     * 方案唯一code
     * Code generator automatic generation
     */
    @Column(name = "plan_unique_code")
    private String planUniqueCode;
    /**
     * 方案ID
     * Code generator automatic generation
     */
    @Column(name = "plan_id")
    private Long planId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 实例名称
     * Code generator automatic generation
     */
    @Column(name = "project_name")
    private String projectName;
    /**
     * 实施方 0供应商
     * Code generator automatic generation
     */
    @Column(name = "achieve_party")
    private Integer achieveParty;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 发布时间
     * Code generator automatic generation
     */
    @Column(name = "publish_time")
    private Date publishTime;
    /**
     * 版本号
     * Code generator automatic generation
     */
    @Column(name = "data_version")
    private Integer dataVersion;
    /**
     * 是否最新版本
     * Code generator automatic generation
     */
    @Column(name = "latest_flag")
    private Integer latestFlag;
    /**
     * 方案状态 0-待生效, 1-已通过, 2-已失效
     * Code generator automatic generation
     */
    @Column(name = "state")
    private Integer state;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 全局锁
     * Code generator automatic generation
     */
    @Column(name = "global_lock")
    private Integer globalLock;
    /**
     * 创建人用户ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_user_id")
    private Long createByUserId;
    /**
     * 创建人企业ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_enterprise_id")
    private Long createByEnterpriseId;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
    /**
     * 更新人用户ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_user_id")
    private Long updateByUserId;
    /**
     * 更新人企业ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_enterprise_id")
    private Long updateByEnterpriseId;
    /**
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;

    /**
     * Gets the value of projectId.
     *
     * @return the value of projectId.
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the value of projectId.
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of projectUniqueCode.
     *
     * @return the value of projectUniqueCode.
     */
    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    /**
     * Sets the value of projectUniqueCode.
     *
     * @param projectUniqueCode projectUniqueCode
     */
    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
    }

    /**
     * Gets the value of planUniqueCode.
     *
     * @return the value of planUniqueCode.
     */
    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    /**
     * Sets the value of planUniqueCode.
     *
     * @param planUniqueCode planUniqueCode
     */
    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    /**
     * Gets the value of planId.
     *
     * @return the value of planId.
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the value of planId.
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode.
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the value of categoryUniqueCode.
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of projectName.
     *
     * @return the value of projectName.
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the value of projectName.
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of achieveParty.
     *
     * @return the value of achieveParty.
     */
    public Integer getAchieveParty() {
        return achieveParty;
    }

    /**
     * Sets the value of achieveParty.
     *
     * @param achieveParty achieveParty
     */
    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    /**
     * Gets the value of enterpriseId.
     *
     * @return the value of enterpriseId.
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the value of enterpriseId.
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of publishTime.
     *
     * @return the value of publishTime.
     */
    public Date getPublishTime() {
        return publishTime;
    }

    /**
     * Sets the value of publishTime.
     *
     * @param publishTime publishTime
     */
    public void setPublishTime(Date publishTime) {
        this.publishTime = publishTime;
    }

    /**
     * Gets the value of dataVersion.
     *
     * @return the value of dataVersion.
     */
    public Integer getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the value of dataVersion.
     *
     * @param dataVersion dataVersion
     */
    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    /**
     * Gets the value of latestFlag.
     *
     * @return the value of latestFlag.
     */
    public Integer getLatestFlag() {
        return latestFlag;
    }

    /**
     * Sets the value of latestFlag.
     *
     * @param latestFlag latestFlag
     */
    public void setLatestFlag(Integer latestFlag) {
        this.latestFlag = latestFlag;
    }

    /**
     * Gets the value of state.
     *
     * @return the value of state.
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the value of state.
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }

    /**
     * Gets the value of deleteFlag.
     *
     * @return the value of deleteFlag.
     */
    public Integer getDeleteFlag() {
        return deleteFlag;
    }

    /**
     * Sets the value of deleteFlag.
     *
     * @param deleteFlag deleteFlag
     */
    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

    /**
     * Gets the value of globalLock.
     *
     * @return the value of globalLock.
     */
    public Integer getGlobalLock() {
        return globalLock;
    }

    /**
     * Sets the value of globalLock.
     *
     * @param globalLock globalLock
     */
    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
    }

    /**
     * Gets the value of createByUserId.
     *
     * @return the value of createByUserId.
     */
    public Long getCreateByUserId() {
        return createByUserId;
    }

    /**
     * Sets the value of createByUserId.
     *
     * @param createByUserId createByUserId
     */
    public void setCreateByUserId(Long createByUserId) {
        this.createByUserId = createByUserId;
    }

    /**
     * Gets the value of createByEnterpriseId.
     *
     * @return the value of createByEnterpriseId.
     */
    public Long getCreateByEnterpriseId() {
        return createByEnterpriseId;
    }

    /**
     * Sets the value of createByEnterpriseId.
     *
     * @param createByEnterpriseId createByEnterpriseId
     */
    public void setCreateByEnterpriseId(Long createByEnterpriseId) {
        this.createByEnterpriseId = createByEnterpriseId;
    }

    /**
     * Gets the value of createTime.
     *
     * @return the value of createTime.
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the value of createTime.
     *
     * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * Gets the value of updateByUserId.
     *
     * @return the value of updateByUserId.
     */
    public Long getUpdateByUserId() {
        return updateByUserId;
    }

    /**
     * Sets the value of updateByUserId.
     *
     * @param updateByUserId updateByUserId
     */
    public void setUpdateByUserId(Long updateByUserId) {
        this.updateByUserId = updateByUserId;
    }

    /**
     * Gets the value of updateByEnterpriseId.
     *
     * @return the value of updateByEnterpriseId.
     */
    public Long getUpdateByEnterpriseId() {
        return updateByEnterpriseId;
    }

    /**
     * Sets the value of updateByEnterpriseId.
     *
     * @param updateByEnterpriseId updateByEnterpriseId
     */
    public void setUpdateByEnterpriseId(Long updateByEnterpriseId) {
        this.updateByEnterpriseId = updateByEnterpriseId;
    }

    /**
     * Gets the value of updateTime.
     *
     * @return the value of updateTime.
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * Sets the value of updateTime.
     *
     * @param updateTime updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }


    /**
     * Code generator automatic generation
     */
	@Override
    public String toString()
    {
        return JSON.toJSONString(this);
    }

    /**
     * Code generator automatic generation
     */
    @Override
    public String toLog() {
        return JSON.toJSONString(this);
    }
}