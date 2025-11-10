package cn.ygyg.quality.sleuth.interfaces.config;

import cn.quality.framework.starter.advice.AbstractWebLogAspect;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;


/**
 * web层日志切面
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 11:35
 */
@Aspect
@Component
@Order(1)
public class WebLogAspect extends AbstractWebLogAspect {
    private final static Logger log = LoggerFactory.getLogger(WebLogAspect.class);



    /**
     * 设置POINT_CUT
     */
    private static final String POINT_CUT_WEB = "execution(public * cn.ygyg.quality.sleuth.interfaces.web..*.*(..)) && !@annotation(cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect)";
    private static final String POINT_CUT_MOBILE = "execution(public * cn.ygyg.quality.sleuth.interfaces.mobile..*.*(..)) && !@annotation(cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect)";
    private static final String POINT_CUT_BRAIN = "execution(public * cn.ygyg.quality.sleuth.interfaces.brain.web..*.*(..)) && !@annotation(cn.ygyg.quality.sleuth.interfaces.annotation.IgnoreWebLogAspect)";


    /**
     * 定义POINT_CUT
     *
     * @author J·K
     * @since: 2021/11/25 2:03 下午
     * @version 1.0
     */
    @Pointcut(POINT_CUT_WEB)
    public void cutWebLog() {
    }

    /**
     * 定义移动端POINT_CUT
     */
    @Pointcut(POINT_CUT_MOBILE)
    public void cutMobileLog() {
    }

    @Pointcut(POINT_CUT_BRAIN)
    public void cutBrainLog() {
    }

    /**
     * 切面开始
     *
     * @author J·K
     * @since: 2021/11/25 2:02 下午
     * @version 1.0
     */
    @Before("cutWebLog() || cutMobileLog() || cutBrainLog()")
    public void doBefore(JoinPoint joinPoint) {
        //设置请求开始时间
        startTime.set(System.currentTimeMillis());
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        //打印参数日志
        printRequestMsg(request, joinPoint);
    }

    /**
     * AfterReturning
     *
     * @author J·K
     * @since: 2021/11/25 2:02 下午
     * @version 1.0
     */
    @AfterReturning(returning = "response", pointcut = "cutWebLog() || cutMobileLog() || cutBrainLog()")
    public void doAfterReturning(Object response) {
        printResponseMsg(response);
    }



}
