package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/20 15:17
 * @menu
 */
public class IotQualityMessageStatisticalVo implements Serializable {
    /**
     * 大数据待处理数
     */
    private Long kafkaWaitingForConsumptionMessages;
    /**
     * 重复报文
     */
    private Long repeatMessages;
    /**
     * 预警数
     */
    private Long earlyWarningCount;

    public Long getKafkaWaitingForConsumptionMessages() {
        return kafkaWaitingForConsumptionMessages;
    }

    public void setKafkaWaitingForConsumptionMessages(Long kafkaWaitingForConsumptionMessages) {
        this.kafkaWaitingForConsumptionMessages = kafkaWaitingForConsumptionMessages;
    }

    public Long getRepeatMessages() {
        return repeatMessages;
    }

    public void setRepeatMessages(Long repeatMessages) {
        this.repeatMessages = repeatMessages;
    }

    public Long getEarlyWarningCount() {
        return earlyWarningCount;
    }

    public void setEarlyWarningCount(Long earlyWarningCount) {
        this.earlyWarningCount = earlyWarningCount;
    }
}
