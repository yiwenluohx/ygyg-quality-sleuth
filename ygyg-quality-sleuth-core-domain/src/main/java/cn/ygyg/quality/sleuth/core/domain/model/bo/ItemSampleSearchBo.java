package cn.ygyg.quality.sleuth.core.domain.model.bo;


import cn.ygyg.quality.sleuth.core.domain.model.ItemValueModel;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 质控项对应的列表查询结果
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/12 10:20
 */
public class ItemSampleSearchBo implements Serializable {
    /**
     * 检测任务id
     */
    private Long itemTaskId;

    /**
     * sn
     */
    private String snCode;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 追溯码
     */
    private String ennCode;
    /**
     * 原材料批次号
     */
    private String rawMaterialBatchNo;
    /**
     * 检测结果code：1：合格，2：不合格
     */
    private Integer resultCode;
    /**
     * 检测结果描述
     */
    private String resultCodeDesc;
    /**
     * 检测时间
     */
    private Date iotCheckTime;
    /**
     * 实测值集合
     */
    private List<ItemValueModel> valueModels;


    private Date createTime;

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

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

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultCodeDesc() {
        return resultCodeDesc;
    }

    public void setResultCodeDesc(String resultCodeDesc) {
        this.resultCodeDesc = resultCodeDesc;
    }

    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    public List<ItemValueModel> getValueModels() {
        return valueModels;
    }

    public void setValueModels(List<ItemValueModel> valueModels) {
        this.valueModels = valueModels;
    }
}
