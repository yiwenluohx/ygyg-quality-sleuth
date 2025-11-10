package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.starter.config.Authorize;
import cn.ygyg.framework.web.controller.BaseController;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.service.api.ScheduleAppService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.BatchRelProject;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import cn.ygyg.quality.trace.client.dto.vo.GoodsBatchNoVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 数据订正支持控制器
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/1 15:14
 * @menu 数据订正支持控制器
 */
@Api(tags = "数据订正支持控制器", value = "数据订正支持控制器")
@RestController
@RequestMapping("/amendsupport")
public class AmendSupportController extends BaseController {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(AmendSupportController.class);

    @Autowired
    private SleuthCheckProjectService projectService;

    @Autowired
    private QualityTraceHandler qualityTraceHandler;

    @Autowired
    private ScheduleAppService scheduleAppService;

    /**
     * 项目真正批处理
     * 实例发布后，未关联到的生产批次，进行手动数据关联
     *
     * @param projectId   项目id
     * @param minusMonths 推移月
     * @param batchId     一码追溯批次ID
     * @return {@link RdfaResult}<{@link Long}>
     */
    @PostMapping("/projectRealBatch")
    @ApiOperation(value = "实例发布后，未关联到的生产批次，进行手动数据关联")
    public RdfaResult<Long> projectRealBatch(@RequestParam(required = true) Long projectId,
                                             @RequestParam(required = false) Integer minusMonths,
                                             @RequestParam(required = false) Long batchId) {
        // 计算推移时间
        minusMonths = minusMonths == null ? 5 : minusMonths;
        // 获取实例
        SleuthCheckProject project = projectService.selectById(projectId);
        Assert.isNotNull(project, "实例不存在", Level.INFO);
        // 调用查询批次信息
        List<GoodsBatchNoVo> batchList = qualityTraceHandler.queryBatchNoList(project.getEnterpriseId(), project.getCategoryUniqueCode());
        // 如果返回不为空，则进行批次关联
        if (!CollectionUtils.isEmpty(batchList)) {
            LocalDateTime minDate = LocalDateTime.now().minusMonths(minusMonths).with(LocalTime.MAX);
            List<BatchRelProject> batchRelList = batchList.stream()
                    .filter(x -> (x.getProductionDate() != null && minDate.isBefore(DateUtils.Date2LocalDateTime(x.getProductionDate()))))
                    .map(x -> new BatchRelProject(x.getGoodsCode(), x.getProductionBatchId(), x.getBatchNo(), x.getProductionDate()))
                    .collect(Collectors.toList());
            // 如果批次ID不为空，且大于0，则进行过滤
            if (batchId != null && batchId > 0) {
                batchRelList = batchRelList.stream().filter(f -> f.getBatchId().equals(batchId)).collect(Collectors.toList());
            }
            // 代用自动关联
            this.scheduleAppService.createBatchRelProjectOfAutomatic(project.getProjectId(), project.getCategoryUniqueCode(), project.getEnterpriseId(), batchRelList, true, null);
        }
        return Resp.ok();
    }


}
