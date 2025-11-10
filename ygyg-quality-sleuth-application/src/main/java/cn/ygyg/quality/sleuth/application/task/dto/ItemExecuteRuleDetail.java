package cn.ygyg.quality.sleuth.application.task.dto;

import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * brain_check_item_task_detail - BrainCheckItemTaskDetail
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public class ItemExecuteRuleDetail {


    private Long projectItemRuleId;
    private String dataUuid = "";
    private String messageUuId = "";
    private String executeExpress;

    private String snCode = "";

    private String ruleConfig;

    private String actualValue = "";

    private String planValue = "";

    private ItemResultCodeEnum resultCode;

    private Date iotCheckTime;

    private String itemRuleName = "";

    private String detectSourceType = "";

    private String ruleConditionCode = "";

    private String qCode = "";

    private String macCode = "";
    private String ipAddress = "";

    /**
     * 原材料批次号
     */
    private String rawMaterialBatchNo = "";

    public String getDataUuid() {
        return dataUuid;
    }

    public void setDataUuid(String dataUuid) {
        this.dataUuid = dataUuid;
    }

    public String getExecuteExpress() {
        return executeExpress;
    }

    public void setExecuteExpress(String executeExpress) {
        this.executeExpress = executeExpress;
    }

    public String getRuleConfig() {
        return ruleConfig;
    }

    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public String getPlanValue() {
        return planValue;
    }

    public void setPlanValue(String planValue) {
        this.planValue = planValue;
    }

    public ItemResultCodeEnum getResultCode() {
        return resultCode;
    }

    public void setResultCode(ItemResultCodeEnum resultCode) {
        this.resultCode = resultCode;
    }

    public Long getProjectItemRuleId() {
        return projectItemRuleId;
    }

    public void setProjectItemRuleId(Long projectItemRuleId) {
        this.projectItemRuleId = projectItemRuleId;
    }

    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    public String getMessageUuId() {
        return messageUuId;
    }

    public void setMessageUuId(String messageUuId) {
        this.messageUuId = messageUuId;
    }

    public String getItemRuleName() {
        return itemRuleName;
    }

    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

    public String getqCode() {
        return qCode;
    }

    public void setqCode(String qCode) {
        this.qCode = qCode;
    }

    public String getMacCode() {
        return macCode;
    }

    public void setMacCode(String macCode) {
        this.macCode = macCode;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getDetectSourceType() {
        return detectSourceType;
    }

    public void setDetectSourceType(String detectSourceType) {
        this.detectSourceType = detectSourceType;
    }

    public String getRuleConditionCode() {
        return ruleConditionCode;
    }

    public void setRuleConditionCode(String ruleConditionCode) {
        this.ruleConditionCode = ruleConditionCode;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }
}