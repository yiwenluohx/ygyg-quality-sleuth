package cn.ygyg.quality.sleuth.starter.run;

import cn.ygyg.quality.sleuth.integration.hs.HsBlockchainClient;
import cn.ygyg.quality.sleuth.integration.hs.HsRuleClient;
import com.dtflys.forest.springboot.annotation.ForestScan;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import top.rdfa.framework.sentinel.spring.EnableRdfaSentinel;


@SpringBootApplication(scanBasePackages = { "top.rdfa", "cn.ygyg.quality.sleuth" })
@EnableAspectJAutoProxy(proxyTargetClass = true)
@EnableDiscoveryClient
@EnableDubbo(scanBasePackages = {"cn.ygyg.quality.sleuth.interfaces.facade"})
@EnableRdfaSentinel
@EnableFeignClients(clients = {HsRuleClient.class})
@MapperScan("cn.ygyg.quality.sleuth.*.domain.repository")
@ForestScan(basePackageClasses = {HsBlockchainClient.class})
public class ApplicationRunner implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(ApplicationRunner.class);

    public static void main(String[] args) {
        SpringApplication.run(ApplicationRunner.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        logger.info("app start");
    }
}
