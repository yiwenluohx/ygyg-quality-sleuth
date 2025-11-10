package cn.ygyg.quality.sleuth.application.task.dto.msg;


import java.util.List;
import java.util.Map;

/**
 * 大数据推送质检数据消息
 *
 * @author sd
 * @version 1.0.0
 * @date: 2022/9/5 11:23
 * @menu 大数据推送质检数据消息
 */
public class OperateCheckDataMsg extends IotCheckDataMsg {

    private Long msgEnterpriseId;
    private String ennCode;
    private String iotId;

    private Map<String,String> deviceData;

    private List<CheckPointData> checkPointData;



    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getIotId() {
        return iotId;
    }

    public void setIotId(String iotId) {
        this.iotId = iotId;
    }

    public Map<String, String> getDeviceData() {
        return deviceData;
    }

    public void setDeviceData(Map<String, String> deviceData) {
        this.deviceData = deviceData;
    }

    public List<CheckPointData> getCheckPointData() {
        return checkPointData;
    }

    public void setCheckPointData(List<CheckPointData> checkPointData) {
        this.checkPointData = checkPointData;
    }

    public Long getMsgEnterpriseId() {
        return msgEnterpriseId;
    }

    public void setMsgEnterpriseId(Long msgEnterpriseId) {
        this.msgEnterpriseId = msgEnterpriseId;
    }
}
