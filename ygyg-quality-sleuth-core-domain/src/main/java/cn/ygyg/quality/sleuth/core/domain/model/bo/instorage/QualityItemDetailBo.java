package cn.ygyg.quality.sleuth.core.domain.model.bo.instorage;

import java.io.Serializable;

/**
 * 入库质检 质检项异常明细
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/17 11:13
 */
public class QualityItemDetailBo implements Serializable {
    /**
     * 质检项名称
     */
    private String itemName;
    /**
     * 收货单号
     */
    private String receiveNo;
    /**
     * 样品数量
     */
    private Long sampleNum;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 检测时间
     */
    private String checkTime;
    /**
     * 异常提示
     */
    private String warning;
    /**
     * 仓库名称
     */
    private String wareHouseName;

    public String getWareHouseName() {
        return wareHouseName;
    }

    public void setWareHouseName(String wareHouseName) {
        this.wareHouseName = wareHouseName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getReceiveNo() {
        return receiveNo;
    }

    public void setReceiveNo(String receiveNo) {
        this.receiveNo = receiveNo;
    }

    public Long getSampleNum() {
        return sampleNum;
    }

    public void setSampleNum(Long sampleNum) {
        this.sampleNum = sampleNum;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }
}
