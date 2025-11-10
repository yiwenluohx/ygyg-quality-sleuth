package cn.ygyg.quality.sleuth.interfaces.model.param;

import com.alibaba.excel.annotation.ExcelProperty;

import java.util.Date;

/**企业设备模板导出出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/23 10:43
 * @menu
 */
public class EnterpriseEquipmentExcelParam {

    @ExcelProperty(index = 0,value = "生产商名称（必填）")
    private String enterpriseName;
    @ExcelProperty(index = 1,value = "设备编码（必填）")
    private String equipmentCode;
    @ExcelProperty(index = 2,value = "设备名称（必填）")
    private String equipmentName;
    @ExcelProperty(index = 3,value = "设备分类（必填）")
    private String equipmentClassifyName;
    @ExcelProperty(index = 4,value = "部署日期（yyyy/MM/dd）")
    private String publishDate;
    @ExcelProperty(index = 5,value = "MAC编码")
    private String macCode;
    @ExcelProperty(index = 6,value = "IP地址")
    private String ipAddress;
    @ExcelProperty(index = 7,value = "备注")
    private String remark;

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
