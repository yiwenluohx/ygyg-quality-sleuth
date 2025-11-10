package cn.ygyg.quality.sleuth.interfaces.config;

import cn.quality.framework.starter.advice.AbstractExceptionAdvice;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常类
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 11:35
 */
@RestControllerAdvice
public class GlobalExceptionAdvice extends AbstractExceptionAdvice {
}
