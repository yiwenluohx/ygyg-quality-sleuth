package cn.ygyg.quality.sleuth.application.model;

import org.apache.commons.lang3.StringUtils;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/5 下午5:10
 * @menu
 */
public class IotCheckResult {


    private String id;
    /**
     * 场景唯一标识
     */
    private String uuid;
    /**
     * 检测项名称
     */
    private String checkItem;
    /**
     * 检测项编码
     */
    private String checkCode;
    /**
     * 检测项结果
     */
    private String checkResult;
    /**
     * 检测值
     */
    private String checkResultValue;

    private String value;
    /**
     * 检测值单位
     */
    private String checkResultValueUnit;

    /**
     * 原材料批次号
     */
    private String rawMaterialBatchNo;

    private String sn;

    /**
     * 检测时间
     */
    private Long checkTime;

    private String testDeviceIp;
    private String testDeviceMac;

    public String getCheckItem() {
        return checkItem;
    }

    public void setCheckItem(String checkItem) {
        this.checkItem = checkItem;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    public String getCheckResult() {
        return checkResult;
    }

    public void setCheckResult(String checkResult) {
        this.checkResult = checkResult;
    }

    public String getCheckResultValue() {
        return checkResultValue;
    }

    public void setCheckResultValue(String checkResultValue) {
        this.checkResultValue = checkResultValue;
    }

    public String getCheckResultValueUnit() {
        return checkResultValueUnit;
    }

    public void setCheckResultValueUnit(String checkResultValueUnit) {
        this.checkResultValueUnit = checkResultValueUnit;
    }

    public Long getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(Long checkTime) {
        this.checkTime = checkTime;
    }

    public String getValue() {
        if (StringUtils.isNotBlank(checkResultValue)) {
            return checkResultValue;
        } else {
            return checkResult;
        }
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public String getTestDeviceIp() {
        return testDeviceIp;
    }

    public void setTestDeviceIp(String testDeviceIp) {
        this.testDeviceIp = testDeviceIp;
    }

    public String getTestDeviceMac() {
        return testDeviceMac;
    }

    public void setTestDeviceMac(String testDeviceMac) {
        this.testDeviceMac = testDeviceMac;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }
}
