package cn.ygyg.quality.sleuth.application.model.cmd;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

/**
 * 设备管理参数
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/23 11:22
 * @menu 设备管理参数
 */
public class EquipmentManageCmd {
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String enterpriseName;

    /**
     * 设备编码
     */
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 设备分类
     */
    private String equipmentClassifyCode;
    /**
     *
     */
    private String equipmentClassifyName;

    /**
     * 设备类型  0-平台 1-企业
     */
    private Integer equipmentType;

    /**
     * 部署日期
     */
    private String date;

    /**
     * MAC编码
     */
    private String macCode;

    /**
     * IP地址
     */
    private String ipAddress;

    /**
     * 备注
     */
    private String remark;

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

    public Integer getEquipmentType() {
        return equipmentType;
    }

    public void setEquipmentType(Integer equipmentType) {
        this.equipmentType = equipmentType;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getMacCode() {
        return macCode;
    }

    public void setMacCode(String macCode) {
        this.macCode = macCode;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}
