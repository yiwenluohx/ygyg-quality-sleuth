package cn.ygyg.quality.sleuth.interfaces.interceptor;

import cn.quality.framework.core.exception.AuthException;
import cn.quality.framework.core.utils.EnvUtils;
import cn.quality.framework.starter.config.AbstractAuthInterceptorAdapter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.quality.sleuth.application.handler.AuthHandler;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.AntPathMatcher;
import org.springframework.web.method.HandlerMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Locale;
import java.util.Optional;

/**
 * 权限拦截器
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 11:36
 */
public class AuthorizeInterceptor extends AbstractAuthInterceptorAdapter {

    private final static Logger logger = LoggerFactory.getLogger(AuthorizeInterceptor.class);

    /**
     * h5 url前缀
     */
    private static final String H5_URL_PREFIX = "/api/**";

    /**
     * 权限Handler
     */
    @Autowired
    private AuthHandler authHandler;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (handler instanceof HandlerMethod) {

            AntPathMatcher antPathMatcher = new AntPathMatcher();
            String uri = request.getRequestURI();

            if (antPathMatcher.match(H5_URL_PREFIX, uri)) {
                //如果是H5的路径则不允许pc端请求
            } else {
                //否则是PC端的请求
            }

            //将前端的eid和userid存入threadlocal
            Long xeid = Optional.ofNullable(getXeid(request)).orElse(null);

            Long userId = getUserId(request);
            LocalContext.setLocalContext(xeid, userId, getFunctionCode(request), getUriPath(request));

            HandlerMethod h = (HandlerMethod) handler;
            Authorize annotation = h.getMethodAnnotation(Authorize.class);
            if (null != annotation && !isDevEnv() && !isFilterAuth()) {
                // 企业ID
                Long eid = getEid(request, annotation);
                // 功能CODE
                String functionCode = LocalContext.getFunctionCode();
                // urlPath
                String urlPath = LocalContext.getUri();
                // 单据ID
                Long dataId = Optional.ofNullable(getXDataId(request)).orElse(null);
                if (dataId == null) {
                    dataId = getDataId(request, annotation);
                }
                // 注解鉴权类型
                Authorize.Type annotationType = annotation.type();
                logger.info("权限拦截校验，请求参数 --> 请求路径：{}，urlPath：{}，annotationType：{}，dataId：{}，functionCode：{}，userId：{}，eid：{}", request.getRequestURL(), urlPath, annotationType, dataId, functionCode, userId, eid);
                // 判断相应权限操作
                if (null == userId || null == eid) {
                    throw new AuthException(String.format("缺少鉴权参数，userId:%s,eid:%s", userId, eid));
                }
                if (dataId <= 0L && !annotationType.equals(Authorize.Type.OTHER)) {
                    // 单据dataId如果为空或者小于0，默认校验场景owner的权限
                    annotationType = Authorize.Type.OWNER;
                }
                if (annotationType.equals(Authorize.Type.OWNER)) {
                    logger.info("权限拦截校验 -- 场景owner权限校验");
                    // 判断当前用户是否是场景owner
                    authHandler.isOwner(userId, functionCode, eid);
                } else if (annotationType.equals(Authorize.Type.BILL_DETAIL)) {
                    logger.info("权限拦截校验 -- 单据详情权限校验");
                    // 判断当前用户在当前功能CODE上是否有单据详情的查看权限
                    authHandler.detailAuth(dataId, functionCode, userId, eid);
                } else if (annotationType.equals(Authorize.Type.BILL_ACTION)) {
                    logger.info("权限拦截校验 -- 单据操作权限校验");
                    // 判断当前用户在当前功能CODE上是否有单据的操作权限
                    authHandler.operationAuth(dataId, functionCode, urlPath, userId, eid);
                } else if (annotationType.equals(Authorize.Type.ONCE_AUTH)) {
                    logger.info("权限拦截校验 -- 场景owner\\单据详情\\单据操作 有其一即可");
                    authHandler.onceAuth(dataId, functionCode, urlPath, userId, eid);
                }
            }
        }
        return super.preHandle(request, response, handler);
    }

    /**
     * 当前环境是否为dev
     *
     * @return boolean
     */
    private boolean isDevEnv() {
        return EnvUtils.getEnv().toLowerCase(Locale.ROOT).contains("dev");
    }

    private boolean isFilterAuth() {
        String auth = System.getProperties().getProperty("filterAuth");
        if (StringUtils.isNotBlank(auth) && auth.equals("Y")) {
            return true;
        }
        return false;
    }


    /**
     * 获取企业信息
     *
     * @param request    请求
     * @param annotation 注释
     * @return {@link Long}
     */
    public Long getEid(HttpServletRequest request, Authorize annotation) {
        Long eid = super.getEid(request, annotation);
        eid = Optional.ofNullable(eid).orElse(LocalContext.getEid());
        Optional.ofNullable(eid).orElseThrow(() -> new AuthException("企业id未能成功获取"));
        return eid;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        logger.info("ThreadLocal-------------触发删除用户信息----------");
        LocalContext.clear();
    }

    /**
     * 获取X-DataId
     *
     * @param request
     * @return
     */
    public Long getXDataId(HttpServletRequest request) {
        try {
            return Long.parseLong(request.getHeader("x-dataId"));
        } catch (Exception e) {
            logger.warn("[AbstractAuthInterceptorAdapter]->获取Header里面的x-dataId异常,请求路径:{},异常信息:{}", request.getRequestURI(), e.getMessage());
        }
        return null;
    }

}
