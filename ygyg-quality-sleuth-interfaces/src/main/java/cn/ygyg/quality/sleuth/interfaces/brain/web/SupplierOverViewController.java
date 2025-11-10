package cn.ygyg.quality.sleuth.interfaces.brain.web;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.pager.PagerModel;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.quality.framework.starter.config.Authorize;
import cn.quality.framework.starter.model.param.SingleParam;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsModel;
import cn.ygyg.quality.sleuth.application.model.bo.CheckProjectOverViewBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarnBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarnDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.SupplierScheduleQueryBo;
import cn.ygyg.quality.sleuth.application.service.api.ScheduleAppService;
import cn.ygyg.quality.sleuth.application.service.api.SupplierOverViewAppService;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckProjectOverViewVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckWarnDetailVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckWarnVo;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.SupplierScheduleQueryVo;
import cn.ygyg.quality.trace.client.dto.vo.SchedulePlanQueryVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;
import top.rdfa.framework.utils.collection.Lists;

import javax.validation.Valid;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 10:58
 * @menu 质控大脑生产方概览
 */
@RestController
@RequestMapping("/brain/overview")
public class SupplierOverViewController {

    @Autowired
    SupplierOverViewAppService supplierOverViewAppService;

    @Autowired
    ScheduleAppService scheduleAppService;

    /**
     * 质控统计
     *
     * @return
     */
    @ApiOperation(value = "质控统计")
    @PostMapping("/check/statistics")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckStatisticsModel> checkStatistics() {
        CheckStatisticsModel checkStatisticsModel = supplierOverViewAppService.checkStatistics(LocalContext.getEid());
        return Resp.ok(checkStatisticsModel);
    }

    /**
     * 客户质控实例
     *
     * @param pagerModel
     * @return
     */
    @ApiOperation(value = "客户质控实例")
    @PostMapping("/projects/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<PagedResultVo<CheckProjectOverViewVo>> queryProjects(@Valid @RequestBody PagerModel pagerModel) {
        PagedResultVo<CheckProjectOverViewBo> pagedResultVo = supplierOverViewAppService.queryProjects(pagerModel, LocalContext.getEid());
        List<CheckProjectOverViewVo> projectOverViewVos = BeanMapperUtils.copyProperties(pagedResultVo.getRecords(), CheckProjectOverViewVo.class);
        return Resp.ok(PageConverter.pagedResult(projectOverViewVos, pagedResultVo.getTotal(), pagedResultVo.getPageNum(), pagedResultVo.getPageSize()));
    }

    /**
     * 排产管理列表
     *
     * @return
     */
    @Authorize(type = Authorize.Type.OWNER)
    @ApiOperation(value = "排产管理列表")
    @PostMapping("/schedule/list")
    public RdfaResult<PagedResultVo<SupplierScheduleQueryVo>> queryNotSchedule(@Valid @RequestBody PagerModel pagerModel) {
        PagedResultVo<SupplierScheduleQueryBo> pageBoList = scheduleAppService.queryNotSchedule(LocalContext.getEid(), pagerModel.getPageNum(), pagerModel.getPageSize());
        List<SupplierScheduleQueryVo> queryVos = Lists.newArrayList();
        if (!pageBoList.getRecords().isEmpty())
            queryVos = BeanMapperUtils.copyProperties(pageBoList.getRecords(), SupplierScheduleQueryVo.class);
        return Resp.ok(PageConverter.pagedResult(queryVos, pageBoList.getTotal(), pagerModel.getPageNum(), pagerModel.getPageSize()));
    }

    /**
     * 待处理预警
     *
     * @return
     */
    @ApiOperation(value = "待处理预警")
    @PostMapping("/warn/list")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckWarnVo> queryCheckWarn() {
        CheckWarnBo checkWarnBo = supplierOverViewAppService.queryCheckWarn(LocalContext.getEid(), null, null);
        return Resp.ok(BeanMapperUtils.copyProperties(checkWarnBo, CheckWarnVo.class));
    }

    /**
     * 待处理预警-去处理详情
     *
     * @param itemTaskId 质检要项事件主键
     * @return
     */
    @ApiOperation(value = "待处理预警-去处理详情")
    @PostMapping("/warn/deal/get")
    @Authorize(type = Authorize.Type.OWNER)
    public RdfaResult<CheckWarnDetailVo> queryCheckWarnDetail(@Valid @RequestBody SingleParam<Long> itemTaskId) {
        CheckWarnDetailBo warnDetailBo = supplierOverViewAppService.queryCheckWarnDetail(itemTaskId.get());
        return Resp.ok(BeanMapperUtils.copyProperties(warnDetailBo, CheckWarnDetailVo.class));
    }

}
