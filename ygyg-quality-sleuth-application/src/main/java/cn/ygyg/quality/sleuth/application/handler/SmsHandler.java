package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.platform.common.client.dto.param.SendSmsDubboParam;
import cn.ygyg.platform.common.client.dto.vo.SmsSendVo;
import cn.ygyg.platform.common.client.service.SendMessageDubboService;
import cn.ygyg.quality.sleuth.common.enums.SmsTemplateEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import org.apache.dubbo.common.utils.CollectionUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 短信发送处理类
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/11/30 15:51
 * @menu 短信发送处理类
 */
@Component
public class SmsHandler {
    private static final Logger logger = LoggerFactory.getLogger(SmsHandler.class);

    @DubboReference
    private SendMessageDubboService sendMessageDubboService;
    @Resource
    private SnowflakeHandler snowflakeHandler;
    @Resource
    private UserInfoHandler userInfoHandler;

    /**
     * 发送短信
     *
     * @param userIds 用户id集合
     * @param content 通知内容
     * @return {@link Long}
     */
    public Long sendSmsMessage(List<Long> userIds, String content) {
        List<String> userPhoneList = userInfoHandler.getUserPhoneList(userIds);
        Map<String, String> message = new HashMap<>();
        message.put("content", content);
        return this.sendSmsByPhones(SmsTemplateEnum.SEND_COMMON_MESSAGE, userPhoneList, message);
    }

    /**
     * 发送短信
     *
     * @param phoneList 用户手机号集合
     * @param content   通知内容
     * @return {@link Long}
     */
    public Long sendSmsMessageDirect(List<String> phoneList, String content) {
        Map<String, String> message = new HashMap<>();
        message.put("content", content);
        return this.sendSmsByPhones(SmsTemplateEnum.SEND_COMMON_MESSAGE, phoneList, message);
    }

    /**
     * 发送短信
     *
     * @param smsTemplate 短信模板
     * @param userIds     待发送用户ID集合
     * @param paramsMap   参数map
     * @return {@link Long}
     */
    public Long sendSmsByUserIds(SmsTemplateEnum smsTemplate, List<Long> userIds, Map<String, String> paramsMap) {
        List<String> userPhoneList = userInfoHandler.getUserPhoneList(userIds);
        return sendSmsByPhones(smsTemplate, userPhoneList, paramsMap);
    }

    /**
     * 发送短信
     *
     * @param smsTemplate     短信模板
     * @param phoneNumberList 电话号码列表
     * @param paramsMap       参数map
     * @return {@link Long}
     */
    public Long sendSmsByPhones(SmsTemplateEnum smsTemplate, List<String> phoneNumberList, Map<String, String> paramsMap) {
        if (smsTemplate == null || CollectionUtils.isEmpty(phoneNumberList) || paramsMap.isEmpty()) {
            throw new ServiceException("发送短信缺少请求参数，请检查");
        }
        long recordId = snowflakeHandler.nextId();
        Map<String, Map<String, String>> templateParams = new HashMap<>();
        for (String phoneNumber : phoneNumberList) {
            templateParams.put(phoneNumber, paramsMap);
        }
        SendSmsDubboParam param = new SendSmsDubboParam();
        param.setBusiCode(smsTemplate.getBusiCode());
        param.setTemplateCode(smsTemplate.getTemplateCode());
        param.setTemplateParams(templateParams);
        logger.info("{}-sendSms 待发送短信参数：{}", recordId, JsonUtil.toJson(param));
        RdfaResult<SmsSendVo> rdfaResult = sendMessageDubboService.sendSms(param);
        logger.info("{}-sendSms 返回结果：{}", recordId, JsonUtil.toJson(rdfaResult));
        if (!rdfaResult.isSuccess() || rdfaResult.getData() == null) {
            logger.error("发送短信出现异常，异常原因：{}", rdfaResult.getMessage());
            return null;
        }
        logger.info("{}-sendSms 发送短信成功，记录ID：{}", recordId, rdfaResult.getData().getSmsRecordId());
        return rdfaResult.getData().getSmsRecordId();
    }
}
