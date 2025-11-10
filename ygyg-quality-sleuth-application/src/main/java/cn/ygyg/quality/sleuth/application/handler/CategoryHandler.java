/*
package cn.ygyg.quality.sleuth.application.handler;

import cn.ygyg.customer.client.dto.param.AuthCategoryParam;
import cn.ygyg.customer.client.dto.vo.AuthCategoryRouteVo;
import cn.ygyg.customer.client.service.AuthCategoryDubboService;
import cn.ygyg.quality.sleuth.application.model.bo.AuthCategoryBo;
import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.common.utils.CollectionUtils;
import com.google.common.collect.Lists;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

*/
/**
 * 类目dubbo封装类
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/7 17:55
 * @menu 类目dubbo封装类
 *//*

@Component
public class CategoryHandler {

    */
/**
     * 日志
     *//*

    private final static Logger log = LoggerFactory.getLogger(CategoryHandler.class);

    @DubboReference
    private AuthCategoryDubboService authCategoryDubboService;

    */
/**
     * 获取企业供应商身份类的类目列表
     *
     * @param eid 企业ID
     * @return {@link List}<{@link AuthCategoryBo}>
     *//*

    public List<AuthCategoryBo> selectSupplierCategoryList(Long eid) {
        // 判断入参
        if (eid == null || eid < 0) return null;
        // 封装请求数据
        AuthCategoryParam param = new AuthCategoryParam();
        param.setEnterpriseId(eid);
        log.info("请求客户管理-[querySupplierCategoryInfo]-获取企业供应商身份类认证类目列表，入参：{}", JSON.toJSONString(param));
        RdfaResult<ArrayList<AuthCategoryRouteVo>> result = this.authCategoryDubboService.querySupplierCategoryInfo(param);
        log.info("请求客户管理-[querySupplierCategoryInfo]-获取企业供应商身份类认证类目列表，出参：{}", JSON.toJSONString(result));
        ArrayList<AuthCategoryRouteVo> categoryList = null;
        // 判断是否返回成功
        if (result.isSuccess() && !CollectionUtils.isEmpty(categoryList = result.getData())) {
            return categoryList.stream().map(x -> new AuthCategoryBo(x.getCategoryId(), x.getCategoryUniqueCode(), x.getCategoryName(), x.getCategoryNamePath())).collect(Collectors.toList());
        }
        return Lists.newArrayList();
    }

}
*/
