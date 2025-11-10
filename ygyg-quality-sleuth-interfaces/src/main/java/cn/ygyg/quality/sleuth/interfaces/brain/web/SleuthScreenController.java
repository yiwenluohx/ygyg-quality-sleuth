package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.customer.client.dto.vo.UserInfoVO;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.bo.SleuthScreenItemDetailBo;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ScreenSearchBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ScreenDetailCmd;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.QueryProductionDdateParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ScreenDetailParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.param.ScreenWarnInfoParam;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.ScreenWarnInfoVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.SleuthItemDetailVo;
import cn.ygyg.quality.sleuth.interfaces.model.vo.ScreenSearchVo;
import cn.ygyg.quality.trace.client.dto.param.ProductionPlanCountParam;
import cn.ygyg.quality.trace.client.dto.vo.ProductionPlanCountVo;
import cn.ygyg.user.client.dto.enterprise.vo.EnterpriseIdNameDubboVO;
import com.google.common.collect.Lists;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.validation.Valid;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 全链大屏数据
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/11 15:18
 * @menu 大屏接口
 */
@RestController
@RequestMapping("/screen/center")
public class SleuthScreenController {


    @Autowired
    ItemStatisticsAppService itemStatisticsAppService;

    @Autowired
    private QualityTraceHandler qualityTraceHandler;
    @Autowired
    private EnterpriseHandler enterpriseHandler;


    /**
     * 项检测详情
     *
     * @param param
     * @return
     */
    @ApiOperation("大屏检测详情")
    @PostMapping("/item/detail")
    // @Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ArrayList<SleuthItemDetailVo>> checkedDetail(@RequestBody @Validated ScreenDetailParam param) {
        List<SleuthScreenItemDetailBo> detailBoList = itemStatisticsAppService.checkDetail(BeanMapperUtils.copyProperties(param, ScreenDetailCmd.class));
        return Resp.ok(BeanMapperUtils.copyProperties(detailBoList, SleuthItemDetailVo.class));
    }


    /**
     * 大屏信息生产批次
     *
     * @return
     */
    @ApiOperation(value = "大屏信息生产批次")
    @PostMapping("/query/screen/search")
    //@Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ScreenSearchVo> queryScreenSearch(@Valid @RequestBody SingleParam<Integer> clssType) {
        List<ScreenSearchBo> screenSearchBos = itemStatisticsAppService.queryScreenSearch(clssType.get());
        ScreenSearchVo build = ScreenSearchVo.build(screenSearchBos);
        List<ScreenSearchVo.EnterpriseInfo> enterpriseInfos = build.getEnterpriseInfos();
        if (CollectionUtils.isNotEmpty(enterpriseInfos)) {
            List<Long> eid = enterpriseInfos.stream().map(it -> it.getEnterpriseId()).collect(Collectors.toList());
            List<EnterpriseIdNameDubboVO> enterpriseIdNameDubboVOS = enterpriseHandler.queryEnterpriseInfoByIds(eid);
            Map<Long, String> collect = enterpriseIdNameDubboVOS.stream().collect(Collectors.toMap(it -> it.getEnterpriseId(), it -> it.getEnterpriseName(), (o1, o2) -> o1));
            for (ScreenSearchVo.EnterpriseInfo enterpriseInfo : enterpriseInfos) {
                String enName = collect.get(enterpriseInfo.getEnterpriseId());
                if (enName != null) {
                    enterpriseInfo.setEnterpriseName(enName);
                }
            }
        }

        return Resp.ok(build);
    }


    /**
     * 大屏信息生产数量
     *
     * @return
     */
    @ApiOperation(value = "大屏信息生产数量")
    @PostMapping("/production/date")
    //@Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<String> productionDate(@Valid @RequestBody QueryProductionDdateParam queryProductionDdateParam) {
        ProductionPlanCountParam param = new ProductionPlanCountParam();
        param.setGoodsCode(queryProductionDdateParam.getGoodsCode());
        param.setEid(queryProductionDdateParam.getEnterpriseId());
        param.setBatchNo(queryProductionDdateParam.getBatchNo());
        param.setBatchId(queryProductionDdateParam.getBatchId());
        List<ProductionPlanCountVo> productionPlanCountVos = qualityTraceHandler.queryProductPlans(Lists.newArrayList(param));
        return Resp.ok(productionPlanCountVos.stream().map(it -> it.getPlanProductCount() + "").findFirst().orElse("0"));
    }


    @ApiOperation(value = "大屏弹窗预警")
    @PostMapping("/warn/item/info")
    //@Authorize(type = Authorize.Type.OTHER)
    public RdfaResult<ScreenWarnInfoVo> warnInfo(@Valid @RequestBody ScreenWarnInfoParam queryProductionDdateParam) {

        ScreenWarnInfoVo result = new ScreenWarnInfoVo();
        Long enterpriseId = queryProductionDdateParam.getEnterpriseId();
        ArrayList<UserInfoVO> userInfoVOS = enterpriseHandler.batchQueryEntAdmins(Lists.newArrayList(enterpriseId));

        if (CollectionUtils.isNotEmpty(userInfoVOS)) {
            result.setAdminUserPhone(userInfoVOS.get(0).getPhoneNumber());
            result.setAdminUserName(userInfoVOS.get(0).getRealUserName());
        }

        Date maxCheckTimeByItemName = itemStatisticsAppService.getMaxCheckTimeByItemName(queryProductionDdateParam.getEnterpriseId(), queryProductionDdateParam.getBatchNo(), queryProductionDdateParam.getItemName());
        result.setReportTime(maxCheckTimeByItemName);
        return Resp.ok(result);
    }


}
