package cn.ygyg.quality.sleuth.application.handler;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.customer.client.dto.param.AuthCategoryParam;
import cn.ygyg.customer.client.dto.param.AuthSupplierParam;
import cn.ygyg.customer.client.dto.param.EnterpriseStaffRelationDubboParam;
import cn.ygyg.customer.client.dto.vo.*;
import cn.ygyg.customer.client.service.AuthCategoryDubboService;
import cn.ygyg.customer.client.service.EnterpriseStaffRelationDubboService;
import cn.ygyg.customer.client.service.ManagementDubboService;
import cn.ygyg.customer.client.service.QualityAuthManagementDubboService;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.UserInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.common.enums.EnterpriseIdentityEnum;
import cn.ygyg.quality.sleuth.common.enums.EnterpriseTypeEnum;
import com.alibaba.fastjson.JSON;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.dubbo.config.annotation.DubboReference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import top.rdfa.framework.biz.ro.PagedRdfaResult;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author: wuxuenan
 * @Description: 客户管理接口
 * @Date: 2021/10/30 上午10:33
 */
@Component
public class CustomerHandler {

    private final static Logger log = LoggerFactory.getLogger(CustomerHandler.class);

    @DubboReference
    private ManagementDubboService managementDubboService;

    @DubboReference
    private QualityAuthManagementDubboService qualityAuthManagementDubboService;

    @DubboReference
    private AuthCategoryDubboService authCategoryDubboService;

    @DubboReference
    private EnterpriseStaffRelationDubboService enterpriseStaffRelationDubboService;

    /**
     * 获取企业相关人员信息
     *
     * @param eidList
     * @return
     */
    public List<UserInfoModel> queryEnterpriseRelationInfo(List<Long> eidList) {
        EnterpriseStaffRelationDubboParam relationDubboParam = new EnterpriseStaffRelationDubboParam();
        relationDubboParam.setEnterpriseIdList(eidList);
        relationDubboParam.setRelationStatus(new Byte("1"));
//        relationDubboParam.setLabelList(Collections.singletonList(new Byte("1")));
        log.info("[customer-client] - 获取企业相关人员信息，入参:{}", JSON.toJSONString(relationDubboParam));
        RdfaResult<ArrayList<UserDubboVO>> rdfaResult = enterpriseStaffRelationDubboService.queryEnterpriseRelationInfo(relationDubboParam);
        log.info("[customer-client] - 获取企业相关人员信息,出参：{}", JSON.toJSONString(rdfaResult));
        if (rdfaResult.isSuccess()) {
            return BeanMapperUtils.copyProperties(rdfaResult.getData(), UserInfoModel.class);
        }
        return Lists.newArrayList();
    }

    /**
     * 查询供应商企业信息
     *
     * @param typeEnum
     * @param entName      可选
     * @param entCode      可选
     * @param eidList      可选
     * @param identityEnum
     * @param entName      可选
     * @param entCode      可选
     * @param pageNum
     * @param pageSize
     * @return
     */
    public PagedResultVo<EnterpriseInfoModel> queryEnterpriseIdentityInfo(EnterpriseTypeEnum typeEnum, EnterpriseIdentityEnum identityEnum, String entName, String entCode, List<Long> eidList, int pageNum, int pageSize) {
        AuthSupplierParam param = new AuthSupplierParam();
        param.setEnterpriseName(entName);
        param.setEnterpriseCode(entCode);
        param.setAuthIdentityTypeDictCode(String.valueOf(typeEnum.getCode()));
        if (identityEnum != null) {
            param.setAuthIdentityDictCodeList(Collections.singletonList(String.valueOf(identityEnum.getCode())));
        }
        param.setEnterpriseIdList(eidList);
        param.setPageNum(pageNum);
        param.setPageSize(pageSize);
        log.info("[customer-client] - 查询供应商企业信息，入参:{}", JSON.toJSONString(param));
        PagedRdfaResult<AuthSupplierIdentityVO> rdfaResult = authCategoryDubboService.queryEnterpriseIdentityInfo(param);
        log.info("[customer-client] - 查询供应商企业信息,出参：{}", JSON.toJSONString(rdfaResult));
        if (rdfaResult.isSuccess() && CollectionUtils.isNotEmpty(rdfaResult.getData())) {
            List<EnterpriseInfoModel> enterpriseInfoModels = BeanMapperUtils.copyProperties(rdfaResult.getData(), EnterpriseInfoModel.class);
            return PageConverter.pagedResult(enterpriseInfoModels, rdfaResult.getTotalCount(), pageNum, pageSize);
        }
        return PageConverter.pagedResult(pageNum, pageSize);
    }

    /**
     * 批量获取企业信息
     *
     * @param eidList
     * @return
     */
    public List<EnterpriseVO> batchEntInfo(List<Long> eidList) {
        log.info("[user-client - batchQueryEntInfo] - 获取企业信息，入参：{}", JSON.toJSONString(eidList));
        RdfaResult<ArrayList<EnterpriseVO>> rdfaResult = qualityAuthManagementDubboService.batchQueryEntInfo(eidList);
        log.info("[user-client - batchQueryEntInfo] - 获取企业信息，返回结果：{}", JSON.toJSONString(rdfaResult));
        if (rdfaResult.isSuccess()) {
            return rdfaResult.getData();
        }
        return Lists.newArrayList();
    }

    /**
     * 批量获取企业ID和名称映射关系
     *
     * @param eidList 开斋节列表
     * @return {@link Map}<{@link Long}, {@link String}>
     */
    public Map<Long, String> batchEntName(List<Long> eidList) {
        return this.batchEntInfo(eidList).stream().collect(Collectors.toMap(EnterpriseVO::getEnterpriseId, EnterpriseVO::getEnterpriseName, (k1, k2) -> k1));
    }

    /**
     * 获取企业名称
     *
     * @param eid 企业ID
     * @return {@link Map}<{@link Long}, {@link String}>
     */
    public String entName(Long eid) {
        Optional<EnterpriseVO> first = this.batchEntInfo(Lists.newArrayList(eid)).stream().findFirst();
        return first.isPresent() ? first.get().getEnterpriseName() : null;
    }

    /**
     * 获取企业供应商身份类的类目列表
     *
     * @param eid 企业ID
     * @return
     */
    public List<CategoryBaseBo> querySupplierCategory(Long eid) {
        // 封装请求数据
        AuthCategoryParam param = new AuthCategoryParam();
        param.setEnterpriseId(eid);
        log.info("获取企业供应商身份类的类目列表，入参：{}", JSON.toJSONString(param));
        RdfaResult<ArrayList<AuthCategoryRouteVo>> rdfaResult = this.authCategoryDubboService.querySupplierCategoryInfo(param);
        log.info("获取企业供应商身份类的类目列表，出参：{}", JSON.toJSONString(rdfaResult));
        if (rdfaResult.isSuccess()) {
            return BeanMapperUtils.copyProperties(rdfaResult.getData(), CategoryBaseBo.class);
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

}
