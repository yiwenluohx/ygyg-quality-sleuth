package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 获取生产商设备信息vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/4 下午2:28
 * @menu 获取生产商设备信息vo
 */
@ApiModel(value = "获取生产商设备信息vo")
public class EnterpriseEquipmentVo implements Serializable {
    /**
     * 设备id
     */
    @ApiModelProperty(value = "设备id")
    private Long equipmentId;

    /**
     * 设备code
     */
    @ApiModelProperty(value = "设备code")
    private String equipmentCode;

    /**
     * 设备名称
     */
    @ApiModelProperty(value = "设备名称")
    private String equipmentName;

    /**
     * Gets the value of equipmentId.
     *
     * @return the value of equipmentId
     */
    public Long getEquipmentId() {
        return equipmentId;
    }

    /**
     * Sets the equipmentId. *
     * <p>You can use getEquipmentId() to get the value of equipmentId</p>
     * * @param equipmentId equipmentId
     */
    public void setEquipmentId(Long equipmentId) {
        this.equipmentId = equipmentId;
    }

    /**
     * Gets the value of equipmentCode.
     *
     * @return the value of equipmentCode
     */
    public String getEquipmentCode() {
        return equipmentCode;
    }

    /**
     * Sets the equipmentCode. *
     * <p>You can use getEquipmentCode() to get the value of equipmentCode</p>
     * * @param equipmentCode equipmentCode
     */
    public void setEquipmentCode(String equipmentCode) {
        this.equipmentCode = equipmentCode;
    }

    /**
     * Gets the value of equipmentName.
     *
     * @return the value of equipmentName
     */
    public String getEquipmentName() {
        return equipmentName;
    }

    /**
     * Sets the equipmentName. *
     * <p>You can use getEquipmentName() to get the value of equipmentName</p>
     * * @param equipmentName equipmentName
     */
    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }
}
