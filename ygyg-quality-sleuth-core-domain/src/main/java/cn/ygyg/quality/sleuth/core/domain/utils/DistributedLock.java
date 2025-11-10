package cn.ygyg.quality.sleuth.core.domain.utils;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.framework.distributedlock.core.DistributedLockManager;
import cn.ygyg.framework.distributedlock.core.LockKey;
import cn.ygyg.framework.distributedlock.enums.LockType;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.StringJoiner;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/9 3:36 PM
 * @menu
 */
@Component
public class DistributedLock {


    //日志
    private static final Logger log = LoggerFactory.getLogger(DistributedLock.class);

    @Autowired
    private DistributedLockManager distributedLockManager;


    /**
     * 功能描述:  获取锁 一直等待 excTimeOutSeconds执行时间 默认30秒 一定要比方法时间大
     *
     * @param:
     * @return:gi
     * @auther:
     * @date: 2021/11/26 上午10:42
     */
    public <T> T syncWaitHandle(String prefix, String lockKeyValue, long excTimeOutSeconds, Supplier<T> handleFun, String errorMsg) {
        return syncLockHandle(prefix, lockKeyValue, LockType.LOCK, excTimeOutSeconds, handleFun, errorMsg);
    }

    public <T> T syncWaitHandle(String prefix, String lockKeyValue, Supplier<T> handleFun, String errorMsg) {
        return syncLockHandle(prefix, lockKeyValue, LockType.LOCK, 30L, handleFun, errorMsg);
    }


    /**
     * 功能描述: 获取锁没有释放锁直接报错 excTimeOutSeconds执行时间 默认30秒 一定要比方法时间大
     *
     * @param:
     * @return:
     * @auther:
     * @date: 2021/12/3 上午10:58
     */
    public <T> T syncTryHandle(String prefix, String lockKeyValue, long excTimeOutSeconds, Supplier<T> handleFun, String errorMsg) {
        return syncLockHandle(prefix, lockKeyValue, LockType.TRY_LOCK, excTimeOutSeconds, handleFun, errorMsg);
    }


    public <T> T syncTryHandle(String prefix, String lockKeyValue, Supplier<T> handleFun, String errorMsg) {
        return syncLockHandle(prefix, lockKeyValue, LockType.TRY_LOCK, 30L, handleFun, errorMsg);
    }

    private <T> T syncLockHandle(String prefix, String lockKeyValue, LockType lock, long excTimeOutSeconds, Supplier<T> handleFun, String errorMsg) {

        StringJoiner keyJoiner = new StringJoiner("_");
        keyJoiner.add(prefix);
        keyJoiner.add(lockKeyValue);
        LockKey lockKey = distributedLockManager.getLockKey(keyJoiner.toString());
        if (StringUtils.isBlank(errorMsg)) {
            errorMsg = "{" + lockKey.getKey() + "}->get lock error";
        }

        if (lock == LockType.TRY_LOCK) {
            if (!distributedLockManager.tryLock(lockKey, excTimeOutSeconds, TimeUnit.SECONDS)) {
                log.warn("DistributedLock tryLock {} => {}", errorMsg, lockKey.getKey());
                throw new ServiceException(errorMsg);
            }
        } else if (lock == LockType.LOCK) {
            try {
                distributedLockManager.lock(lockKey, excTimeOutSeconds, TimeUnit.SECONDS);
            } catch (Exception e) {
                log.error("DistributedLock lock {} => {}", errorMsg, lockKey.getKey(), e);
                throw new ServiceException(errorMsg);
            }
        }

        try {
            return handleFun.get();
        } catch (Exception e) {
            throw e;
        } finally {
            // 释放锁
            distributedLockManager.unlock(lockKey);
        }
    }
}
