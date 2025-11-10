package cn.ygyg.quality.sleuth.interfaces.annotation;

import java.lang.annotation.*;

/**
 * 忽略切面日志
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/5/23 下午2:52
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Inherited
@Documented
public @interface IgnoreWebLogAspect {

}
