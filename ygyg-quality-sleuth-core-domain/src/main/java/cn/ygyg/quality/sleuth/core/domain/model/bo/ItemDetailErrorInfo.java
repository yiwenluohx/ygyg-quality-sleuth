package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.Date;

/**
 * 质控异常明细
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 17:35
 */
public class ItemDetailErrorInfo implements Serializable {

    private String snCode;

    private String ennCode;

    private String batchNo;

    private String rawMaterialBatchNo;
    /**
     * 检测范围
     */
    private Integer scopeType;
    /**
     * 质检项名称
     */
    private String itemName;
    /**
     * 原因枚举值
     */
    private Integer disposeResultType;
    /**
     * 检测时间
     */
    private Date checkTime;
    /**
     * 配置信息
     */
    private String ruleConfig;


    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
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

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

    public Date getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(Date checkTime) {
        this.checkTime = checkTime;
    }

    public String getRuleConfig() {
        return ruleConfig;
    }

    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
    }
}
