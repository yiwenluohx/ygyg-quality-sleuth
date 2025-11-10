package cn.ygyg.quality.sleuth.common;

import cn.quality.framework.core.utils.EnvUtils;
import org.springframework.context.ApplicationEvent;

import java.util.Locale;


/**
 * ClassName: ApplicationContext
 * Description:  静态上下文信息
 * Author: sd
 * Date: 2021/12/24 16:26
 * History:
 * <author>          <time>          <version>          <desc>
 * suqingbo          修改时间            1.0              静态上下文信息
 */
public class ApplicationContext {


    /**
     * spring上下文信息
     */
    private static org.springframework.context.ApplicationContext applicationContext;
    /**
     * appcode
     */
    private static String appCode;
    /**
     * 环境变量
     */
    private static String env;

    public static String getEnv() {
        return env;
    }

    /**
     * get环境变量
     *
     * @return
     */
    public static String getAppCode() {
        return appCode;
    }

    /**
     * 是否是dev环境
     *
     * @return
     */
    public static boolean isDev() {
        return EnvUtils.getEnv().toLowerCase(Locale.ROOT).contains("dev");
    }


    public static boolean isProd() {
        return EnvUtils.getEnv().toLowerCase(Locale.ROOT).contains("prod");
    }

    /**
     * 功能描述: 获取spring上下文
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:08
     */
    public static org.springframework.context.ApplicationContext getApplicationContext() {
        return applicationContext;
    }

    /**
     * 功能描述: 获取springbean
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:08
     */
    public static <T> T getBean(String name, Class<T> clazz) {
        return applicationContext.getBean(name, clazz);
    }

    /**
     * 功能描述: 获取springbean
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:09
     */
    public static <T> T getBean(Class<T> clazz) {
        return applicationContext.getBean(clazz);
    }

    /**
     * 功能描述: 发送事件消息
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:09
     */
    public static void pushEvent(ApplicationEvent event) {
        applicationContext.publishEvent(event);
    }

    /**
     * 功能描述: 设置上下文
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:09
     */
    public static void setApplicationContext(org.springframework.context.ApplicationContext applicationContext) {
        ApplicationContext.applicationContext = applicationContext;
    }

    /**
     * 功能描述: 设置appCode
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:09
     */
    public static void setAppCode(String appCode) {
        ApplicationContext.appCode = appCode;
    }

    /**
     * 功能描述: 设置环境变量
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午2:09
     */
    public static void setEnv(String env) {
        ApplicationContext.env = env;
    }
}
