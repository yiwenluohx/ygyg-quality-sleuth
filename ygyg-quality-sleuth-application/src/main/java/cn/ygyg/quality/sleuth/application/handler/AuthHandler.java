package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.core.exception.AuthException;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.auth.client.dto.RoleTypeOperationCodeDto;
import cn.ygyg.auth.client.dto.RoleUserDto;
import cn.ygyg.auth.client.dto.param.*;
import cn.ygyg.auth.client.enm.RoleTypeEnum;
import cn.ygyg.auth.client.service.AuthenticationDubboService;
import cn.ygyg.auth.client.service.AuthorizationDubboService;
import com.alibaba.fastjson.JSON;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import java.util.ArrayList;
import java.util.List;

/**
 * 权限
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 21:17
 */
@Component
public class AuthHandler {

    private static final Logger logger = LoggerFactory.getLogger(AuthHandler.class);

    @DubboReference
    private AuthorizationDubboService authorizationDubboService;

    @DubboReference
    private AuthenticationDubboService authenticationDubboService;

    /**
     * 判断是否场景owner，校验不通过则抛出异常
     *
     * @param userId       用户ID
     * @param functionCode 功能Code
     * @param eid          企业ID
     * @author J·K
     * @since: 2021/12/10 2:37 下午
     * @version 1.0
     */
    public void isOwner(Long userId, String functionCode, Long eid) {
        Boolean result = this.checkIsOwner(userId, functionCode, eid);
        if (!result) {
            throw new AuthException("当前用户不是场景owner，没有相应权限");
        }
    }

    /**
     * 判断用户在单据上是否可以进行某个操作（主要判断单据级别的操作权限 如：页面上的保存、发布、更新等）
     *
     * @param dataId
     * @param functionCode
     * @param apiPath
     * @param userId
     * @param eid
     * @author J·K
     * @since: 2021/12/10 2:44 下午
     * @version 1.0
     */
    public void operationAuth(Long dataId, String functionCode, String apiPath, Long userId, Long eid) {
        Boolean result = this.checkUserOperationOnData(dataId, functionCode, apiPath, userId, eid);
        logger.info("【功能权限校验】operationAuth权限校验参数及结果：dataId：{}, functionCode：{}, apiPath：{}, userId：{}, eid：{},result:{}", dataId, functionCode, apiPath, userId, eid, result);
        if (!result) {
            throw new AuthException("没有对应的操作权限，请联系管理员");
        }
    }

    /**
     * 校验在某个单据上是否有权限（主要用在 详情 页面的校验上）
     *
     * @param dataId
     * @param functionCode
     * @param userId
     * @param eid
     * @author J·K
     * @since: 2021/12/10 2:44 下午
     * @version 1.0
     */
    public void detailAuth(Long dataId, String functionCode, Long userId, Long eid) {
        // 调用接口获取用户权限
        logger.info("【功能权限校验】开始校验用户单据权限，请求参数：dataId：{}, functionCode：{}, userId：{}, eid：{}", dataId, functionCode, userId, eid);
        List<RoleTypeOperationCodeDto> codeDtoList = this.getRoleOperationOnDataByUserId(dataId, functionCode, userId, eid);
        // 如果获取到的权限信息为空，说明没有权限
        if (CollectionUtils.isEmpty(codeDtoList)) {
            throw new AuthException("没有对应的查看权限，请联系管理员");
        }
    }

    /**
     * 场景owner\单据详情\单据操作 有其一即可
     *
     * @param dataId
     * @param functionCode
     * @param apiPath
     * @param userId
     * @param eid
     */
    public void onceAuth(Long dataId, String functionCode, String apiPath, Long userId, Long eid) {
        Boolean result = this.checkIsOwner(userId, functionCode, eid);
        if (!result) {
            List<RoleTypeOperationCodeDto> codeDtoList = this.getRoleOperationOnDataByUserId(dataId, functionCode, userId, eid);
            result = !CollectionUtils.isEmpty(codeDtoList);
        }
        if (!result) {
            result = this.checkUserOperationOnData(dataId, functionCode, apiPath, userId, eid);
        }
        if (!result) {
            throw new AuthException("当前用户没有相应权限");
        }
    }

    /**
     * 授权用户成为场景单据上的单据主理人（主要用在 新增 的操作上）
     *
     * @param dataId       单据id
     * @param authUserId   被授权的用户id
     * @param functionCode 功能编码 对应 【平台组件整理】表中的【组件编码】
     * @param optUserId    操作人的用户id
     * @param eid          企业id
     * @return
     * @author J·K
     * @since: 2021/12/10 2:47 下午
     * @version 1.0
     */
    public Boolean addUserRoleOnData(Long dataId, Long authUserId, String functionCode, Long optUserId, Long eid) {
        // 用户ID集合
        List<Long> userIdList = Lists.newArrayList();
        userIdList.add(authUserId);
        return this.addUserRoleOnData(dataId, userIdList, functionCode, RoleTypeEnum.DIRECTOR, optUserId, eid);
    }

    /**
     * 授权用户成为场景单据上的单据主理人（主要用在 新增 的操作上）
     *
     * @param dataId       单据id
     * @param authUserId   被授权的用户id
     * @param functionCode 功能编码 对应 【平台组件整理】表中的【组件编码】
     * @param optUserId    操作人的用户id
     * @param eid          企业id
     * @return
     * @author J·K
     * @since: 2021/12/10 2:47 下午
     * @version 1.0
     */
    public Boolean addUserRoleOnDataByNonDirector(Long dataId, Long authUserId, String functionCode, Long optUserId, Long eid) {

        List<Long> userIdList = this.getUserIdList(dataId, functionCode, eid, RoleTypeEnum.DIRECTOR);
        if (org.apache.dubbo.common.utils.CollectionUtils.isEmpty(userIdList)) {
            return addUserRoleOnData(dataId, authUserId, functionCode, optUserId, eid);
        }
        logger.info("已经添加主理人dataId={},functionCode={},userIdList={}", dataId, functionCode, userIdList);
        return false;
    }

    /**
     * 获取一个场景下的一条单据上的单据主理人、单据协同主理人2个角色的人员列表
     *
     * @param dataId       单据ID
     * @param functionCode 功能编码
     * @param userId       用户ID
     * @param eid          企业ID
     * @return
     * @author J·K
     * @since: 2021/12/10 2:55 下午
     * @version 1.0
     **/
    public List<RoleUserDto> getDirectorRelatedUserList(Long dataId, String functionCode, Long userId, Long eid) {
        AuthenticationUserDataParam param = new AuthenticationUserDataParam();
        param.setDataId(dataId);
        param.setFunctionCode(functionCode);
        param.setUserId(userId);
        param.setEnterpriseId(eid);
        logger.info("【获取单据主理人、单据协同主理人列表】调用【getDirectorRelatedUserList】接口开始，请求参数：{}", JSON.toJSONString(param));
        RdfaResult<ArrayList<RoleUserDto>> rdfaResult = authenticationDubboService.getDirectorRelatedUserList(param);
        logger.info("【获取单据主理人、单据协同主理人列表】调用【getDirectorRelatedUserList】接口结束，dataId={},返回内容：{}", dataId, JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            throw new ServiceException("获取单据主理人、单据协同主理人列表失败，失败原因：" + rdfaResult.getMessage());
        }
        return rdfaResult.getData();
    }

    /**
     * 获取一个场景下的场景owner的用户列表
     *
     * @param functionCode 功能编码
     * @param enterpriseId 企业id（当前产品组件所属的企业id）
     * @return {@link List}<{@link Long}>
     */
    public List<Long> getOwnerUserList(String functionCode, Long enterpriseId) {
        logger.info("【获取一个场景下的场景owner的用户列表】调用【getOwnerUserList】接口开始，请求参数：functionCode：{}，enterpriseId：{}", functionCode, enterpriseId);
        RdfaResult<ArrayList<Long>> rdfaResult = authenticationDubboService.getOwnerUserList(functionCode, enterpriseId);
        logger.info("【获取一个场景下的场景owner的用户列表】调用【getOwnerUserList】接口结束，返回结果：{}", JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            throw new ServiceException("获取一个场景下的场景owner的用户列表失败，失败原因：" + rdfaResult.getMessage());
        }
        return rdfaResult.getData();
    }

    /**
     * 获取一条单据上某种角色类型的用户列表
     *
     * @param dataId       单据ID
     * @param functionCode 功能编码
     * @param eid          企业ID
     * @param roleTypeEnum 角色类型枚举
     * @return
     * @author J·K
     * @since: 2021/12/10 2:55 下午
     * @version 1.0
     **/
    public List<Long> getUserIdList(Long dataId, String functionCode, Long eid, RoleTypeEnum roleTypeEnum) {
        AuthenticationGetUserIdListParam param = new AuthenticationGetUserIdListParam();
        param.setDataId(dataId);
        param.setFunctionCode(functionCode);
        param.setEnterpriseId(eid);
        param.setRoleTypeEnum(roleTypeEnum);
        logger.info("【获取一条单据上某种角色类型的用户列表】调用【getUserIdList】接口开始，请求参数：{}", JSON.toJSONString(param));
        RdfaResult<ArrayList<Long>> rdfaResult = authenticationDubboService.getUserIdList(param);
        logger.info("【获取一条单据上某种角色类型的用户列表】调用【getUserIdList】接口结束，dataId={},返回内容：{}", dataId, JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            throw new ServiceException("获取一条单据上某种角色类型的用户列表失败，失败原因：" + rdfaResult.getMessage());
        }
        return rdfaResult.getData();
    }

    /**
     * 判断用户是否是场景owner,
     *
     * @param userId       用户ID
     * @param functionCode 功能Code
     * @param eid          企业ID
     * @return true or false
     * @author J·K
     * @since: 2021/12/10 2:36 下午
     * @version 1.0
     */
    public Boolean checkIsOwner(Long userId, String functionCode, Long eid) {
        if (userId == null || StringUtils.isEmpty(functionCode) || eid == null) {
            throw new ServiceException("请求参数不完整，请检查参数（用户ID、功能编码、企业ID）");
        }
        logger.info("【功能权限校验】调用【checkIsOwner】接口开始，请求参数：userId：{}，functionCode：{}，eid：{}", userId, functionCode, eid);
        RdfaResult<Boolean> rdfaResult = authenticationDubboService.checkIsOwner(userId, functionCode, eid);
        logger.info("【功能权限校验】调用【checkIsOwner】接口结束，返回内容：{}", JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            throw new AuthException("判断用户是否是场景owner接口调用失败，失败原因：" + rdfaResult.getMessage());
        }
        return rdfaResult.getData();
    }

    /**
     * 检查用户在一条单据上是否可以进行对应操作（主要判断单据级别的操作权限 如：页面上的保存、发布、更新等）
     *
     * @param dataId       单据ID
     * @param functionCode 功能CODE
     * @param apiPath      api路由
     * @param userId       用户ID
     * @param eid          企业ID
     * @return
     * @author J·K
     * @since: 2021/12/10 2:52 下午
     * @version 1.0
     **/
    private Boolean checkUserOperationOnData(Long dataId, String functionCode, String apiPath, Long userId, Long eid) {
        if (dataId == null || StringUtils.isEmpty(functionCode) || StringUtils.isEmpty(apiPath) || userId == null || eid == null) {
            throw new ServiceException("请确保单据ID、功能CODE、api路由、用户ID和企业ID都有值");
        }
        AuthenticationUserOperationOnDataParam param = new AuthenticationUserOperationOnDataParam();
        // 单据id
        param.setDataId(dataId);
        // 组件编码
        param.setFunctionCode(functionCode);
        // 网关层暴露的api路径
        param.setApiPath(apiPath);
        // 用户id
        param.setUserId(userId);
        // 企业id
        param.setEnterpriseId(eid);
        logger.info("【功能权限校验】调用【checkUserOperationOnData】接口开始，请求参数：{}", JSON.toJSONString(param));
        RdfaResult<Boolean> rdfaResult = authenticationDubboService.checkUserOperationOnData(param);
        logger.info("【功能权限校验】调用【checkUserOperationOnData】接口结束，dataId={},返回内容：{}", dataId, JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            throw new ServiceException("检查用户在一条单据上是否可以进行对应操作接口调用失败，失败原因：" + rdfaResult.getMessage());
        }
        return rdfaResult.getData();
    }

    /**
     * 获取用户在一条单据上是否有权限（主要用在 详情 页面的校验上）
     *
     * @param dataId       单据id
     * @param functionCode 功能编码
     * @param userId       用户id
     * @param eid          企业id
     * @return
     * @author J·K
     * @since: 2021/12/10 2:50 下午
     * @version 1.0
     */
    private List<RoleTypeOperationCodeDto> getRoleOperationOnDataByUserId(Long dataId, String functionCode, Long userId, Long eid) {
        AuthenticationRoleOperationParam param = new AuthenticationRoleOperationParam();
        // 单据ID
        param.setDataId(dataId);
        // 功能CODE
        param.setFunctionCode(functionCode);
        // 用户ID
        param.setUserId(userId);
        // 企业ID
        param.setEnterpriseId(eid);
        // 调用dubbo接口获取用户在某个单据上的权限
        logger.info("【功能权限校验】调用【getRoleOperationOnDataByUserId】接口开始，请求参数：{}", JSON.toJSONString(param));
        RdfaResult<ArrayList<RoleTypeOperationCodeDto>> rdfaResult = authenticationDubboService.getRoleOperationOnDataByUserId(param);
        logger.info("【功能权限校验】调用【getRoleOperationOnDataByUserId】接口结束，dataId={},返回内容：{}", dataId, JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            throw new ServiceException("获取用户单据权限失败，失败原因：" + rdfaResult.getMessage());
        }
        return rdfaResult.getData();
    }

    /**
     * 授权用户成为场景单据上的某种角色（主要用在 新增 的操作上）
     *
     * @param dataId       单据id
     * @param userIdList   被授权的用户id集合
     * @param functionCode 功能编码 对应 【平台组件整理】表中的【组件编码】
     * @param roleType     添加操作的角色类型（单据主理人，协同主理人，协同组成员、决策组成员、最终决策人 ）
     * @param optUserId    操作人的用户id
     * @param eid          企业id
     * @return
     */
    private Boolean addUserRoleOnData(Long dataId, List<Long> userIdList, String functionCode, RoleTypeEnum roleType, Long optUserId, Long eid) {
        AuthorizationUserRoleOnDataParam param = new AuthorizationUserRoleOnDataParam();
        // 用户ID集合
        param.setUserIdList(userIdList);
        // 功能CODE
        param.setFunctionCode(functionCode);
        // 操作用户ID
        param.setOperationUserId(optUserId);
        // 企业ID
        param.setEnterpriseId(eid);
        // 角色类型枚举
        param.setRoleTypeEnum(roleType);
        // 单据ID
        param.setDataId(dataId);
        // 调用Dubbo接口
        logger.info("【功能权限校验】调用接口开始，接口方法【addUserRoleOnData】，请求参数：{}", JSON.toJSONString(param));
        RdfaResult<Boolean> rdfaResult = authorizationDubboService.addUserRoleOnData(param);
        logger.info("【功能权限校验】调用接口结束，【addUserRoleOnData】单据ID：{}，返回内容：{}", dataId, JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess()) {
            String message = String.format("授权用户【%s】角色失败，失败信息：%s", roleType.getRoleTypeName(), rdfaResult.getMessage());
            throw new ServiceException(message);
        }
        return rdfaResult.getData();
    }
}
