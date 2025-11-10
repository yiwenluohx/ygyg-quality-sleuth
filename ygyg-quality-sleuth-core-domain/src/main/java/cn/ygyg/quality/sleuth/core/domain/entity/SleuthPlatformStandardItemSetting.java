package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_platform_standard_item_setting - SleuthPlatformStandardItemSetting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 14:29
 */
@Table(name = "sleuth_platform_standard_item_setting")
public class SleuthPlatformStandardItemSetting extends BasePo {

    public static final String TABLE_ALIAS = "SleuthPlatformStandardItemSetting";

    /**
     * 平台质量控制标准项配置主见
     * Code generator automatic generation
     */
    @Id
    @Column(name = "platform_standard_item_setting_id")
    private Long platformStandardItemSettingId;
    /**
     * 平台标准项ID
     * Code generator automatic generation
     */
    @Column(name = "platform_standard_item_id")
    private Long platformStandardItemId;
    /**
     * 平台b标准ID
     * Code generator automatic generation
     */
    @Column(name = "platform_standard_id")
    private Long platformStandardId;
    /**
     * 标准值类型:0定量,1定性,2枚举,3判断
     * Code generator automatic generation
     */
    @Column(name = "standard_type")
    private Integer standardType;
    /**
     * 值域类型 0未知 1通用标准 2属性
     * Code generator automatic generation
     */
    @Column(name = "compute_type")
    private Integer computeType;
    /**
     * 质检标准信息
     * Code generator automatic generation
     */
    @Column(name = "standard_item_detail")
    private String standardItemDetail;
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
     * Gets the value of platformStandardItemSettingId.
     *
     * @return the value of platformStandardItemSettingId.
     */
    public Long getPlatformStandardItemSettingId() {
        return platformStandardItemSettingId;
    }

    /**
     * Sets the value of platformStandardItemSettingId.
     *
     * @param platformStandardItemSettingId platformStandardItemSettingId
     */
    public void setPlatformStandardItemSettingId(Long platformStandardItemSettingId) {
        this.platformStandardItemSettingId = platformStandardItemSettingId;
    }

    /**
     * Gets the value of platformStandardItemId.
     *
     * @return the value of platformStandardItemId.
     */
    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    /**
     * Sets the value of platformStandardItemId.
     *
     * @param platformStandardItemId platformStandardItemId
     */
    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }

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
     * Gets the value of standardType.
     *
     * @return the value of standardType.
     */
    public Integer getStandardType() {
        return standardType;
    }

    /**
     * Sets the value of standardType.
     *
     * @param standardType standardType
     */
    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    /**
     * Gets the value of computeType.
     *
     * @return the value of computeType.
     */
    public Integer getComputeType() {
        return computeType;
    }

    /**
     * Sets the value of computeType.
     *
     * @param computeType computeType
     */
    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }

    /**
     * Gets the value of standardItemDetail.
     *
     * @return the value of standardItemDetail.
     */
    public String getStandardItemDetail() {
        return standardItemDetail;
    }

    /**
     * Sets the value of standardItemDetail.
     *
     * @param standardItemDetail standardItemDetail
     */
    public void setStandardItemDetail(String standardItemDetail) {
        this.standardItemDetail = standardItemDetail;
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