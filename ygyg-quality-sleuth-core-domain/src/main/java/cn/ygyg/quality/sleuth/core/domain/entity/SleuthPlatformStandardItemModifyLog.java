package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_platform_standard_item_modify_log - SleuthPlatformStandardItemModifyLog
 *
 * @author songdi
 * @version 1.0.0
 * @date 2023/03/02 15:10
 */
@Table(name = "sleuth_platform_standard_item_modify_log")
public class SleuthPlatformStandardItemModifyLog extends BasePo {

    public static final String TABLE_ALIAS = "SleuthPlatformStandardItemModifyLog";

    /**
     * 主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "modify_log_id")
    private Long modifyLogId;
    /**
     * 项唯一编码
     * Code generator automatic generation
     */
    @Column(name = "item_unique_code")
    private String itemUniqueCode;
    /**
     * 标准Id
     * Code generator automatic generation
     */
    @Column(name = "platform_standard_id")
    private Long platformStandardId;
    /**
     * 标准唯一编码
     * Code generator automatic generation
     */
    @Column(name = "platform_standard_unique_code")
    private String platformStandardUniqueCode;
    /**
     * 修改类型 0新增 1删除 2修改
     * Code generator automatic generation
     */
    @Column(name = "modify_type")
    private Integer modifyType;
    /**
     * 日志信息
     * Code generator automatic generation
     */
    @Column(name = "log_info")
    private String logInfo;
    /**
     * 1已读 0未读
     * Code generator automatic generation
     */
    @Column(name = "read_flag")
    private Integer readFlag;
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
     * Gets the value of modifyLogId.
     *
     * @return the value of modifyLogId.
     */
    public Long getModifyLogId() {
        return modifyLogId;
    }

    /**
     * Sets the value of modifyLogId.
     *
     * @param modifyLogId modifyLogId
     */
    public void setModifyLogId(Long modifyLogId) {
        this.modifyLogId = modifyLogId;
    }

    /**
     * Gets the value of itemUniqueCode.
     *
     * @return the value of itemUniqueCode.
     */
    public String getItemUniqueCode() {
        return itemUniqueCode;
    }

    /**
     * Sets the value of itemUniqueCode.
     *
     * @param itemUniqueCode itemUniqueCode
     */
    public void setItemUniqueCode(String itemUniqueCode) {
        this.itemUniqueCode = itemUniqueCode;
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
     * Gets the value of modifyType.
     *
     * @return the value of modifyType.
     */
    public Integer getModifyType() {
        return modifyType;
    }

    /**
     * Sets the value of modifyType.
     *
     * @param modifyType modifyType
     */
    public void setModifyType(Integer modifyType) {
        this.modifyType = modifyType;
    }

    /**
     * Gets the value of logInfo.
     *
     * @return the value of logInfo.
     */
    public String getLogInfo() {
        return logInfo;
    }

    /**
     * Sets the value of logInfo.
     *
     * @param logInfo logInfo
     */
    public void setLogInfo(String logInfo) {
        this.logInfo = logInfo;
    }

    /**
     * Gets the value of readFlag.
     *
     * @return the value of readFlag.
     */
    public Integer getReadFlag() {
        return readFlag;
    }

    /**
     * Sets the value of readFlag.
     *
     * @param readFlag readFlag
     */
    public void setReadFlag(Integer readFlag) {
        this.readFlag = readFlag;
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