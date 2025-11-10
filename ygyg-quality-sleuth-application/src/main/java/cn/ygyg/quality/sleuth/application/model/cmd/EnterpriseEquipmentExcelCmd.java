package cn.ygyg.quality.sleuth.application.model.cmd;



/**企业设备导入入参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/23 10:43
 * @menu
 */
public class EnterpriseEquipmentExcelCmd {

    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 所属公司
     */
    private String enterpriseName;
    /**
     * 设备编码
     * Code generator automatic generation
     */
    private String equipmentCode;
    /**
     * 设备名称
     * Code generator automatic generation
     */
    private String equipmentName;
    /**
     * 设备分类code
     * Code generator automatic generation
     */
    private String equipmentClassifyCode;
    /**
     * 设备分类名称
     * Code generator automatic generation
     */
    private String equipmentClassifyName;
    /**
     * 部署日期
     * Code generator automatic generation
     */
    private String publishDate;
    /**
     * mac地址
     * Code generator automatic generation
     */
    private String macCode;
    /**
     * IP地址
     * Code generator automatic generation
     */
    private String ipAddress;
    /**
     * 备注
     * Code generator automatic generation
     */
    private String remark;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEquipmentClassifyCode() {
        return equipmentClassifyCode;
    }

    public void setEquipmentClassifyCode(String equipmentClassifyCode) {
        this.equipmentClassifyCode = equipmentClassifyCode;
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

    public String getEquipmentClassifyName() {
        return equipmentClassifyName;
    }

    public void setEquipmentClassifyName(String equipmentClassifyName) {
        this.equipmentClassifyName = equipmentClassifyName;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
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
