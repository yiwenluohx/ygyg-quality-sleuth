package cn.ygyg.quality.sleuth.core.domain.handler;

import cn.quality.framework.core.utils.EnvUtils;
import cn.ygyg.framework.snowflake.SnowflakeGenerator;
import cn.ygyg.unifyid.client.service.UnifyidService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Locale;


/**
 * 雪花算法
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 21:11
 */
@Component
public class SnowflakeHandler {

    @Autowired
    private SnowflakeGenerator snowflakeGenerator;

    @DubboReference
    private UnifyidService unifyidService;

    /**
     * 唯一雪花ID
     * dev环境采用本地雪花ID，其他环境使用全局唯一雪花ID
     *
     * @return long
     */
    public long nextId() {
        return isDevEnv() ? snowflakeId() : unifyidId();
    }

    /**
     * 本地唯一雪花ID
     */
    public long snowflakeId() {
        return snowflakeGenerator.nextId();
    }

    /**
     * 全局唯一雪花ID
     *
     * @return
     */
    public long unifyidId() {
        return unifyidService.nextId();
    }

    /**
     * 是否dev环境
     *
     * @return boolean
     */
    private boolean isDevEnv() {
        return EnvUtils.getEnv().toLowerCase(Locale.ROOT).contains("local");
    }
}