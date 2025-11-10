package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.persistence.Column;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/24 17:05
 * @menu
 */
public class RawBatchItemParam {
    /**
     * 实例项name
     * Code generator automatic generation
     */
    private String itemName;
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
}
