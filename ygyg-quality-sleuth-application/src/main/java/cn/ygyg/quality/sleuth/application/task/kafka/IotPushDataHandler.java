package cn.ygyg.quality.sleuth.application.task.kafka;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import cn.ygyg.quality.sleuth.common.enums.CheckKeyTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.utils.DistributedLock;
import org.apache.commons.lang.StringUtils;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.TopicPartition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.ConsumerSeekAware;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.kafka.support.TopicPartitionOffset;
import org.springframework.stereotype.Component;
import springfox.documentation.spring.web.json.Json;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

/**
 * IOT设备采集质量数据推送处理程序
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/7/26 14:38
 * @menu IOT设备采集质量数据推送处理程序
 */
@Component
public class IotPushDataHandler {


    @Autowired
    private EventTaskService eventTaskService;

    @Autowired
    private ApolloConfigUtil apolloConfigUtil;

    @Autowired
    private DistributedLock distributedLock;

    @Autowired
    private OverOffSetHandler overOffSetHandler;


    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(IotPushDataHandler.class);


    /**
     * 监听报文kafka入口
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @KafkaListener(
            topics = {
                    "${iot.sys.notice}",
            },
            groupId = "${sleuth.check.group}"
    )
    public void iotIndustrialAlarmHandlerCreateCode(ConsumerRecord<String, String> record, Consumer<?, ?> consumer, Acknowledgment ack) {
        long offset = record.offset();
        String topic = record.topic();
        String key = record.key();
        int partition = record.partition();
        log.info("createEvent_FM_Kafka_offset={},topic={},key={},partition={},value={}", offset, topic, key, partition, record.value());
        try {
            IotCheckDataMsg msg = JsonUtil.toBean(record.value(), IotCheckDataMsg.class);


            if (CheckKeyTypeEnum.isOperate(msg.getCheckKeyType())) {
                OperateCheckDataMsg operateCheckDataMsg = BeanMapperUtils.copyProperties(msg, OperateCheckDataMsg.class);
                eventTaskService.createOperateTask(operateCheckDataMsg);
            } else {
                if (StringUtils.equals(msg.getEnterpriseId() + "", apolloConfigUtil.getExcludeEid())) {
                    log.info("过滤消息:" + apolloConfigUtil.getExcludeEid());
                    return;
                }
                if (CheckKeyTypeEnum.ENN_CODE.getCode().equals(msg.getCheckKeyType())) {
                    distributedLock.syncWaitHandle("iot_" + msg.getCheckKeyType(),
                            msg.getCategoryCode() + "_" + msg.getEnterpriseId() + "_" + msg.getCheckKeyValue(),
                            100,
                            () -> {
                                eventTaskService.createTask(msg);
                                return 1;
                            }, "");
                } else {
                    eventTaskService.createTask(msg);
                }
            }
        } finally {
            ack.acknowledge();
        }

        overOffSetHandler.recordOverOffSet(record, consumer);

    }


}
