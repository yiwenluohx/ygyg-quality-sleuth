package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.quality.sleuth.application.handler.AuthHandler;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.interfaces.core.AbstractController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

/**
 * 权限管理
 *
 * @author G·X
 * @version 1.0.0
 * @date: 2022/5/19 21:36
 * @menu 权限管理New
 */
@Validated
@RestController
@RequestMapping("/auth")
@Api(tags = "权限管理")
public class AuthController extends AbstractController {

    @Autowired
    private AuthHandler authHandler;

    /**
     * 添加单据主理人
     *
     * @return
     */
    @ApiOperation(value = "添加单据主理人")
    @PostMapping("/director/add")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult addDirector(@RequestBody SingleParam<Long> param) {
        authHandler.addUserRoleOnDataByNonDirector(param.get(), LocalContext.getUserId(), LocalContext.getFunctionCode(), LocalContext.getUserId(), LocalContext.getEid());
        return Resp.ok();
    }

    /**
     * 判断是否是场景Owner
     *
     * @return
     */
    @ApiOperation(value = "判断是否是场景Owner")
    @PostMapping("/owner/check")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<Integer> checkIsOwner(@RequestBody SingleParam<String> param) {
        Boolean isOwner = authHandler.checkIsOwner(LocalContext.getUserId(), param.get(), LocalContext.getEid());
        return Resp.ok(isOwner ? 1 : 0);
    }

}
