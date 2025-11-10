package cn.ygyg.quality.sleuth.application.consumer;

import cn.quality.framework.core.utils.DateUtils;
import cn.ygyg.quality.sleuth.application.model.ContractSignDto;
import cn.ygyg.quality.sleuth.common.enums.AuthorizationStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectAuthorization;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectAuthorizationService;
import org.apache.rocketmq.common.message.MessageExt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import top.rdfa.framework.mq.RdfaMqListener;
import top.rdfa.framework.rocketmq.annotation.MessageModel;
import top.rdfa.framework.rocketmq.annotation.RocketMQMessageListener;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/4/6 11:26
 */
@Service("enterpriseSleuthAuthedMqConsumer")
@RocketMQMessageListener(
        topic = "${rocketmq.enterprise.contract.sign.topic}",
        consumerGroup = "${rocketmq.enterprise.contract.sign.consumer}",
        maxReconsumeTimes = 3,
        messageModel = MessageModel.CLUSTERING
)
public class EnterpriseSleuthAuthedMqConsumer implements RdfaMqListener<MessageExt> {

    private static Logger logger = LoggerFactory.getLogger(EnterpriseSleuthAuthedMqConsumer.class);

    @Autowired
    SleuthCheckProjectAuthorizationService authorizationService;

    @Override
    public void onMessage(MessageExt messageExt) {
        String message = new String(messageExt.getBody(), StandardCharsets.UTF_8);
        logger.info("EnterpriseSleuthAuthedMqConsumer receive msg:{}",message);
        ContractSignDto contractSignDto = JsonUtil.toBean(message, ContractSignDto.class);

        SleuthCheckProjectAuthorization authorization = queryByContractId(contractSignDto.getContractId());
        if(Objects.isNull(authorization)){
            logger.info("query SleuthCheckProjectAuthorization is null,msg:{}",message);
            return;
        }
        authorization.setProjectAuthorizationId(authorization.getProjectAuthorizationId());
        authorization.setContractId(contractSignDto.getContractId());
        authorization.setContractCode(contractSignDto.getContractCode());
        authorization.setContractName(contractSignDto.getContractName());
        authorization.setContractCategory(Long.valueOf(contractSignDto.getContractCategory()));
        authorization.setAuthStatus(AuthorizationStateEnum.BE_AUTHORIZED.getType());
        authorization.setSignFinishTime(DateUtil.parseToDate(contractSignDto.getSignFinishTime(), DateUtils.FMT_DEFAULT_DATATIME));

        authorizationService.update(authorization);
    }


    private SleuthCheckProjectAuthorization queryByContractId(Long contractId){
        SleuthCheckProjectAuthorization authorization = new SleuthCheckProjectAuthorization();
        authorization.setContractId(contractId);
        authorization.setDeleteFlag(YesOrNo._0.getCode());
        return authorizationService.selectOne(authorization);
    }



}
