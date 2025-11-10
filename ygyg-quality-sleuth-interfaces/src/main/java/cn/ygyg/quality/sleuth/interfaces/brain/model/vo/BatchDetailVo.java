package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;


import javax.persistence.Column;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 10:39
 * @menu 批次详情出参
 */
public class BatchDetailVo{
    /**
     * 1合格 2异常 0未检测 3无效 4处理合格 5 不达标
     * Code generator automatic generation
     */
    private Integer resultCode;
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
     * 物联检测时间
     * Code generator automatic generation
     */
    private String iotCheckTime;
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 传感器等编码
     * Code generator automatic generation
     */
    private String snCode;

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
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

    public String getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(String iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }
}
