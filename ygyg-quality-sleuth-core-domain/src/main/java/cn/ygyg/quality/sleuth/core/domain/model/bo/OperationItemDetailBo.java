package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * mongo 运营数据质检项详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/21 10:55
 */
public class OperationItemDetailBo implements Serializable {

    /**
     * 质控项
     */
    private String itemName;
    /**
     * 原因枚举值
     */
    private Integer disposeResultType;
    /**
     * 原因描述
     */
    private String disposeResultDesc;
    /**
     * 检测时间
     */
    private String checkTime;
    /**
     * 检测项名称
     */
    private String checkItemName;
    /**
     * 预警信息
     */
    private String warning;
    /**
     * 业务字段（批次号|enncode 等）
     */
    private String ennCode;
    /**
     * 检测类型
     */
    private Integer checkType;
    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 检测项详情配置
     */
    private String ruleConfig;


    public String getRuleConfig() {
        return ruleConfig;
    }

    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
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

    public String getDisposeResultDesc() {
        return disposeResultDesc;
    }

    public void setDisposeResultDesc(String disposeResultDesc) {
        this.disposeResultDesc = disposeResultDesc;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public String getCheckItemName() {
        return checkItemName;
    }

    public void setCheckItemName(String checkItemName) {
        this.checkItemName = checkItemName;
    }

    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public Integer getCheckType() {
        return checkType;
    }

    public void setCheckType(Integer checkType) {
        this.checkType = checkType;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
