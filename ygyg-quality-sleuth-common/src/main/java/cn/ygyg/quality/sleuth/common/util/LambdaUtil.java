package cn.ygyg.quality.sleuth.common.util;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * lambda工具
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/14 11:30
 * @menu lambda工具
 */
public class LambdaUtil {

    /**
     * 不同关键
     *
     * @param keyExtractor 关键器
     * @return {@link Predicate}<{@link T}>
     */
    public static <T> Predicate<T> distinctByKey(Function<? super T, Object> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return object -> seen.putIfAbsent(keyExtractor.apply(object), Boolean.TRUE) == null;
    }

}
