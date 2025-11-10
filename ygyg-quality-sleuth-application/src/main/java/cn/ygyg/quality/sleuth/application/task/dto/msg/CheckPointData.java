package cn.ygyg.quality.sleuth.application.task.dto.msg;

import cn.ygyg.quality.sleuth.application.model.IotCheckResult;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/28 下午2:47
 * @menu
 */
public class CheckPointData{


    /**
     * 设备ID
     */
    private String deviceId;


    /**
     * 测点编码
     */
    private String checkCode;


    /**
     * 检测值
     */
    private String checkValue;


    /**
     * 原始值
     */
    private String checkOriginValue;

    /**
     * 检测时间
     */
    private Long checkTime;

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    public String getCheckValue() {
        return checkValue;
    }

    public void setCheckValue(String checkValue) {
        this.checkValue = checkValue;
    }

    public String getCheckOriginValue() {
        return checkOriginValue;
    }

    public void setCheckOriginValue(String checkOriginValue) {
        this.checkOriginValue = checkOriginValue;
    }

    public Long getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(Long checkTime) {
        this.checkTime = checkTime;
    }

    public IotCheckResult of() {
        IotCheckResult iotCheckResult = new IotCheckResult();
        iotCheckResult.setCheckCode(this.getCheckCode());
        iotCheckResult.setCheckResult(this.getCheckOriginValue());
        iotCheckResult.setCheckResultValue(this.getCheckValue());
        iotCheckResult.setCheckTime(this.getCheckTime());
        return iotCheckResult;
    }

    public CheckPointData(String deviceId, String checkCode, String checkValue, String checkOriginValue, Long checkTime) {
        this.deviceId = deviceId;
        this.checkCode = checkCode;
        this.checkValue = checkValue;
        this.checkOriginValue = checkOriginValue;
        this.checkTime = checkTime;
    }

    public CheckPointData() {
    }
}
