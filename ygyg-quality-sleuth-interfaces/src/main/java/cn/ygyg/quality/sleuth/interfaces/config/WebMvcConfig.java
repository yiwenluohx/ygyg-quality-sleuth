package cn.ygyg.quality.sleuth.interfaces.config;

import cn.quality.framework.starter.config.AbstractConfigurerAdapter;
import cn.ygyg.quality.sleuth.interfaces.interceptor.AuthorizeInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;

/**
 * WebMvcConfig
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 11:35
 */
@Configuration
public class WebMvcConfig extends AbstractConfigurerAdapter {

    @Bean
    public HandlerInterceptor getAuthorizeInterceptor() {
        return new AuthorizeInterceptor();
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(getAuthorizeInterceptor())
                .excludePathPatterns("/rdfa-timer/**", "/v2/api-docs", "/swagger-resources/**", "/**.html", "/module/**", "/webjars/**", "/monitor/**")
                .addPathPatterns("/**");
    }
}
