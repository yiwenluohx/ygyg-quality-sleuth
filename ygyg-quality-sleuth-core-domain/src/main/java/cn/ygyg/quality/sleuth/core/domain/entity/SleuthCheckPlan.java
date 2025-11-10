package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_plan - SleuthCheckPlan
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/30 15:31
 */
@Table(name = "sleuth_check_plan")
public class SleuthCheckPlan extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckPlan";

    /**
     * 方案主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "plan_id")
    private Long planId;
    /**
     * 标准唯一code
     * Code generator automatic generation
     */
    @Column(name = "standard_unique_code")
    private String standardUniqueCode;
    /**
     * 标准表主键
     * Code generator automatic generation
     */
    @Column(name = "standard_id")
    private Long standardId;
    /**
     * 标准名称
     * Code generator automatic generation
     */
    @Column(name = "standard_name")
    private String standardName;
    /**
     * 方案名称
     * Code generator automatic generation
     */
    @Column(name = "plan_name")
    private String planName;
    /**
     * 方案唯一CODE
     * Code generator automatic generation
     */
    @Column(name = "plan_unique_code")
    private String planUniqueCode;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 行业标签code
     * Code generator automatic generation
     */
    @Column(name = "biz_tag_code")
    private String bizTagCode;
    /**
     * 行业标签名称
     * Code generator automatic generation
     */
    @Column(name = "biz_tag_name")
    private String bizTagName;
    /**
     * 场景标签
     * Code generator automatic generation
     */
    @Column(name = "scene_tag")
    private String sceneTag;
    /**
     * 模版ID
     * Code generator automatic generation
     */
    @Column(name = "template_id")
    private Long templateId;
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
     * Gets the value of standardUniqueCode.
     *
     * @return the value of standardUniqueCode.
     */
    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    /**
     * Sets the value of standardUniqueCode.
     *
     * @param standardUniqueCode standardUniqueCode
     */
    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }

    /**
     * Gets the value of standardId.
     *
     * @return the value of standardId.
     */
    public Long getStandardId() {
        return standardId;
    }

    /**
     * Sets the value of standardId.
     *
     * @param standardId standardId
     */
    public void setStandardId(Long standardId) {
        this.standardId = standardId;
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
     * Gets the value of planName.
     *
     * @return the value of planName.
     */
    public String getPlanName() {
        return planName;
    }

    /**
     * Sets the value of planName.
     *
     * @param planName planName
     */
    public void setPlanName(String planName) {
        this.planName = planName;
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
     * Gets the value of bizTagCode.
     *
     * @return the value of bizTagCode.
     */
    public String getBizTagCode() {
        return bizTagCode;
    }

    /**
     * Sets the value of bizTagCode.
     *
     * @param bizTagCode bizTagCode
     */
    public void setBizTagCode(String bizTagCode) {
        this.bizTagCode = bizTagCode;
    }

    /**
     * Gets the value of bizTagName.
     *
     * @return the value of bizTagName.
     */
    public String getBizTagName() {
        return bizTagName;
    }

    /**
     * Sets the value of bizTagName.
     *
     * @param bizTagName bizTagName
     */
    public void setBizTagName(String bizTagName) {
        this.bizTagName = bizTagName;
    }

    /**
     * Gets the value of sceneTag.
     *
     * @return the value of sceneTag.
     */
    public String getSceneTag() {
        return sceneTag;
    }

    /**
     * Sets the value of sceneTag.
     *
     * @param sceneTag sceneTag
     */
    public void setSceneTag(String sceneTag) {
        this.sceneTag = sceneTag;
    }

    /**
     * Gets the value of templateId.
     *
     * @return the value of templateId.
     */
    public Long getTemplateId() {
        return templateId;
    }

    /**
     * Sets the value of templateId.
     *
     * @param templateId templateId
     */
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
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