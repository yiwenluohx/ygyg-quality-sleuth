package cn.ygyg.quality.sleuth.interfaces.config;

import cn.quality.framework.core.utils.EnvUtils;
import cn.ygyg.quality.sleuth.common.ApplicationContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertySource;

import javax.annotation.PostConstruct;


@Configuration
public class CommonConfig {

    private final static Logger logger = LoggerFactory.getLogger(CommonConfig.class);

    @Autowired
    private org.springframework.context.ApplicationContext applicationContext;


    @PostConstruct
    public void initialize() {
        ApplicationContext.setApplicationContext(applicationContext);
        ConfigurableEnvironment environment = (ConfigurableEnvironment) applicationContext.getEnvironment();
        PropertySource<?> systemProperties = environment.getPropertySources().get("systemProperties");
        ApplicationContext.setAppCode(systemProperties.getProperty("app.id") + "");
        ApplicationContext.setEnv(EnvUtils.getEnv());
        logger.info("[系统参数:env={},appid={}]", ApplicationContext.getEnv(), ApplicationContext.getAppCode());
    }


}
