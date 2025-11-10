package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import io.swagger.annotations.ApiModelProperty;
import org.apache.http.nio.entity.NStringEntity;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 * 设备信息修改入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 23:48
 * @menu 设备信息修改入参
 */
public class EquipmentUpdateCmd implements Serializable {

    /**
     * 设备主键ID
     */
    @ApiModelProperty(value = "设备ID")
    private Long enterpriseEquipmentId;
    /**
     * 企业ID
     */
    @ApiModelProperty(value = "企业ID")
    private Long enterpriseId;
    /**
     * 企业名称
     */
    @ApiModelProperty(value = "企业名称")
    private String enterpriseName;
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
    @ApiModelProperty(value = "mac地址")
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
    private String remark;
    /**
     * 设备类型
     */
    private Integer equipmentType;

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

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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

    public Integer getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(Integer equipmentType) {
        this.equipmentType = equipmentType;
    }
}
