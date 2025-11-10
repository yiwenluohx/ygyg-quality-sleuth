package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;

/**
 * 设备信息修改入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 23:48
 * @menu 设备信息修改入参
 */
public class EquipmentUpdateParam implements Serializable {
    /**
     * 设备主键ID
     */
    @ApiModelProperty(value = "设备ID")
    @NotNull(message = "设备ID不能为空")
    private Long enterpriseEquipmentId;
    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String enterpriseName;
    /**
     * 设备编码
     */
    @ApiModelProperty(value = "设备编码")
    @Size(max = 20, message = "设备编码最长20个字")
    private String equipmentCode;
    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    @Size(max = 30, message = "设备名称最长30个字")
    private String equipmentName;
    /**
     * IP地址
     */
    @ApiModelProperty(value = "IP地址")
    @Size(max = 50, message = "IP地址最长50个字")
    private String ipAddress;
    /**
     * mac地址
     */
    @ApiModelProperty(value = "mac地址")
    @Size(max = 50, message = "MAC编码最长50个字")
    private String macCode;
    /**
     * 设备分类CODE
     */
    @ApiModelProperty(value = "设备分类CODE")
    private String equipmentClassifyCode;
    /**
     * 设备分类名称
     */
    @ApiModelProperty(value = "设备分类名称")
    private String equipmentClassifyName;
    /**
     * 部署日期
     */
    @ApiModelProperty(value = "部署日期")
    private String date;
    /**
     * 备注
     */
    @ApiModelProperty(value = "备注")
    @Size(max = 200, message = "备注最长200个字")
    private String remark;

    public Long getEnterpriseEquipmentId() {
        return enterpriseEquipmentId;
    }

    public void setEnterpriseEquipmentId(Long enterpriseEquipmentId) {
        this.enterpriseEquipmentId = enterpriseEquipmentId;
    }
    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
