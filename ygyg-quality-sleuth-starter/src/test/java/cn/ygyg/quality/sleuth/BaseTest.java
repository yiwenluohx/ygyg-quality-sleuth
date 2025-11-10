package cn.ygyg.quality.sleuth;

import cn.ygyg.quality.sleuth.job.BrainCheckMessageOffsetsJob;
import cn.ygyg.quality.sleuth.starter.run.ApplicationRunner;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;

/**
 * ClassName: BaseTest
 * Description: 单元测试父类
 * Author: J·K
 * Date: 2021/11/25 11:00 下午
 * History:
 * <author>          <time>          <version>          <desc>
 * J·K              修改时间            1.0              BaseTest
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = ApplicationRunner.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class BaseTest {

    /**
     * 日志
     */
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    static {

        //-Dapollo.meta=http://rdfa-cfg-config.fat.ennewi.cn/ -Denv=FAT -Dtenant.id=1385072775085289473 -Dspring.cloud.nacos.discovery.group=local
        //-Dapollo.meta=http://rdfa-cfg-config-dev.dev.ennewi.cn -Denv=DEV -Dtenant.id=1385072775085289473 -Dspring.cloud.nacos.discovery.group=local
        System.setProperty("apollo.meta", "http://rdfa-cfg-config.fat.ennewi.cn/");
        System.setProperty("tenant.id", "1385072775085289473");
        System.setProperty("env", "FAT");
        System.setProperty("spring.cloud.nacos.discovery.group", "DEFAULT_GROUP");
        System.setProperty("spring.cloud.nacos.discovery.server-addr","nacos.ygyg.fat:80");
        System.setProperty("spring.cloud.nacos.discovery.register-enabled","false");
    }

    @Resource
    private BrainCheckMessageOffsetsJob job;

    /**
     * 执行开始时间
     */
    private Long startTime;

    /**
     * 测试开始执行
     *
     * @author J·K
     * @since: 2021/11/25 11:01 下午
     * @version 1.0
     */
   // @Before
    @Test
    public void before() {
        this.job.doExecute("");
    }

    /**
     * 测试执行完成
     *
     * @author J·K
     * @since: 2021/11/25 11:01 下午
     * @version 1.0
     */
    //@After
    public void after() {
        log.info("====================> 测试执行完成，耗时：{}ms <====================",System.currentTimeMillis() - this.getStartTime());
    }

    public Long getStartTime() {
        return startTime;
    }

    public void setStartTime(Long startTime) {
        this.startTime = startTime;
    }
}
