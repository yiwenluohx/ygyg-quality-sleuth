package cn.ygyg.quality.sleuth.common.util;

import com.github.rholder.retry.RetryException;
import com.github.rholder.retry.RetryerBuilder;
import com.github.rholder.retry.StopStrategies;
import com.github.rholder.retry.WaitStrategies;
import org.apache.poi.ss.formula.functions.T;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;

/**
 * 重试机制
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/8/10 下午4:07
 * @menu
 */
public class RetryUtil {

    private static final Logger logger = LoggerFactory.getLogger(RetryUtil.class);

    public static <T> T rpcRetryer(Callable<T> callable) {
        try {
            return baseRetryer(callable, resp -> resp == null);
        } catch (ExecutionException | RetryException e) {
            logger.error("", e);
            throw new RuntimeException("feign Rpc request filed!");
        }
    }


    /**
     * 1s 之后重复 重试1次
     *
     * @param callable
     * @param predicate
     * @param <T>
     * @return
     * @throws ExecutionException
     * @throws RetryException
     */
    public static <T> T baseRetryer(Callable<T> callable, Predicate<T> predicate) throws ExecutionException, RetryException {
        return RetryerBuilder.<T>newBuilder()
                .withWaitStrategy(WaitStrategies.fixedWait(1, TimeUnit.SECONDS))
                .withStopStrategy(StopStrategies.stopAfterAttempt(3))
                .retryIfException()
                .retryIfResult(predicate::test)
                .build()
                .call(callable);
    }


}
