package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_platform_standard_item - SleuthPlatformStandardItem
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2023/03/02 16:38
 */
@Table(name = "sleuth_platform_standard_item")
public class SleuthPlatformStandardItem extends BasePo {

    public static final String TABLE_ALIAS = "SleuthPlatformStandardItem";

    /**
     * 平台质量控制标准项主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "platform_standard_item_id")
    private Long platformStandardItemId;
    /**
     * 质量依据文件主键
     * Code generator automatic generation
     */
    @Column(name = "check_file_id")
    private Long checkFileId;
    /**
     * 平台标准ID
     * Code generator automatic generation
     */
    @Column(name = "platform_standard_id")
    private Long platformStandardId;
    /**
     * 文件标准项ID
     * Code generator automatic generation
     */
    @Column(name = "file_standard_item_id")
    private Long fileStandardItemId;
    /**
     * 文件编号
     * Code generator automatic generation
     */
    @Column(name = "file_no")
    private String fileNo;
    /**
     * 文件名称
     * Code generator automatic generation
     */
    @Column(name = "file_name")
    private String fileName;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_name")
    private String itemName;
    /**
     * 项分组
     * Code generator automatic generation
     */
    @Column(name = "item_group")
    private String itemGroup;
    /**
     * 项唯一code
     * Code generator automatic generation
     */
    @Column(name = "item_unique_code")
    private String itemUniqueCode;
    /**
     * 是否最新版本 1最新版本
     * Code generator automatic generation
     */
    @Column(name = "latest_flag")
    private Integer latestFlag;
    /**
     * 指标类型：0：技术质量标准 1检测环境标准
     * Code generator automatic generation
     */
    @Column(name = "standard_classify")
    private Integer standardClassify;
    /**
     * 指标对象
     * Code generator automatic generation
     */
    @Column(name = "target_object_type")
    private Integer targetObjectType;
    /**
     * 检测内容
     * Code generator automatic generation
     */
    @Column(name = "check_content_type")
    private Integer checkContentType;
    /**
     * 值依据类型 0引用 1参考 2自定义
     * Code generator automatic generation
     */
    @Column(name = "value_source_type")
    private Integer valueSourceType;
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
     * Gets the value of checkFileId.
     *
     * @return the value of checkFileId.
     */
    public Long getCheckFileId() {
        return checkFileId;
    }

    /**
     * Sets the value of checkFileId.
     *
     * @param checkFileId checkFileId
     */
    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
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
     * Gets the value of fileStandardItemId.
     *
     * @return the value of fileStandardItemId.
     */
    public Long getFileStandardItemId() {
        return fileStandardItemId;
    }

    /**
     * Sets the value of fileStandardItemId.
     *
     * @param fileStandardItemId fileStandardItemId
     */
    public void setFileStandardItemId(Long fileStandardItemId) {
        this.fileStandardItemId = fileStandardItemId;
    }

    /**
     * Gets the value of fileNo.
     *
     * @return the value of fileNo.
     */
    public String getFileNo() {
        return fileNo;
    }

    /**
     * Sets the value of fileNo.
     *
     * @param fileNo fileNo
     */
    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
    }

    /**
     * Gets the value of fileName.
     *
     * @return the value of fileName.
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * Sets the value of fileName.
     *
     * @param fileName fileName
     */
    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    /**
     * Gets the value of itemName.
     *
     * @return the value of itemName.
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Sets the value of itemName.
     *
     * @param itemName itemName
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets the value of itemGroup.
     *
     * @return the value of itemGroup.
     */
    public String getItemGroup() {
        return itemGroup;
    }

    /**
     * Sets the value of itemGroup.
     *
     * @param itemGroup itemGroup
     */
    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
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
     * Gets the value of standardClassify.
     *
     * @return the value of standardClassify.
     */
    public Integer getStandardClassify() {
        return standardClassify;
    }

    /**
     * Sets the value of standardClassify.
     *
     * @param standardClassify standardClassify
     */
    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }

    /**
     * Gets the value of targetObjectType.
     *
     * @return the value of targetObjectType.
     */
    public Integer getTargetObjectType() {
        return targetObjectType;
    }

    /**
     * Sets the value of targetObjectType.
     *
     * @param targetObjectType targetObjectType
     */
    public void setTargetObjectType(Integer targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    /**
     * Gets the value of checkContentType.
     *
     * @return the value of checkContentType.
     */
    public Integer getCheckContentType() {
        return checkContentType;
    }

    /**
     * Sets the value of checkContentType.
     *
     * @param checkContentType checkContentType
     */
    public void setCheckContentType(Integer checkContentType) {
        this.checkContentType = checkContentType;
    }

    /**
     * Gets the value of valueSourceType.
     *
     * @return the value of valueSourceType.
     */
    public Integer getValueSourceType() {
        return valueSourceType;
    }

    /**
     * Sets the value of valueSourceType.
     *
     * @param valueSourceType valueSourceType
     */
    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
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