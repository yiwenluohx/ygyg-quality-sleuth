package cn.ygyg.quality.sleuth.application.model;

import java.math.RoundingMode;
import java.text.DecimalFormat;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/18 4:26 PM
 * @menu
 */
public class IotQualityDeviceStatistical {

    private Long enterpriseId;
    private String categoryType;
    private String categoryCode;
    private Long onlineDeviceNum;
    private Long offlineDeviceNum;
    private Long offStreamDeviceNum;
    private Long falseAlarmNum;
    private Long leakageAlarmNum;
    private String statisticalDate;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getCategoryType() {
        return categoryType;
    }

    public void setCategoryType(String categoryType) {
        this.categoryType = categoryType;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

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
