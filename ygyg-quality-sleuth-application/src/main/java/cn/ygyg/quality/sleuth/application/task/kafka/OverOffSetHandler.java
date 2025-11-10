package cn.ygyg.quality.sleuth.application.task.kafka;


import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.common.enums.RedisKeyEnum;
import com.google.common.collect.Lists;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.common.TopicPartition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class OverOffSetHandler {


    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(OverOffSetHandler.class);

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    public static   String CACHE_KEY = RedisKeyEnum.OVER_OFF_SET_TOPICS.getFuncPrefixKey();

    public void recordOverOffSet(ConsumerRecord<String, String> record, Consumer<?, ?> consumer) {

        try {
            List<TopicPartition> partitions = Arrays.asList(new TopicPartition(record.topic(), record.partition()));
            Map<TopicPartition, Long> endOffsets = consumer.endOffsets(partitions);
            Set<TopicPartition> topicPartitions = endOffsets.keySet();
            for (TopicPartition topicPartition : topicPartitions) {
                Long overOffSet = endOffsets.get(topicPartition);
                Long offset = record.offset();
                CacheUtils.hset(CACHE_KEY, topicPartition.toString(), overOffSet - offset - 1);
            }
        } catch (Exception e) {
            log.error("缓存cacheKey={}失败", CACHE_KEY, e);
        }
    }

    public Long getOverOffSet() {
        List<Object> values = redisTemplate.opsForHash().values(CACHE_KEY);
        return values.stream().map(it -> Long.valueOf(it.toString())).reduce((o1, o2) -> o1 + o2).orElse(0L);
    }


}
