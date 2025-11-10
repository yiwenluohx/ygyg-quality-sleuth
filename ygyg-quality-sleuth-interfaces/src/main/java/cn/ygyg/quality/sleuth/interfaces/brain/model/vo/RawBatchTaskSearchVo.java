package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.persistence.Column;
import javax.persistence.Id;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 16:55
 * @menu
 */
public class RawBatchTaskSearchVo {
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long halfItemTaskId;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;
    /**
     * 结果
     * Code generator automatic generation
     */
    private String resultCodeName;
    /**
     * 检测时间
     * Code generator automatic generation
     */
    private String checkTime;
    private List<HalfCheckItemTaskDetailVo>halfCheckItemTaskDetails;

    public Long getHalfItemTaskId() {
        return halfItemTaskId;
    }

    public void setHalfItemTaskId(Long halfItemTaskId) {
        this.halfItemTaskId = halfItemTaskId;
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

    public String getResultCodeName() {
        return resultCodeName;
    }

    public void setResultCodeName(String resultCodeName) {
        this.resultCodeName = resultCodeName;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public List<HalfCheckItemTaskDetailVo> getHalfCheckItemTaskDetails() {
        return halfCheckItemTaskDetails;
    }

    public void setHalfCheckItemTaskDetails(List<HalfCheckItemTaskDetailVo> halfCheckItemTaskDetailVos) {
        this.halfCheckItemTaskDetails = halfCheckItemTaskDetailVos;
    }
}
