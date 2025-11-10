package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * enterprise_equipment - EnterpriseEquipment
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
@Table(name = "enterprise_equipment")
public class EnterpriseEquipment extends BasePo {

    public static final String TABLE_ALIAS = "EnterpriseEquipment";

    /**
     * 企业设备管理主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "enterprise_equipment_id")
    private Long enterpriseEquipmentId;
    /**
     * 企业id
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    @Column(name = "enterprise_name")
    private String enterpriseName;
    /**
     * 设备类型 0平台 1企业
     * Code generator automatic generation
     */
    @Column(name = "equipment_type")
    private Integer equipmentType;
    /**
     * 设备编码
     * Code generator automatic generation
     */
    @Column(name = "equipment_code")
    private String equipmentCode;
    /**
     * 设备名称
     * Code generator automatic generation
     */
    @Column(name = "equipment_name")
    private String equipmentName;
    /**
     * IP地址
     * Code generator automatic generation
     */
    @Column(name = "ip_address")
    private String ipAddress;
    /**
     * mac地址
     * Code generator automatic generation
     */
    @Column(name = "mac_code")
    private String macCode;
    /**
     * 设备分类code
     * Code generator automatic generation
     */
    @Column(name = "equipment_classify_code")
    private String equipmentClassifyCode;
    /**
     * 设备分类名称
     * Code generator automatic generation
     */
    @Column(name = "equipment_classify_name")
    private String equipmentClassifyName;
    /**
     * 备注
     * Code generator automatic generation
     */
    @Column(name = "remark")
    private String remark;
    /**
     * 部署日期
     * Code generator automatic generation
     */
    @Column(name = "publish_date")
    private Date publishDate;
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
     * Gets the value of enterpriseEquipmentId.
     *
     * @return the value of enterpriseEquipmentId.
     */
    public Long getEnterpriseEquipmentId() {
        return enterpriseEquipmentId;
    }

    /**
     * Sets the value of enterpriseEquipmentId.
     *
     * @param enterpriseEquipmentId enterpriseEquipmentId
     */
    public void setEnterpriseEquipmentId(Long enterpriseEquipmentId) {
        this.enterpriseEquipmentId = enterpriseEquipmentId;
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
     * Gets the value of enterpriseName.
     *
     * @return the value of enterpriseName.
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the value of enterpriseName.
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    /**
     * Gets the value of equipmentType.
     *
     * @return the value of equipmentType.
     */
    public Integer getEquipmentType() {
        return equipmentType;
    }

    /**
     * Sets the value of equipmentType.
     *
     * @param equipmentType equipmentType
     */
    public void setEquipmentType(Integer equipmentType) {
        this.equipmentType = equipmentType;
    }

    /**
     * Gets the value of equipmentCode.
     *
     * @return the value of equipmentCode.
     */
    public String getEquipmentCode() {
        return equipmentCode;
    }

    /**
     * Sets the value of equipmentCode.
     *
     * @param equipmentCode equipmentCode
     */
    public void setEquipmentCode(String equipmentCode) {
        this.equipmentCode = equipmentCode;
    }

    /**
     * Gets the value of equipmentName.
     *
     * @return the value of equipmentName.
     */
    public String getEquipmentName() {
        return equipmentName;
    }

    /**
     * Sets the value of equipmentName.
     *
     * @param equipmentName equipmentName
     */
    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    /**
     * Gets the value of ipAddress.
     *
     * @return the value of ipAddress.
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * Sets the value of ipAddress.
     *
     * @param ipAddress ipAddress
     */
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    /**
     * Gets the value of macCode.
     *
     * @return the value of macCode.
     */
    public String getMacCode() {
        return macCode;
    }

    /**
     * Sets the value of macCode.
     *
     * @param macCode macCode
     */
    public void setMacCode(String macCode) {
        this.macCode = macCode;
    }

    /**
     * Gets the value of equipmentClassifyCode.
     *
     * @return the value of equipmentClassifyCode.
     */
    public String getEquipmentClassifyCode() {
        return equipmentClassifyCode;
    }

    /**
     * Sets the value of equipmentClassifyCode.
     *
     * @param equipmentClassifyCode equipmentClassifyCode
     */
    public void setEquipmentClassifyCode(String equipmentClassifyCode) {
        this.equipmentClassifyCode = equipmentClassifyCode;
    }

    /**
     * Gets the value of equipmentClassifyName.
     *
     * @return the value of equipmentClassifyName.
     */
    public String getEquipmentClassifyName() {
        return equipmentClassifyName;
    }

    /**
     * Sets the value of equipmentClassifyName.
     *
     * @param equipmentClassifyName equipmentClassifyName
     */
    public void setEquipmentClassifyName(String equipmentClassifyName) {
        this.equipmentClassifyName = equipmentClassifyName;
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