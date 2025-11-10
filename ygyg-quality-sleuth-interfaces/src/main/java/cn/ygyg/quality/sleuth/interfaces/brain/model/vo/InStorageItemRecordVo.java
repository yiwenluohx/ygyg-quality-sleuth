package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 17:37
 * @menu
 */
public class InStorageItemRecordVo implements Serializable {
    /**
     * 主键
     * Code generator automatic generation
     */
    private Long instorgeRecordId;
    /**
     * 仓code
     * Code generator automatic generation
     */
    private String warehouseCode;
    /**
     * 仓名称
     * Code generator automatic generation
     */
    private String warehouseName;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 实测值
     * Code generator automatic generation
     */
    private String actualValue;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    private Date createTime;

    public Long getInstorgeRecordId() {
        return instorgeRecordId;
    }

    public void setInstorgeRecordId(Long instorgeRecordId) {
        this.instorgeRecordId = instorgeRecordId;
    }

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    public String getWarehouseName() {
        return warehouseName;
    }

    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
