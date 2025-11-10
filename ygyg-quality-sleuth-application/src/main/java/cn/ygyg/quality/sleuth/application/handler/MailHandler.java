package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.platform.common.client.dto.param.SendMailDubboParam;
import cn.ygyg.platform.common.client.dto.vo.MailSendVo;
import cn.ygyg.platform.common.client.service.SendMessageDubboService;
import cn.ygyg.quality.sleuth.common.enums.MailTemplateEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import com.alibaba.fastjson.JSON;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;

/**
 * 发送邮件处理类
 * wiki文档地址：http://wiki.ygego.prod/pages/viewpage.action?pageId=35201961
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/11/30 11:21
 * @menu 发送邮件处理类
 */
@Component
public class MailHandler {

    private static final Logger logger = LoggerFactory.getLogger(MailHandler.class);

    @DubboReference
    private SendMessageDubboService sendMessageDubboService;
    @Resource
    private SnowflakeHandler snowflakeHandler;
    @Resource
    private UserInfoHandler userInfoHandler;

    /**
     * 发送邮件
     *
     * @param mailTemplate 邮件模板
     * @param userIds      待发送用户ID集合
     * @param paramMap     短信模板变量参数，map参数，key为模板变量，value为具体值
     * @return {@link Long}
     */
    public Long sendMailByUserIds(MailTemplateEnum mailTemplate, List<Long> userIds, Map<String, String> paramMap) {
        List<String> emailList = userInfoHandler.getUserEmailList(userIds);
        return this.sendMailByMails(mailTemplate, emailList, paramMap);
    }

    /**
     * 发送邮件
     *
     * @param mailTemplate    邮件模板
     * @param receiveMailList 待发送邮箱列表
     * @param paramMap        短信模板变量参数，map参数，key为模板变量，value为具体值
     * @return {@link Long}
     */
    public Long sendMailByMails(MailTemplateEnum mailTemplate, List<String> receiveMailList, Map<String, String> paramMap) {
        long recordId = snowflakeHandler.nextId();
        SendMailDubboParam param = this.buildParam(mailTemplate, receiveMailList, paramMap);
        logger.info("{}-sendMail 待发送邮件参数：{}", recordId, JsonUtil.toJson(param));
        RdfaResult<MailSendVo> rdfaResult = sendMessageDubboService.sendMail(param);
        logger.info("{}-sendMail 返回结果：{}", recordId, JsonUtil.toJson(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            logger.error("发送邮件出现异常，异常原因：{}", rdfaResult.getMessage());
            return null;
        }
        logger.info("{}-sendMail 发送邮件成功，邮件记录ID：{}", recordId, rdfaResult.getData().getMailRecordId());
        return rdfaResult.getData().getMailRecordId();
    }

    private SendMailDubboParam buildParam(MailTemplateEnum mailTemplate, List<String> receiveMailList, Map<String, String> paramMap) {
        SendMailDubboParam param = new SendMailDubboParam();
        // 组件编码
        param.setBusiCode(mailTemplate.getBusiCode());
        // 模板编码
        param.setTemplateCode(mailTemplate.getTemplateCode());
        // 收件人邮箱，多个收件人用;分隔
        param.setReceiveMail(String.join(";", receiveMailList));
        // 模板中配置的动态参数，JSON字符串
        param.setJsonParams(JSON.toJSONString(paramMap));
        param.setParams(paramMap);
        return param;
    }
}
