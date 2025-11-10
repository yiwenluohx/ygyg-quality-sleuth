package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 设备信息添加
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/25 13:57
 * @menu 设备信息添加
 */
public class EquipmentInsertParam {
    @ApiModelProperty(value = "设备编码")
    @NotEmpty(message = "设备编码不能为空")
    @Size(max = 20, message = "设备编码最长20个字")
    private String equipmentCode;

    @ApiModelProperty(value = "设备名称")
    @NotEmpty(message = "设备名称不能为空")
    @Size(max = 30, message = "设备名称最长30个字")
    private String equipmentName;

    @ApiModelProperty(value = "设备分类CODE")
    @NotEmpty(message = "设备分类CODE不能为空")
    private String equipmentClassifyCode;

    @ApiModelProperty(value = "设备分类名称")
    @NotEmpty(message = "设备分类名称不能为空")
    private String equipmentClassifyName;

    @ApiModelProperty(value = "部署日期")
    private String date;

    @ApiModelProperty(value = "MAC编码")
    @Size(max = 50, message = "MAC编码最长50个字")
    private String macCode;

    @ApiModelProperty(value = "IP地址")
    @Size(max = 50, message = "IP地址最长50个字")
    private String ipAddress;

    @Size(max = 200, message = "备注最长200个字")
    @ApiModelProperty(value = "备注")
    private String remark;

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
