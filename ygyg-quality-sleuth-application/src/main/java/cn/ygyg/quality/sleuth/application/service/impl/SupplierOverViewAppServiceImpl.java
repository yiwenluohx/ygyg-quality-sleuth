package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.pager.PagerModel;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsModel;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckProjectOverViewBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarnBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarnDetailBo;
import cn.ygyg.quality.sleuth.application.service.api.SupplierOverViewAppService;
import cn.ygyg.quality.sleuth.common.enums.ProjectStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckProjectBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.trace.client.dto.param.SchedulePlanQueryParam;
import cn.ygyg.quality.trace.client.dto.vo.SchedulePlanQueryVo;
import com.github.pagehelper.Page;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 11:13
 * @menu
 */
@Service
public class SupplierOverViewAppServiceImpl implements SupplierOverViewAppService {

    @Autowired
    SleuthCheckProjectService checkProjectService;
    @Autowired
    EnterpriseEquipmentService enterpriseEquipmentService;
    @Autowired
    BrainProjectProductionBatchRelService productionBatchRelService;
    @Autowired
    BrainCheckItemTaskService checkItemTaskService;
    @Autowired
    BrainCheckItemTaskDetailService checkItemTaskDetailService;
    @Autowired
    GoodsDataHandler goodsDataHandler;
    @Autowired
    QualityTraceHandler traceHandler;

    @Override
    public CheckStatisticsModel checkStatistics(Long eid) {
        CheckStatisticsModel statisticsModel = new CheckStatisticsModel();
        List<SleuthCheckProject> checkProjects = checkProjectService.selectValidByEnterpriseId(eid);
        statisticsModel.setCategoryList(checkProjects.stream().map(x ->
                x.getCategoryUniqueCode()).distinct().collect(Collectors.toList()));
        List<EnterpriseEquipment> enterpriseEquipments = enterpriseEquipmentService.selectEquipmentsByEid(eid);
        statisticsModel.setIotList(enterpriseEquipments.stream().map(x ->
                x.getEquipmentName()).collect(Collectors.toList()));
        //批次统计
        SchedulePlanQueryParam queryParam = new SchedulePlanQueryParam();
        queryParam.setEid(LocalContext.getEid());
        PagedResultVo<SchedulePlanQueryVo> pagedResultVo = traceHandler.schedulePlanQueryWithPage(queryParam);
        statisticsModel.setBatchCount(Math.toIntExact(pagedResultVo.getTotal()));
        queryParam.setProjectFlag(YesOrNo._1.getCode());
        PagedResultVo<SchedulePlanQueryVo> pagedResultVo1 = traceHandler.schedulePlanQueryWithPage(queryParam);
        statisticsModel.setCheckBatchCount(Math.toIntExact(pagedResultVo1.getTotal()));
        //实例统计
        List<Long> projectIdList = checkProjects.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        if (CollectionUtils.isNotEmpty(projectIdList)) {
            List<BrainProjectProductionBatchRel> productionBatchRels = productionBatchRelService.queryByProjectIdList(projectIdList);
            statisticsModel.setRunProjectsList(productionBatchRels.stream().map(x -> String.valueOf(x.getProjectId())).distinct()
                    .collect(Collectors.toList()));
        }
        statisticsModel.setProjectsList(checkProjects.stream().map(x -> x.getProjectName()).collect(Collectors.toList()));
        return statisticsModel;
    }

    @Override
    public PagedResultVo<CheckProjectOverViewBo> queryProjects(PagerModel pagerModel, Long eid) {
        CheckProjectCmd checkProjectCmd = new CheckProjectCmd();
        checkProjectCmd.setEid(eid);
        checkProjectCmd.setState(ProjectStateEnum.VALID.getCode());
        checkProjectCmd.setPageNum(pagerModel.getPageNum());
        checkProjectCmd.setPageSize(pagerModel.getPageSize());
        Page<CheckProjectBo> projectBoPage = checkProjectService.checkProjectSearch(checkProjectCmd);
        if (CollectionUtils.isEmpty(projectBoPage.getResult())) {
            return PageConverter.pagedResult(pagerModel.getPageNum(), pagerModel.getPageSize());
        }
        List<CheckProjectOverViewBo> projectOverViewBos = BeanMapperUtils.copyProperties(projectBoPage.getResult(), CheckProjectOverViewBo.class);
        //通过类目codes获取类目名称全路径
        List<String> codes = projectOverViewBos.stream().map(x -> x.getCategoryUniqueCode()).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBoList = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        Map<String, String> categoryMap = categoryBaseBoList.stream().collect(Collectors.toMap(x -> x.getCategoryUniqueCode(), x -> x.getCategoryName(), (x1, x2) -> x1));
        List<Long> projectIdList = projectOverViewBos.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        //查询质控的批次 放入历史质控批次
        List<BrainProjectProductionBatchRel> productionBatchRels = productionBatchRelService.queryByProjectIdList(projectIdList);
        Map<Long, List<BrainProjectProductionBatchRel>> map = productionBatchRels.stream().collect(
                Collectors.groupingBy(x -> x.getProjectId()));
        projectOverViewBos.forEach(x -> {
            List<BrainProjectProductionBatchRel> batchRels = map.get(x.getProjectId());
            if (CollectionUtils.isNotEmpty(batchRels)) {
                x.setBatchCheckCount(Math.toIntExact(batchRels.stream().map(z -> z.getProductionBatchId()).distinct().count()));
            } else {
                x.setBatchCheckCount(0);
            }
            x.setCategoryName(categoryMap.get(x.getCategoryUniqueCode()));
        });
        return PageConverter.pagedResult(projectOverViewBos, pagerModel.getPageNum(), pagerModel.getPageSize());
    }

    @Override
    public CheckWarnBo queryCheckWarn(Long eid, Long projectId, List<Long> batchIdList) {
        CheckWarnBo checkWarnBo = new CheckWarnBo();
        //根据企业查询
        List<BrainCheckItemTask> checkItemTaskList = checkItemTaskService.queryCheckWarn(eid, projectId, batchIdList);
        List<CheckWarnBo.CheckWarn> checkWarns = BeanMapperUtils.copyProperties(checkItemTaskList, CheckWarnBo.CheckWarn.class);
        checkWarnBo.setCheckWarnList(checkWarns);
        //如果实例id不为空 说明是实时监控 需要查询任务详情
        if (projectId != null) {
            List<Long> taskIds = checkItemTaskList.stream().map(x -> x.getItemTaskId()).collect(Collectors.toList());
            if (CollectionUtils.isNotEmpty(taskIds)) {
                List<BrainCheckItemTaskDetail> itemTaskDetails = checkItemTaskDetailService.listByTaskIds(taskIds);
                Map<Long, List<BrainCheckItemTaskDetail>> map = itemTaskDetails.stream().collect(Collectors.groupingBy(x ->
                        x.getItemTaskId()));
                checkWarnBo.getCheckWarnList().forEach(x -> {
                    List<BrainCheckItemTaskDetail> taskDetails = map.get(x.getItemTaskId());
                    if (CollectionUtils.isNotEmpty(taskDetails)) {
                        x.setAbnormalItemNames(taskDetails.stream().map(z -> {
                            ItemRuleConfig ruleConfig = JsonUtil.toBean(z.getRuleConfig(), ItemRuleConfig.class);
                            return StringUtils.isNotBlank(ruleConfig.getSzValueName()) ? ruleConfig.getSzValueName() : ruleConfig.getJhValueName();
                        }).collect(Collectors.joining(",")));
                    }
                });
            }
        } else {
            Map<Integer, List<BrainCheckItemTask>> map = checkItemTaskList.stream().collect(
                    Collectors.groupingBy(x -> x.getScopeType()));
            List<BrainCheckItemTask> batchList = map.get(1);
            List<BrainCheckItemTask> productList = map.get(0);
            if (CollectionUtils.isNotEmpty(batchList)) {
                checkWarnBo.setAbnormalBatchList(batchList.stream().map(x ->
                        x.getProductionBatchId()).collect(Collectors.toList()));
            }
            if (CollectionUtils.isNotEmpty(productList)) {
                checkWarnBo.setAbnormalProductList(productList.stream().map(x ->
                        x.getGoodsCode()).collect(Collectors.toList()));
            }
        }
        return checkWarnBo;
    }

    @Override
    public CheckWarnDetailBo queryCheckWarnDetail(Long itemTaskId) {
        BrainCheckItemTask checkItemTask = checkItemTaskService.selectById(itemTaskId);
        if (checkItemTask == null) {
            throw new ServiceException("没有查询到对应待处理预警详情信息");
        }
        CheckWarnDetailBo warnDetailBo = BeanMapperUtils.copyProperties(checkItemTask, CheckWarnDetailBo.class);
        warnDetailBo.setIotCheckTime(checkItemTask.getCreateTime());
        //查询类目 生产日期  实例
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(warnDetailBo.getCategoryUniqueCode());
        if (categoryBaseBo != null) {
            warnDetailBo.setCategoryName(categoryBaseBo.getCategoryName());
        }
        SleuthCheckProject checkProject = checkProjectService.selectById(checkItemTask.getProjectId());
        if (checkProject != null) {
            warnDetailBo.setProjectName(checkProject.getProjectName());
        }
        List<BrainProjectProductionBatchRel> batchRels = productionBatchRelService.queryByProjectIdList(Collections.singletonList(checkItemTask.getProjectId()));
        Optional<BrainProjectProductionBatchRel> productionBatchRel = batchRels.stream().filter(x -> checkItemTask.getProductionBatchId().equals(x.getProductionBatchId())).findFirst();
        if (productionBatchRel.isPresent()) {
            warnDetailBo.setProductionDate(productionBatchRel.get().getProductionDate());
            warnDetailBo.setGoodsCode(productionBatchRel.get().getGoodsCode());
            warnDetailBo.setGoodsName(productionBatchRel.get().getGoodsName());
        }
        return warnDetailBo;
    }

}
