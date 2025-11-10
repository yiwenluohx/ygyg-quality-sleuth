package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.user.client.dto.userinfo.vo.UserInfoDubboVO;
import cn.ygyg.user.client.dto.userinfo.vo.UserNamePhoneDubboVO;
import cn.ygyg.user.client.service.userinfo.UserInfoDubboService;
import com.alibaba.fastjson.JSON;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 封装获取用户相关信息
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/05/23
 */
@Component
public class UserInfoHandler {

    private final static Logger log = LoggerFactory.getLogger(UserInfoHandler.class);

    @DubboReference
    private UserInfoDubboService userInfoDubboService;

    /**
     * 得到用户名称
     *
     * @param userId
     * @return
     */
    public String getUserName(Long userId) {
        //调用获取用户信息方法
        UserInfoDubboVO userInfo = this.getUserInfo(userId);
        //判空处理，并返回值
        return userInfo == null ? "" : userInfo.getAccountName();
    }

    /**
     * 得到真实的名称
     *
     * @param userId
     * @return
     */
    public String getRealName(Long userId) {
        //调用获取用户信息方法
        UserInfoDubboVO userInfo = this.getUserInfo(userId);
        //判空处理，并返回值
        return userInfo == null ? "" : userInfo.getRealUserName();
    }

    /**
     * 获取用户手机号
     *
     * @param userId
     * @return
     */
    public String getUserPhone(Long userId) {
        //调用获取用户信息方法
        UserInfoDubboVO userInfo = this.getUserInfo(userId);
        //判空处理，并返回值
        return userInfo == null ? "" : userInfo.getPhoneNumber();
    }

    /**
     * 获取用户对象
     *
     * @param userId
     * @return
     * @author J·K
     * @version 1.0
     * @since 2021/9/13
     */
    public UserInfoDubboVO getUserInfo(Long userId) {
        UserInfoDubboVO userInfo = null;
        try {
            log.info("[user-client] - 批量获取用户信息，入参：{}", userId);
            RdfaResult<UserInfoDubboVO> userInfoRes = userInfoDubboService.queryUserInfoByUserId(userId);
            log.info("[user-client] - 批量获取用户信息，出参：{}", JSON.toJSONString(userInfoRes));
            //判断是否调用成功
            if (userInfoRes.isSuccess() && userInfoRes.getData() != null) {
                userInfo = userInfoRes.getData();
            }
        } catch (Exception ex) {
            //异常处理
            log.error("[user-client] - 批量获取用户信息 - M[queryUserInfoByUserId]，发生异常ex=" + ex);
        }
        return userInfo;
    }

    /**
     * 批量获取用户信息
     *
     * @param ids
     * @return
     */
    public List<UserInfoDubboVO> getUserInfoByIds(List<Long> ids) {
        try {
            log.info("[user-client] - 批量获取用户信息，入参：{}", ids);
            //开始调用用户dubbo接口
            RdfaResult<ArrayList<UserInfoDubboVO>> userInfoRes = userInfoDubboService.queryUserInfoByUserIds(ids);
            log.info("[user-client] - 批量获取用户信息，出参：{}", JSON.toJSONString(userInfoRes));
            //判断是否调用成功
            List<UserInfoDubboVO> result;
            if (userInfoRes.isSuccess() && (result = userInfoRes.getData()) != null) {
                return result;
            }
        } catch (Exception ex) {
            //异常处理
            log.error("[user-client] - 批量获取用户信息 - M[queryUserInfoByUserIds]，发生异常ex=" + ex);
        }
        throw new ServiceException("批量获取用户信息失败");
    }

    /**
     * 获取用户手机号列表
     *
     * @param userIds 用户id集合
     * @return {@link List}<{@link String}>
     */
    public List<String> getUserPhoneList(List<Long> userIds) {
        try {
            log.info("getUserPhoneList 请求参数：{}", userIds);
            RdfaResult<ArrayList<UserNamePhoneDubboVO>> rdfaResult = userInfoDubboService.queryUserListByIds(userIds);
            log.info("getUserPhoneList 返回结果：{}", JsonUtil.toJson(rdfaResult));
            if (rdfaResult.isSuccess() && rdfaResult.getData() != null) {
                return rdfaResult.getData().stream().map(UserNamePhoneDubboVO::getPhoneNumber).collect(Collectors.toList());
            }
        } catch (Exception e) {
            log.error("getUserPhoneList 获取用户手机号出现异常，异常原因：{}", e.getMessage());
        }
        return null;
    }

    /**
     * 获取用户邮件列表
     *
     * @param userIds 用户id集合
     * @return {@link List}<{@link String}>
     */
    public List<String> getUserEmailList(List<Long> userIds) {
        List<UserInfoDubboVO> userInfoByIds = this.getUserInfoByIds(userIds);
        return userInfoByIds.stream().map(UserInfoDubboVO::getUserEmail).collect(Collectors.toList());
    }
}
