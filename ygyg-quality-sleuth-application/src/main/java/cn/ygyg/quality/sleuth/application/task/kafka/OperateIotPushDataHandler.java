package cn.ygyg.quality.sleuth.application.task.kafka;

import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

/**
 * 运营阶段数据
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/7/26 14:38
 * @menu IOT设备采集质量数据推送处理程序
 */
@Component
public class OperateIotPushDataHandler {


    @Autowired
    private EventTaskService eventTaskService;


    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(OperateIotPushDataHandler.class);

    @KafkaListener(
            topics = {
                    "${iot.operate.sys.notice}",
            },
            groupId = "${sleuth.operate.check.group}"
    )
    public void iotIndustrialAlarmHandlerCreateCode(ConsumerRecord<String, String> record, Acknowledgment ack) {
        long offset = record.offset();
        String topic = record.topic();
        String key = record.key();
        int partition = record.partition();
        log.info("operate_Kafka_offset={},topic={},key={},partition={}", offset, topic, key, partition);
        try {
            OperateCheckDataMsg msg = JsonUtil.toBean(record.value(), OperateCheckDataMsg.class);
            msg.setEnterpriseId(msg.getMsgEnterpriseId());
            eventTaskService.createOperateTask(msg);
        } finally {
            ack.acknowledge();
        }

    }

}
