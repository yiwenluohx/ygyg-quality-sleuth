package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import java.io.Serializable;
import java.util.Date;

/**
 * 设备信息详情
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 14:45
 * @menu 设备信息详情
 */

public class EnterpriseEquipmentInfoVo implements Serializable {

    /**
     * 企业设备主键ID
     */
    @ApiModelProperty(value = "设备主键ID")
    private Long enterpriseEquipmentId;
    /**
     * 企业id
     */
    @ApiModelProperty(value = "企业ID")
    private Long enterpriseId;
    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String enterpriseName;
    /**
     * 设备类型 0平台 1企业
     */
    @ApiModelProperty(value = "设备类型 0-平台 1-企业")
    private Integer equipmentType;
    /**
     * 设备编码
     */
    @ApiModelProperty(value = "设备编码")
    private String equipmentCode;
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String equipmentName;
    /**
     * IP地址
     */
    @ApiModelProperty(value = "IP地址")
    private String ipAddress;
    /**
     * mac地址
     */
    @ApiModelProperty(value = "MAC地址")
    private String macCode;
    /**
     * 设备分类code
     */
    @ApiModelProperty(value = "设备分类CODE")
    private String equipmentClassifyCode;
    /**
     * 设备分类名称
     */
    @ApiModelProperty(value = "设备分类名称")
    private String equipmentClassifyName;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    private String remark;
    /**
     * 部署日期
     */
    @ApiModelProperty(value = "部署日期")
    private String date;

    public Long getEnterpriseEquipmentId() {
        return enterpriseEquipmentId;
    }

    public void setEnterpriseEquipmentId(Long enterpriseEquipmentId) {
        this.enterpriseEquipmentId = enterpriseEquipmentId;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Integer getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(Integer equipmentType) {
        this.equipmentType = equipmentType;
    }

    public String getEquipmentCode() {
        return equipmentCode;
    }

    public void setEquipmentCode(String equipmentCode) {
        this.equipmentCode = equipmentCode;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getMacCode() {
        return macCode;
    }

    public void setMacCode(String macCode) {
        this.macCode = macCode;
    }

    public String getEquipmentClassifyCode() {
        return equipmentClassifyCode;
    }

    public void setEquipmentClassifyCode(String equipmentClassifyCode) {
        this.equipmentClassifyCode = equipmentClassifyCode;
    }

    public String getEquipmentClassifyName() {
        return equipmentClassifyName;
    }

    public void setEquipmentClassifyName(String equipmentClassifyName) {
        this.equipmentClassifyName = equipmentClassifyName;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
