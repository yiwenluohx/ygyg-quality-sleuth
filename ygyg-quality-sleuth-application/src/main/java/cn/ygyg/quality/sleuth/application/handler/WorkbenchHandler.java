package cn.ygyg.quality.sleuth.application.handler;

import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.workbench.client.dto.param.AddBatchUserSystemMessageParam;
import cn.ygyg.workbench.client.dto.param.AddSystemMessageParam;
import cn.ygyg.workbench.client.service.SystemMessageDubboService;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/17 14:31
 * @menu 工作台
 */

@Component
public class WorkbenchHandler {

    private final static Logger log = LoggerFactory.getLogger(WorkbenchHandler.class);

    @DubboReference
    SystemMessageDubboService systemMessageDubboService;

    /**
     * 发送系统消息
     *
     * @param userId               消息所属人ID 必传
     * @param messageTitle         消息标题，最大50字符 必传
     * @param messageContent       消息内容 最大200字符
     * @param pcUrl                跳转的链接地址，不包含域名的相对地址，最大300字符
     * @param appUrl               跳转的链接地址，不包含域名的相对地址，最大300字符
     * @param urlText              URL文本,点击跳转链接对应的字,最大10字符
     * @param createByEnterpriseId 创建人企业ID
     * @param createByUserId       创建人用户ID
     */
    public void sendSystemMessage(Long userId, String messageTitle, String messageContent, String pcUrl,
                                  String appUrl, String urlText, Long createByEnterpriseId, Long createByUserId) {
        AddSystemMessageParam messageParam = new AddSystemMessageParam();
        messageParam.setUserId(userId);
        messageParam.setMessageTitle(messageTitle);
        messageParam.setMessageContent(messageContent);
        messageParam.setPcUrl(pcUrl);
        messageParam.setAppUrl(appUrl);
        messageParam.setUrlText(urlText);
        messageParam.setCreateByEnterpriseId(createByEnterpriseId);
        messageParam.setCreateByUserId(createByUserId);
        log.info("调用工作台服务,发送系统消息,入参:{}", JsonUtil.toJson(messageParam));
        try {
            RdfaResult rdfaResult = systemMessageDubboService.addSystemMessage(messageParam);
            log.info("调用工作台服务,发送系统消息,出参:{}", JsonUtil.toJson(rdfaResult));
        } catch (Exception e) {
            log.error("调用工作台服务,发送系统消息出现异常:{}", e.getMessage());
        }
    }

    /**
     * 批量发送系统消息-相同的消息发给多个人
     *
     * @param userIdList           消息所属人ID集合 必传
     * @param messageTitle         消息标题，最大50字符 必传
     * @param messageContent       消息内容 最大200字符
     * @param pcUrl                跳转的链接地址，不包含域名的相对地址，最大300字符
     * @param appUrl               跳转的链接地址，不包含域名的相对地址，最大300字符
     * @param urlText              URL文本,点击跳转链接对应的字,最大10字符
     * @param createByEnterpriseId 创建人企业ID
     * @param createByUserId       创建人用户ID
     */
    public void sendSystemMessageBatch(List<Long> userIdList, String messageTitle, String messageContent, String pcUrl,
                                       String appUrl, String urlText, Long createByEnterpriseId, Long createByUserId) {
        AddBatchUserSystemMessageParam messageParam = new AddBatchUserSystemMessageParam();
        messageParam.setUserIds(userIdList);
        messageParam.setMessageTitle(messageTitle);
        messageParam.setMessageContent(messageContent);
        messageParam.setPcUrl(pcUrl);
        messageParam.setAppUrl(appUrl);
        messageParam.setUrlText(urlText);
        messageParam.setCreateByEnterpriseId(createByEnterpriseId);
        messageParam.setCreateByUserId(createByUserId);
        log.info("调用工作台服务,批量发送系统消息,入参:{}", JsonUtil.toJson(messageParam));
        try {
            RdfaResult rdfaResult = systemMessageDubboService.addBatchUserSystemMessage(messageParam);
            log.info("调用工作台服务,批量发送系统消息,出参:{}", JsonUtil.toJson(rdfaResult));
        } catch (Exception e) {
            log.error("调用工作台服务,批量发送系统消息出现异常:{}", e.getMessage());
        }
    }

}
