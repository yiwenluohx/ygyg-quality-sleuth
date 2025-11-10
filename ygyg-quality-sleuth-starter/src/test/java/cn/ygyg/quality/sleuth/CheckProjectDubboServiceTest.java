package cn.ygyg.quality.sleuth;

import cn.ygyg.quality.sleuth.application.handler.WorkbenchHandler;
import cn.ygyg.quality.sleuth.client.dto.CheckProjectItemCountDto;
import cn.ygyg.quality.sleuth.client.service.CheckProjectDubboService;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.junit.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/14 22:59
 * @menu
 */
public class CheckProjectDubboServiceTest extends BaseTest {


    @Autowired
    private CheckProjectDubboService checkProjectDubboService;


    @Autowired
    private WorkbenchHandler workbenchHandler;

    @Test
    public void querySingleProdItemCountTest() {
        System.out.println(JSON.toJSON(this.checkProjectDubboService.querySingleProdItemCount(Lists.newArrayList(99340683369775157L))));
    }

    @Test
    public void querySingleProdItemCountTest111() {
        workbenchHandler.sendSystemMessage(1657000750570L, "测试", "测试内容",
                "www.baidu.com", "", "跳转", 1L, 1L);
    }

}
