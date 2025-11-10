package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.customer.client.dto.param.EnterpriseByCategoryParam;
import cn.ygyg.customer.client.dto.vo.EnterpriseDubboVO;
import cn.ygyg.customer.client.dto.vo.UserInfoVO;
import cn.ygyg.customer.client.service.ManagementDubboService;
import cn.ygyg.customer.client.service.QualityAuthManagementDubboService;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.user.client.dto.enterprise.vo.EnterpriseIdNameDubboVO;
import cn.ygyg.user.client.service.enterprise.EnterpriseInfoDubboService;
import com.alibaba.fastjson.JSON;
import org.apache.commons.compress.utils.Lists;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import top.rdfa.framework.biz.ro.PagedRdfaResult;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 封装获取企业相关信息
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/05/23
 */

@Component
public class EnterpriseHandler {

    private static final Logger log = LoggerFactory.getLogger(EnterpriseHandler.class);

    @DubboReference
    private ManagementDubboService managementDubboService;

    @DubboReference
    private EnterpriseInfoDubboService enterpriseInfoDubboService;

    @DubboReference
    private QualityAuthManagementDubboService qualityAuthManagementDubboService;

    /**
     * 获取企业信息
     *
     * @param eid 企业ID
     * @return
     */
    public EnterpriseIdNameDubboVO enterpriseInfo(Long eid) {
        log.info("请求[user-queryEnterpriseName],获取企业名称，企业ID：{}", eid);
        try {
            RdfaResult<EnterpriseIdNameDubboVO> entRes = enterpriseInfoDubboService.queryEnterpriseName(eid);
            log.info("请求[user-queryEnterpriseName],获取企业名称，出参：{}", JSON.toJSONString(entRes));
            if (entRes.isSuccess() && entRes.getData() != null) {
                return entRes.getData();
            }
        }catch (Exception e){
            log.info("query enterpriseInfo error eid:{}",eid,e);
        }
        return null;
    }


    public List<EnterpriseIdNameDubboVO> queryEnterpriseInfoByIds(List<Long> entIds){
        if(CollectionUtils.isEmpty(entIds)){
            return Lists.newArrayList();
        }
        try {
            RdfaResult<ArrayList<EnterpriseIdNameDubboVO>> rdfaResult = enterpriseInfoDubboService.queryEnterpriseNameList(entIds);
            if (rdfaResult.isSuccess() && rdfaResult.getData() != null) {
                return rdfaResult.getData();
            }
        }catch (Exception e){
            log.info("query enterpriseInfo error eidList:{}",JSON.toJSONString(entIds),e);
        }
        return Lists.newArrayList();
    }


    /**
     * 批量查询企业管理员信息（真实名称、手机号、邮箱、用户ID）
     *
     * @param entIds 企业ID集合
     * @return {@link HashMap}<{@link Long}, {@link List}<{@link Map}<{@link String}, {@link String}>>>
     */
    public ArrayList<UserInfoVO> batchQueryEntAdmins(List<Long> entIds) {
        log.info("[CustomerHandler.batchQueryEntAdmins]请求参数：{}", entIds);
        RdfaResult<ArrayList<UserInfoVO>> rdfaResult = qualityAuthManagementDubboService.batchQueryEntAdmins(entIds);
        log.info("[CustomerHandler.batchQueryEntAdmins]返回结果：{}", JSON.toJSONString(rdfaResult));
        if (!rdfaResult.isSuccess() || rdfaResult.getData() == null || rdfaResult.getData().isEmpty()) {
            log.error("[CustomerHandler.batchQueryEntAdmins]请求异常，异常原因：{}", rdfaResult.getMessage());
            return null;
        }
        return rdfaResult.getData();
    }

    /**
     * 获取企业名称
     *
     * @param eid 企业ID
     * @return
     */
    public String getEntName(Long eid) {
        EnterpriseIdNameDubboVO ent = this.enterpriseInfo(eid);
        if (ent == null) return "";
        return ent.getEnterpriseName();
    }
}
