package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_platform_standard - SleuthPlatformStandard
 *
 * @author 86136
 * @version 1.0.0
 * @date 2022/11/11 18:49
 */
@Table(name = "sleuth_platform_standard")
public class SleuthPlatformStandard extends BasePo {

    public static final String TABLE_ALIAS = "SleuthPlatformStandard";

    /**
     * 平台质量控制标准主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "platform_standard_id")
    private Long platformStandardId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 标准名称
     * Code generator automatic generation
     */
    @Column(name = "standard_name")
    private String standardName;
    /**
     * 平台标准唯一code
     * Code generator automatic generation
     */
    @Column(name = "platform_standard_unique_code")
    private String platformStandardUniqueCode;
    /**
     * 
     * Code generator automatic generation
     */
    @Column(name = "check_file_ids")
    private String checkFileIds;
    /**
     * 影响范围 0全平台 1企业 2企业组
     * Code generator automatic generation
     */
    @Column(name = "scope")
    private Integer scope;
    /**
     * 发布日期
     * Code generator automatic generation
     */
    @Column(name = "publish_date")
    private Date publishDate;
    /**
     * 生效日期
     * Code generator automatic generation
     */
    @Column(name = "effective_date")
    private Date effectiveDate;
    /**
     * 版本号
     * Code generator automatic generation
     */
    @Column(name = "data_version")
    private Integer dataVersion;
    /**
     * 是否最新版本 1最新版本
     * Code generator automatic generation
     */
    @Column(name = "latest_flag")
    private Integer latestFlag;
    /**
     * 标准状态  0 待发布 1待生效 2已生效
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
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
    /**
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;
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
     * Gets the value of platformStandardId.
     *
     * @return the value of platformStandardId.
     */
    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    /**
     * Sets the value of platformStandardId.
     *
     * @param platformStandardId platformStandardId
     */
    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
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
     * Gets the value of standardName.
     *
     * @return the value of standardName.
     */
    public String getStandardName() {
        return standardName;
    }

    /**
     * Sets the value of standardName.
     *
     * @param standardName standardName
     */
    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    /**
     * Gets the value of platformStandardUniqueCode.
     *
     * @return the value of platformStandardUniqueCode.
     */
    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    /**
     * Sets the value of platformStandardUniqueCode.
     *
     * @param platformStandardUniqueCode platformStandardUniqueCode
     */
    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }

    /**
     * Gets the value of checkFileIds.
     *
     * @return the value of checkFileIds.
     */
    public String getCheckFileIds() {
        return checkFileIds;
    }

    /**
     * Sets the value of checkFileIds.
     *
     * @param checkFileIds checkFileIds
     */
    public void setCheckFileIds(String checkFileIds) {
        this.checkFileIds = checkFileIds;
    }

    /**
     * Gets the value of scope.
     *
     * @return the value of scope.
     */
    public Integer getScope() {
        return scope;
    }

    /**
     * Sets the value of scope.
     *
     * @param scope scope
     */
    public void setScope(Integer scope) {
        this.scope = scope;
    }

    /**
     * Gets the value of publishDate.
     *
     * @return the value of publishDate.
     */
    public Date getPublishDate() {
        return publishDate;
    }

    /**
     * Sets the value of publishDate.
     *
     * @param publishDate publishDate
     */
    public void setPublishDate(Date publishDate) {
        this.publishDate = publishDate;
    }

    /**
     * Gets the value of effectiveDate.
     *
     * @return the value of effectiveDate.
     */
    public Date getEffectiveDate() {
        return effectiveDate;
    }

    /**
     * Sets the value of effectiveDate.
     *
     * @param effectiveDate effectiveDate
     */
    public void setEffectiveDate(Date effectiveDate) {
        this.effectiveDate = effectiveDate;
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