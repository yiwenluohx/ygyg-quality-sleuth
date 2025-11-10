package cn.ygyg.quality.sleuth;

import cn.ygyg.quality.sleuth.job.BrainCheckMessageOffsetsJob;
import org.junit.Test;
import org.springframework.test.annotation.Rollback;

import javax.annotation.Resource;

/**
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/1/11 13:55
 * @menu
 */
public class BrainCheckMessageOffsetsJobTest extends BaseTest{

    @Resource
    private BrainCheckMessageOffsetsJob job;

    @Test
    @Rollback
    public void jobTest(){
        this.job.doExecute("");
    }

}
