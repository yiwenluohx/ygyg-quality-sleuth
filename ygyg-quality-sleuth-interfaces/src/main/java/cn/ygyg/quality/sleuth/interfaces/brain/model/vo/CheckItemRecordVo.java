package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 17:34
 * @menu
 */
public class CheckItemRecordVo implements Serializable {
    /**
     * 主键
     * Code generator automatic generation
     */
    private Long checkRecordId;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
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

    public Long getCheckRecordId() {
        return checkRecordId;
    }

    public void setCheckRecordId(Long checkRecordId) {
        this.checkRecordId = checkRecordId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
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
