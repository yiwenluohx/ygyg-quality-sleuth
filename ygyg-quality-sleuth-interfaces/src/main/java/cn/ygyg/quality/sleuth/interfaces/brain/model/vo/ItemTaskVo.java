package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.persistence.Column;
import javax.persistence.Id;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/20 12:12
 * @menu
 */
public class ItemTaskVo {
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long itemTaskId;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 复检唯一code
     * Code generator automatic generation
     */
    private String recheckCode;
    /**
     * 最后检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;
    /**
     * 1合格 2异常 0未检测 3无效
     * Code generator automatic generation
     */
    private Integer resultCode;

    public Long getItemTaskId() {
        return itemTaskId;
    }

    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getRecheckCode() {
        return recheckCode;
    }

    public void setRecheckCode(String recheckCode) {
        this.recheckCode = recheckCode;
    }

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }
}
