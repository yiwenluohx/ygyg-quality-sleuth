package cn.ygyg.quality.sleuth.application.consumer;

import cn.ygyg.auth.client.enm.RoleTypeEnum;
import cn.ygyg.quality.sleuth.application.handler.WorkbenchNotifyHandler;
import cn.ygyg.quality.sleuth.application.model.bo.UserRoleChangeMsgBo;
import cn.ygyg.quality.sleuth.common.enums.WorkbenchNotifyEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanService;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.dubbo.common.utils.CollectionUtils;
import org.apache.rocketmq.common.message.MessageExt;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import top.rdfa.framework.mq.RdfaMqListener;
import top.rdfa.framework.rocketmq.annotation.MessageModel;
import top.rdfa.framework.rocketmq.annotation.RocketMQMessageListener;

import javax.annotation.Resource;
import java.nio.charset.StandardCharsets;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 监听用户功能权限变更
 *
 * @author G·X
 * @version 1.0.0
 * @date: 2022/05/23 21:17
 */
@Service("userRoleChangeMqConsumer")
@RocketMQMessageListener(topic = "${rocketmq.user.role.change.topic}",
        consumerGroup = "${rocketmq.user.role.change.group}",
        selectorExpression = "${rocketmq.user.role.change.tag}",
        maxReconsumeTimes = 3,
        messageModel = MessageModel.CLUSTERING
)
public class UserRoleChangeMqConsumer implements RdfaMqListener<MessageExt> {

    private final static Logger logger = LoggerFactory.getLogger(UserRoleChangeMqConsumer.class);

    @Resource
    private WorkbenchNotifyHandler workbenchNotifyHandler;
    @Resource
    private SleuthCheckPlanService sleuthCheckPlanService;

    @Override
    public void onMessage(MessageExt messageExt) {
        // 消息ID
        String msgId = messageExt.getMsgId();
        // 消息内容
        String msgBody = new String(messageExt.getBody(), StandardCharsets.UTF_8);
        // 反序列化
        UserRoleChangeMsgBo msgBo = JSONObject.parseObject(msgBody, UserRoleChangeMsgBo.class);
        logger.info("UserRoleChangeMqConsumer_正在消费消息，functionCode：{}，msgId：{}，msgBody：{}", msgBo.getFunctionCode(), msgId, msgBody);
        // 判断functionCode是否需要发送工作台消息，需要替换为对应的功能编码
        if (CollectionUtils.isEmpty(msgBo.getUserIdList())) {
            logger.info("UserRoleChangeMqConsumer_用户列表为空，忽略本次消息");
        }
        if (WorkbenchNotifyEnum.getNotifyEnum(msgBo.getFunctionCode()) != null) {
            // 排除发送给自己的工作台通知
            List<Long> notifyUserIdList = msgBo.getUserIdList().stream().filter(x -> !x.equals(msgBo.getOperationUserId())).collect(Collectors.toList());
            msgBo.setUserIdList(notifyUserIdList);
            // 发送工作台通知
            this.sendUserRoleChangeNotify(msgBo);
        }
    }

    /**
     * 给工作台发送消息
     *
     * @param msgBo
     * @return
     * @author guoxin
     * @version 1.0
     * @date 2022-01-07 09:49:58
     **/
    private void sendUserRoleChangeNotify(UserRoleChangeMsgBo msgBo) {
        logger.info("UserRoleChangeMqConsumer_准备给工作台发送消息, 请求参数：{}", JSON.toJSONString(msgBo));
        WorkbenchNotifyEnum notifyEnum = WorkbenchNotifyEnum.getNotifyEnum(msgBo.getFunctionCode());
        WorkbenchNotifyHandler notifyHandler = workbenchNotifyHandler.useTemplate(notifyEnum, msgBo.getDataId())
                .addNotifyUserIdsAndRoleType(msgBo.getUserIdList(), msgBo.getRoleTypeId())
                .addOpUserInfo(msgBo.getOperationUserId(), msgBo.getEnterpriseId())
                .addParams("eid", msgBo.getEnterpriseId() + "")
                .addParams("dataId", msgBo.getDataId() + "");
        if (RoleTypeEnum.COORDINATION_DIRECTOR.getRoleTypeId().equals(msgBo.getRoleTypeId())) {
            notifyHandler.addNotifyContent("您有一个" + notifyEnum.getNotifyName() + "需要协同处理，请您及时参与，去处理" + msgBo.getDataId());
        }
        if (RoleTypeEnum.COORDINATION_MEMBER.getRoleTypeId().equals(msgBo.getRoleTypeId())) {
            notifyHandler.addNotifyContent("您有一个" + notifyEnum.getNotifyName() + "需要发表意见，请您及时参加讨论，去讨论" + msgBo.getDataId());
        }
        if (WorkbenchNotifyEnum.PLAN_USER_ROLE_CHANGE.getFunctionCode().equals(msgBo.getFunctionCode())) {
            // 根据方案编号 查询 最大版本的方案信息
            List<SleuthCheckPlan> sleuthCheckPlans = sleuthCheckPlanService.selectByPlanNo(msgBo.getDataId() + "");
            Optional<SleuthCheckPlan> checkPlanOptional = sleuthCheckPlans.stream().max(Comparator.comparing(SleuthCheckPlan::getDataVersion));
            SleuthCheckPlan sleuthCheckPlan = checkPlanOptional.orElse(new SleuthCheckPlan());
            notifyHandler.addParams("standardId", sleuthCheckPlan.getStandardId() + "")
                    .addParams("planId", sleuthCheckPlan.getPlanId() + "");
        }
        notifyHandler.sendWorkbenchNotifyMq();
        logger.info("UserRoleChangeMqConsumer_发送工作台消息完成");
    }

}
