package cn.ygyg.quality.sleuth.common.util;

import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.dingtalk.DingTalk;
import cn.quality.framework.dingtalk.dto.OapiRobotSendDto;
import cn.quality.framework.dingtalk.enums.AppEnum;
import org.slf4j.MDC;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/19 下午3:21
 * @menu
 */
public class DingTalkUtil {

    public static final String APM_TRACEID = "apm_traceId";

    public static void sendCreateEventError(String errorMsg) {
        DingTalk.send(
                new OapiRobotSendDto()
                        .setTitle("创建任务异常")
                        .setAppEnum(AppEnum.SLEUTH)
                        .setText("traceId={" + MDC.get(APM_TRACEID) + "}" + errorMsg)
                        .setDate(DateUtils.getCurrentDate()));

    }
}
