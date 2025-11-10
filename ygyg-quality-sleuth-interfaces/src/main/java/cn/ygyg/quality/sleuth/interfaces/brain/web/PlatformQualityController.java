package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.common.util.ApolloConfigUtil;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.BatchQueryParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ClassifyQueryParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.DeviationSearchParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.InfluenceRangeParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.*;
import cn.ygyg.quality.sleuth.interfaces.model.param.PlatformMonitoringParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.QualityIndexParam;
import cn.ygyg.quality.sleuth.interfaces.model.param.SupplierQualityParam;
import cn.ygyg.quality.sleuth.interfaces.model.vo.QualityMonitoringVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.QualityIndexVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.SupplierQualityVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 10:08
 * @menu 平台质量监督相关接口
 */
@RestController
@RequestMapping("/brain/platform/quality")
public class PlatformQualityController {

    @Autowired
    private ItemStatisticsAppService itemStatisticsAppService;
    @Autowired
    private ApolloConfigUtil apolloConfigUtil;

    @ApiOperation("质量监控（czy）")
    @PostMapping("/monitoring/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<QualityMonitoringVo>> alarmMonitoringQuery(@RequestBody @Valid PlatformMonitoringParam param) {
        SupplierQualityCmd supplierQualityCmd = BeanMapperUtils.copyProperties(param, SupplierQualityCmd.class);
        List<QualityMonitoringBo> qualityMonitoringBos = itemStatisticsAppService.alarmMonitoringQuery(supplierQualityCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(qualityMonitoringBos, QualityMonitoringVo.class));
    }

    @ApiOperation("供应商质量监督（czy）")
    @PostMapping("/supervision/search")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<SupplierQualityVo>> supplierQualitySearch(@RequestBody @Valid SupplierQualityParam param) {
        SupplierQualityCmd supplierQualityCmd = BeanMapperUtils.copyProperties(param, SupplierQualityCmd.class);
        PagedResultVo<SupplierQualityBo> supplierQualitySearch = itemStatisticsAppService.supplierQualitySearch(supplierQualityCmd);
        List<SupplierQualityVo> supplierQualityVos = BeanMapperUtils.copyProperties(supplierQualitySearch.getRecords(), SupplierQualityVo.class);
        return Resp.ok(PageConverter.pagedResult(supplierQualityVos, supplierQualitySearch.getTotal(), param.getPageNum(), param.getPageSize()));
    }

    @ApiOperation("质量质控执行情况查看-质量指标（czy）")
    @PostMapping("/index/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<QualityIndexVo>> qualityIndexQuery(@RequestBody QualityIndexParam param) {
        QualityIndexCmd qualityIndexCmd = BeanMapperUtils.copyProperties(param, QualityIndexCmd.class);
        List<QualityIndexBo> qualityIndexBos = itemStatisticsAppService.qualityIndexQuery(qualityIndexCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(qualityIndexBos, QualityIndexVo.class));
    }

    @ApiOperation("质量质控执行情况查看-质控商品统计（czy）")
    @PostMapping("/commodity/statistics/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CommodityStatisticsVo> commodityStatisticsQuery(@RequestBody QualityIndexParam param) {
        QualityIndexCmd qualityIndexCmd = BeanMapperUtils.copyProperties(param, QualityIndexCmd.class);
        CommodityStatisticsBo commodityStatisticsBo = itemStatisticsAppService.commodityStatisticsQuery(qualityIndexCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(commodityStatisticsBo, CommodityStatisticsVo.class));
    }

    @ApiOperation("质量质控执行情况查看-质量指标详情（czy）")
    @PostMapping("/index/detail")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<QualityIndexDetailVo> qualityIndexDetail(@RequestBody QualityIndexParam param) {
        QualityIndexCmd qualityIndexCmd = BeanMapperUtils.copyProperties(param, QualityIndexCmd.class);
        QualityIndexDetailBo qualityIndexBos = itemStatisticsAppService.qualityIndexDetail(qualityIndexCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(qualityIndexBos, QualityIndexDetailVo.class));
    }

    @ApiOperation("质量质控执行情况查看-基本详情（czy）")
    @PostMapping("/detail/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<qualityDetailQueryVo>> qualityDetailQuery(@RequestBody PlatformMonitoringParam param) {
        SupplierQualityCmd supplierQualityCmd = BeanMapperUtils.copyProperties(param, SupplierQualityCmd.class);
        List<qualityDetailQueryBo> qualityIndexBos = itemStatisticsAppService.qualityDetailQuery(supplierQualityCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(qualityIndexBos, qualityDetailQueryVo.class));
    }

    @ApiOperation("质量异常协同信息-质量异常信息（czy）")
    @PostMapping("/abnormal/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<QualityAbnormalVo> qualityAbnormalQuery(@RequestBody PlatformMonitoringParam param) {
        SupplierQualityCmd supplierQualityCmd = BeanMapperUtils.copyProperties(param, SupplierQualityCmd.class);
        QualityAbnormalBo qualityAbnormalBo = itemStatisticsAppService.qualityAbnormalQuery(supplierQualityCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(qualityAbnormalBo, QualityAbnormalVo.class));
    }

    @ApiOperation("质量异常协同信息-质控异常模块列表（czy）")
    @PostMapping("/abnormal/module")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<AbnormalModuleVo>> abnormalModuleQuery(@RequestBody PlatformMonitoringParam param) {
        SupplierQualityCmd supplierQualityCmd = BeanMapperUtils.copyProperties(param, SupplierQualityCmd.class);
        List<AbnormalModuleBo> abnormalModuleBos = itemStatisticsAppService.abnormalModuleQuery(supplierQualityCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(abnormalModuleBos, AbnormalModuleVo.class));
    }

    @ApiOperation("质量异常协同信息-影响范围（czy）")
    @PostMapping("/influence/range")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<InfluenceRangeVo> influenceRangeQuery(@RequestBody InfluenceRangeParam param) {
        InfluenceRangeCmd influenceRangeCmd = BeanMapperUtils.copyProperties(param, InfluenceRangeCmd.class);
        InfluenceRangeBo influenceRangeBo = itemStatisticsAppService.influenceRangeQuery(influenceRangeCmd);
        return Resp.ok(BeanMapperUtils.copyProperties(influenceRangeBo, InfluenceRangeVo.class));
    }

    @ApiOperation("质量异常协同信息-管理分类（czy）")
    @PostMapping("/classify/query")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<ArrayList<ClassifyQueryVo>> classifyQuery(@RequestBody ClassifyQueryParam param) {
        List<ClassifyQueryBo> classifyQuery = itemStatisticsAppService.classifyQuery(param.getEnterpriseId());
        return Resp.ok(BeanMapperUtils.copyProperties(classifyQuery, ClassifyQueryVo.class));
    }


}
