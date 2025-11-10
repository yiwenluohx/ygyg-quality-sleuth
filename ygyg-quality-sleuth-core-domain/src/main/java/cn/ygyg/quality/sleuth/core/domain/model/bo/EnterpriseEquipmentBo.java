package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 查询企业设备信息bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/4 上午10:48
 * @menu 查询企业设备信息bo
 */
public class EnterpriseEquipmentBo implements Serializable {

    /**
     * 设备id
     */
    private Long equipmentId;

    /**
     * 设备code
     */
    private String equipmentCode;

    /**
     * 设备名称
     */
    private String equipmentName;

    public EnterpriseEquipmentBo() {
    }

    public EnterpriseEquipmentBo(Long equipmentId, String equipmentCode, String equipmentName) {
        this.equipmentId = equipmentId;
        this.equipmentCode = equipmentCode;
        this.equipmentName = equipmentName;
    }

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
