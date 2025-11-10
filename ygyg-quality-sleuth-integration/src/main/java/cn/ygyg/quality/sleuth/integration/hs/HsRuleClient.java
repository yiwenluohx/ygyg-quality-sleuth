package cn.ygyg.quality.sleuth.integration.hs;

import cn.ygyg.quality.sleuth.integration.hs.param.ExecuteParam;
import cn.ygyg.quality.sleuth.integration.hs.vo.ExecuteResult;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * 恒生规则引擎
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/6 下午3:47
 * @menu
 */
@FeignClient(name = "ygyg-hc-server", url = "${hs.http.ip.host}")
public interface HsRuleClient {


    @PostMapping(value = "/g/cdp-server-new/v/compService/call", consumes = MediaType.APPLICATION_JSON_VALUE)
    String doRule(ExecuteParam executeParam);

}
