package cn.ygyg.quality.sleuth;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.order.client.dto.ReceiveBatchDto;
import cn.ygyg.quality.sleuth.application.handler.PerformanceDeliveryHandler;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.junit.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/5/19 14:35
 * @menu
 */
public class PerformanceDeliveryHandlerTest extends BaseTest{

    @Resource
    private PerformanceDeliveryHandler performanceDeliveryHandler;

//    @Test
//    public void invoiceDetailsTest(){
//        int pageNum = 1,pageSize =10;
//        long eid = 100027585L;
//        List<String> categoryCodeList = Lists.newArrayList("18695","19347","18708");
//        PagedResultVo<ReceiveBatchDto> resultVo = this.performanceDeliveryHandler.invoiceDetails(pageNum, pageSize, eid, categoryCodeList, null);
//        log.info("接口返回：{}", JSON.toJSONString(resultVo));
//    }

}
