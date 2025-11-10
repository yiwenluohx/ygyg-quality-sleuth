package cn.ygyg.quality.sleuth;

import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckMessageService;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * 测试点吗
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/1/11 13:49
 * @menu 测试点吗
 */
public class BrainCheckMessageTest extends BaseTest {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(BrainCheckMessageTest.class);

    @Autowired
    private BrainCheckMessageService brainCheckMessageService;

    @Test
    public void findOffsetsListTest(){
        this.brainCheckMessageService.findOffsetsList(100);
    }


}
