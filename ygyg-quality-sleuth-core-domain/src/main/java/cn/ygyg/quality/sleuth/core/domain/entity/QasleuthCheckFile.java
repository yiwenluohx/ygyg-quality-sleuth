package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * qasleuth_check_file - QasleuthCheckFile
 *
 * @author 86136
 * @version 1.0.0
 * @date 2022/11/11 13:34
 */
@Table(name = "qasleuth_check_file")
public class QasleuthCheckFile extends BasePo {

    public static final String TABLE_ALIAS = "QasleuthCheckFile";

    /**
     * 质量依据文件主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "check_file_id")
    private Long checkFileId;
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
     * 文件级别
     * Code generator automatic generation
     */
    @Column(name = "file_level_unit")
    private String fileLevelUnit;
    /**
     * 文件级别 
     * Code generator automatic generation
     */
    @Column(name = "file_level_name")
    private String fileLevelName;
    /**
     * 发布单位
     * Code generator automatic generation
     */
    @Column(name = "publish_unit")
    private String publishUnit;
    /**
     * 发布日期
     * Code generator automatic generation
     */
    @Column(name = "publish_date")
    private Date publishDate;
    /**
     * 实施日期
     * Code generator automatic generation
     */
    @Column(name = "execute_date")
    private Date executeDate;
    /**
     * 作废日期
     * Code generator automatic generation
     */
    @Column(name = "invalid_date")
    private Date invalidDate;
    /**
     * 附件
     * Code generator automatic generation
     */
    @Column(name = "attachment")
    private String attachment;
    /**
     * 备注
     * Code generator automatic generation
     */
    @Column(name = "remark")
    private String remark;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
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
     * Gets the value of fileLevelUnit.
     *
     * @return the value of fileLevelUnit.
     */
    public String getFileLevelUnit() {
        return fileLevelUnit;
    }

    /**
     * Sets the value of fileLevelUnit.
     *
     * @param fileLevelUnit fileLevelUnit
     */
    public void setFileLevelUnit(String fileLevelUnit) {
        this.fileLevelUnit = fileLevelUnit;
    }

    /**
     * Gets the value of fileLevelName.
     *
     * @return the value of fileLevelName.
     */
    public String getFileLevelName() {
        return fileLevelName;
    }

    /**
     * Sets the value of fileLevelName.
     *
     * @param fileLevelName fileLevelName
     */
    public void setFileLevelName(String fileLevelName) {
        this.fileLevelName = fileLevelName;
    }

    /**
     * Gets the value of publishUnit.
     *
     * @return the value of publishUnit.
     */
    public String getPublishUnit() {
        return publishUnit;
    }

    /**
     * Sets the value of publishUnit.
     *
     * @param publishUnit publishUnit
     */
    public void setPublishUnit(String publishUnit) {
        this.publishUnit = publishUnit;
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
     * Gets the value of executeDate.
     *
     * @return the value of executeDate.
     */
    public Date getExecuteDate() {
        return executeDate;
    }

    /**
     * Sets the value of executeDate.
     *
     * @param executeDate executeDate
     */
    public void setExecuteDate(Date executeDate) {
        this.executeDate = executeDate;
    }

    /**
     * Gets the value of invalidDate.
     *
     * @return the value of invalidDate.
     */
    public Date getInvalidDate() {
        return invalidDate;
    }

    /**
     * Sets the value of invalidDate.
     *
     * @param invalidDate invalidDate
     */
    public void setInvalidDate(Date invalidDate) {
        this.invalidDate = invalidDate;
    }

    /**
     * Gets the value of attachment.
     *
     * @return the value of attachment.
     */
    public String getAttachment() {
        return attachment;
    }

    /**
     * Sets the value of attachment.
     *
     * @param attachment attachment
     */
    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    /**
     * Gets the value of remark.
     *
     * @return the value of remark.
     */
    public String getRemark() {
        return remark;
    }

    /**
     * Sets the value of remark.
     *
     * @param remark remark
     */
    public void setRemark(String remark) {
        this.remark = remark;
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