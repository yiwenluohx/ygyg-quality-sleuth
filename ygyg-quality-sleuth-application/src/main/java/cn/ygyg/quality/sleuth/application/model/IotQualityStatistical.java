package cn.ygyg.quality.sleuth.application.model;

import java.math.RoundingMode;
import java.text.DecimalFormat;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/18 4:18 PM
 * @menu
 */
public class IotQualityStatistical {

    /**
     * 在线设备数
     */
    private Long onlineDeviceNum;
    /**
     * 掉线设备数
     */
    private Long offlineDeviceNum;
    /**
     * 停用设备数
     */
    private Long offStreamDeviceNum;
    /**
     * 误报数
     */
    private Long falseAlarmNum;
    /**
     * 漏报数
     */
    private Long leakageAlarmNum;
    /**
     * 统计日期（预留字段）
     */
    private String statisticalDate;

    public Long getOnlineDeviceNum() {
        return onlineDeviceNum;
    }

    public void setOnlineDeviceNum(Long onlineDeviceNum) {
        this.onlineDeviceNum = onlineDeviceNum;
    }

    public Long getOfflineDeviceNum() {
        return offlineDeviceNum;
    }

    public void setOfflineDeviceNum(Long offlineDeviceNum) {
        this.offlineDeviceNum = offlineDeviceNum;
    }

    public Long getOffStreamDeviceNum() {
        return offStreamDeviceNum;
    }

    public void setOffStreamDeviceNum(Long offStreamDeviceNum) {
        this.offStreamDeviceNum = offStreamDeviceNum;
    }

    public Long getFalseAlarmNum() {
        return falseAlarmNum;
    }

    public void setFalseAlarmNum(Long falseAlarmNum) {
        this.falseAlarmNum = falseAlarmNum;
    }

    public Long getLeakageAlarmNum() {
        return leakageAlarmNum;
    }

    public void setLeakageAlarmNum(Long leakageAlarmNum) {
        this.leakageAlarmNum = leakageAlarmNum;
    }

    public String getStatisticalDate() {
        return statisticalDate;
    }

    public void setStatisticalDate(String statisticalDate) {
        this.statisticalDate = statisticalDate;
    }
}
