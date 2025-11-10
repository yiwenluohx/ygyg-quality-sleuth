package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.customer.client.dto.vo.EnterpriseVO;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.framework.web.controller.BaseController;
import cn.ygyg.goods.data.client.dto.GoodsDetailDubboDto;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.UserInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.DictBo;
import cn.ygyg.quality.sleuth.application.model.cmd.DictQueryParam;
import cn.ygyg.quality.sleuth.application.handler.DictHandler;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.common.enums.EnterpriseIdentityEnum;
import cn.ygyg.quality.sleuth.common.enums.EnterpriseTypeEnum;
import cn.ygyg.quality.sleuth.interfaces.model.param.BaseSupportProductBatchParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.EnterpriseQueryParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.BaseSupportProductBatchVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.DictVo;
import cn.ygyg.quality.trace.client.dto.vo.QueryGoodsByProdBatchDto;
import cn.ygyg.quality.trace.client.service.TraceCodeInfoDubboService;
import com.google.common.collect.Lists;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections4.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 10:47
 * @menu 基础数据接口New
 */
@Api(tags = "基础数据接口")
@RestController
@RequestMapping("/base")
public class BaseSupportController extends BaseController {

    /**
     * 日志
     */
    private final static Logger logger = LoggerFactory.getLogger(BaseSupportController.class);

    @Autowired
    private DictHandler dictHandler;

    @Autowired
    private CustomerHandler customerHandler;

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;

    @Autowired
    private QualityTraceHandler qualityTraceHandler;

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    /**
     * 通过dictCode获取字典信息
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "通过dictCode获取字典信息")
    @PostMapping("/dict/query")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<DictVo>> getInfoByDictCode(@Valid @RequestBody DictQueryParam param) {
        List<DictBo> dictBoList = dictHandler.getDictList(param.getDictCode(), param.getChildrenDictCode());
        return Resp.ok(BeanMapperUtils.copyProperties(dictBoList, DictVo.class));
    }

    /**
     * 查询采购商列表
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "查询采购商列表")
    @PostMapping("/buyer/list")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PagedResultVo<EnterpriseInfoModel>> buyerList(@Valid @RequestBody EnterpriseQueryParam param) {
        return Resp.ok(customerHandler.queryEnterpriseIdentityInfo(EnterpriseTypeEnum.BUYER, null,
                param.getEnterpriseName(), param.getEnterpriseCode(), null, param.getPageNum(), param.getPageSize()));
    }

    /**
     * 查询生产商列表
     *
     * @param param
     * @return
     */
    @ApiOperation(value = "查询生产商列表")
    @PostMapping("/producer/list")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<PagedResultVo<EnterpriseInfoModel>> producerList(@Valid @RequestBody EnterpriseQueryParam param) {
        return Resp.ok(customerHandler.queryEnterpriseIdentityInfo(EnterpriseTypeEnum.SUPPLIER, EnterpriseIdentityEnum.PRODUCER,
                param.getEnterpriseName(), param.getEnterpriseCode(), null, param.getPageNum(), param.getPageSize()));
    }

    /**
     * 查询企业员工信息
     *
     * @param eid
     * @return
     */
    @ApiOperation(value = "查询企业员工信息")
    @PostMapping("/ent/user/list")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<UserInfoModel>> queryEnterpriseUser(@Valid @RequestBody SingleParam<Long> eid) {
        return Resp.ok(customerHandler.queryEnterpriseRelationInfo(Collections.singletonList(eid.get())));
    }

    /**
     * 通过企业id查询企业信息
     *
     * @param eid
     * @return
     */
    @ApiOperation(value = "通过企业id查询企业信息")
    @PostMapping("/entinfo/get")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<EnterpriseInfoModel> queryEnterpriseInfo(@Valid @RequestBody SingleParam<Long> eid) {
        List<EnterpriseVO> enterpriseVOList = customerHandler.batchEntInfo(Collections.singletonList(eid.get()));
        if (CollectionUtils.isNotEmpty(enterpriseVOList)) {
            return Resp.ok(BeanMapperUtils.copyProperties(enterpriseVOList.get(0), EnterpriseInfoModel.class));
        }
        return Resp.ok();
    }

    /**
     * 查询已经授权的企业
     *
     * @return
     */
    @ApiOperation(value = "查询已授权的企业列表")
    @PostMapping("/auth/enterprises")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<EnterpriseInfoModel>> queryAuthEnterpriseInfo() {
        return Resp.ok(sleuthProjectAppService.queryAuthEnterpriseInfo());
    }


    /**
     * 通过批次号获取批次信息列表
     *
     * @return
     */
    @ApiOperation(value = "通过批次号获取批次信息列表")
    @PostMapping("/trace/product/batch")
    @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<BaseSupportProductBatchVo>> traceProductBatch(@Validated @RequestBody BaseSupportProductBatchParam param) {
        // 获取批次信息
        List<QueryGoodsByProdBatchDto> pbList = this.qualityTraceHandler.findBatchByNo(param.getBatchNo(), param.getCategoryCodeList(), param.getEnterpriseId());
        if (CollectionUtils.isEmpty(pbList)) return Resp.ok(Lists.newArrayList());
        // 获取商品信息
        List<String> goodCodes = pbList.stream().map(QueryGoodsByProdBatchDto::getGoodsCode).collect(Collectors.toList());
        // 获取商品信息
        List<GoodsDetailDubboDto> goodsList = this.goodsDataHandler.findGoodsDetailByUniqueCodes(goodCodes);
        Map<String, GoodsDetailDubboDto> goodsMap = goodsList.stream().collect(Collectors.toMap(k -> k.getGoodsCode(), v -> v, (k1, k2) -> k1));
        // 获取企业名称
        List<Long> eidList = pbList.stream().map(QueryGoodsByProdBatchDto::getEnterpriseId).collect(Collectors.toList());
        Map<Long, String> entNameMap = this.customerHandler.batchEntName(eidList);
        // 分装数据
        List<BaseSupportProductBatchVo> resultData = pbList.stream().map(x -> {
            BaseSupportProductBatchVo vo = new BaseSupportProductBatchVo();
            vo.setBatchNo(x.getProductionBatchNo());
            GoodsDetailDubboDto goods = goodsMap.get(x.getGoodsCode());
            vo.setCategoryName(goods != null ? goods.getCategoryName() : "");
            vo.setGoodsCode(x.getGoodsCode());
            vo.setGoodsName(goods != null ? goods.getGoodsName() : "");
            vo.setEnterpriseId(x.getEnterpriseId());
            vo.setEnterpriseName(entNameMap.get(x.getEnterpriseId()));

            return vo;
        }).collect(Collectors.toList());
        return Resp.ok(resultData);
    }


}
