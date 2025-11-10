package cn.ygyg.quality.sleuth.application.handler;

import cn.ygyg.customer.client.dto.vo.UserInfoVO;
import cn.ygyg.quality.sleuth.common.enums.WorkbenchNotifyEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.workbench.client.enums.RoleTypeEnum;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 实例授权请求发起 - 发送工作台代办消息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/4/7 10:01
 * @menu 实例授权请求发起 - 发送工作台代办消息
 */
@Component
public class SendStagingMsgHandler {

    @Autowired
    private WorkbenchNotifyHandler workbenchNotifyHandler;
    @Autowired
    private CustomerHandler customerHandler;

    /**
     * 发送工作台代办
     * @param eid  企业ID
     * @param url  跳转地址url
     * @param bizDataIdTag 单据ID
     */
    public void sendAuthProject(Long eid,String url,Long bizDataIdTag){

        WorkbenchNotifyEnum workbenchNotifyEnum = WorkbenchNotifyEnum.SLEUTH_PROJECT_AUTHORIZATION;
        WorkbenchNotifyHandler notifyHandler = workbenchNotifyHandler.useTemplate(workbenchNotifyEnum,bizDataIdTag);
        //获取接收消息的管理员ID集合
        ArrayList<UserInfoVO> userInfoVOS = customerHandler.batchQueryEntAdmins(Lists.newArrayList(eid));
        List<Long> adminIds = userInfoVOS.stream().map(x -> x.getUserId()).collect(Collectors.toList());

        //如果上下文中企业ID为空，用户ID为空  操作人信息给0
        Long userId = LocalContext.getUserId()==null ? 0L:LocalContext.getUserId();
        Long eId = LocalContext.getEid()==null ? 0L:LocalContext.getEid();

        notifyHandler.addOpUserInfo(userId,eId)
                .addNotifyUserIdsAndRoleType(adminIds, RoleTypeEnum.ENTERPRISE_ADMIN.getCode())
                .addNotifyContent("平台向您发起了一份“质控中心合作备忘录”，请及时签署")
                .addParams("eid",eid+"");


        notifyHandler.sendWorkbenchNotifyMq();
    }
}
