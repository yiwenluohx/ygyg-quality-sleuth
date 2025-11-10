package cn.ygyg.quality.sleuth.application.config;

import com.google.common.collect.Maps;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

/**
 * 大数据质检项映射测试数据
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/6 16:55
 * @menu 大数据质检项映射测试数据
 */
@Configuration
@ConfigurationProperties(prefix = "bigdata.check.item.test")
public class BigDataCheckItemTestMapping {

    /** 映射 */
    private Map<String, String> mapping = Maps.newHashMap();

    /**
     * Gets the value of mapping. *
     *
     * @return the value of mapping
     */
    public Map<String, String> getMapping() {
        return mapping;
    }

    /**
     * Sets the mapping.
     *
     * <p>You can use getMapping() to get the value of mapping</p>
     *
     * @param mapping mapping
     */
    public void setMapping(Map<String, String> mapping) {
        this.mapping = mapping;
    }
}
