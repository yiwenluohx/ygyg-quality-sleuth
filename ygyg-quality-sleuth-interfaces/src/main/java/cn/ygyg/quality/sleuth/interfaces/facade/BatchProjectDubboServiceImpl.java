package cn.ygyg.quality.sleuth.interfaces.facade;

import cn.quality.framework.core.utils.Resp;
import cn.ygyg.quality.sleuth.application.eventlocal.event.PlanItemCheckEvent;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.service.api.ScheduleAppService;
import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import cn.ygyg.quality.sleuth.client.dto.ProductionBatchRelDto;
import cn.ygyg.quality.sleuth.client.param.ProjectProductionParam;
import cn.ygyg.quality.sleuth.client.service.BatchProjectDubboService;
import cn.ygyg.quality.sleuth.common.ApplicationContext;
import cn.ygyg.quality.sleuth.common.enums.CheckKeyTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ProjectAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.ProjectStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainProjectProductionBatchRel;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.BatchRelProject;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainProjectProductionBatchRelService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.apache.dubbo.config.annotation.DubboService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/26 14:46
 * @menu 生产批次绑定实例dubbo实现类
 */
@DubboService
public class BatchProjectDubboServiceImpl implements BatchProjectDubboService {

    /**
     * 日志
     */
    private final static Logger log = LoggerFactory.getLogger(BatchProjectDubboServiceImpl.class);

    @Resource
    private SleuthCheckProjectService checkProjectService;

    @Resource
    private ScheduleAppService scheduleAppService;
    @Resource
    private BrainCheckItemTaskService brainCheckItemTaskService;

    @Resource
    private BrainProjectProductionBatchRelService batchRelService;

    @Autowired
    private EnterpriseHandler enterpriseHandler;


    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public RdfaResult<Integer> addProjectProductionBatch(ProjectProductionParam param) {
        log.info("一码追溯批次创建，自动关联实例Dubbo接口，入参：{}", JsonUtil.toJson(param));
        if (param == null || StringUtils.isBlank(param.getCategoryUniqueCode()) || param.getProductionDate() == null) {
            return Resp.error("入参为空");
        }

        // 获取类目最新的实例
        SleuthCheckProject queryProject = new SleuthCheckProject();
        queryProject.setCategoryUniqueCode(param.getCategoryUniqueCode());
        queryProject.setEnterpriseId(param.getEnterpriseId());
        queryProject.setDeleteFlag(YesOrNo._0.getCode());
        queryProject.setState(ProjectStateEnum.VALID.getCode());
        List<SleuthCheckProject> projects = this.checkProjectService.selectList(queryProject);
        // 如果实例为空则，返回成功
        if (CollectionUtils.isEmpty(projects)) {
            log.info("一码追溯批次创建，自动关联实例，对应企业和类目为未创建实例，企业：{}，类目：{}", param.getEnterpriseId(), param.getCategoryUniqueCode());
            return Resp.ok(0);
        }
        // 获取有效的最新的实例
        Optional<SleuthCheckProject> optProject = projects.stream().filter(f -> f.getAchieveParty() == ProjectAchievePartyEnum.YGS.getCode()).max(Comparator.comparing(x -> x.getPublishTime()));
        if (!optProject.isPresent()) {
            log.info("一码追溯批次创建，自动关联实例，对应企业和类目为未创建实例，企业：{}，类目：{}", param.getEnterpriseId(), param.getCategoryUniqueCode());
            return Resp.ok(0);
        }
        SleuthCheckProject project = optProject.get();
        // 创建入参
        BatchRelProject batchRel = new BatchRelProject(param.getGoodsCode(), param.getProductionBatchId(), param.getBatchNo(), param.getProductionDate());
        // 进行关联
        this.scheduleAppService.createBatchRelProjectOfAutomatic(project.getProjectId(), param.getCategoryUniqueCode(), param.getEnterpriseId(), Lists.newArrayList(batchRel), false, param.getRawMaterialRel());
        log.info("一码追溯批次创建，自动关联实例，关联成功");

        return Resp.ok(1);
    }

    @Override
    public RdfaResult<ArrayList<ProductionBatchRelDto>> selectProductionBatchRel(List<Long> productionBatchIds) {
        log.info("一码追溯排产计划主键查询是否关联接口，入参：{}", JsonUtil.toJson(productionBatchIds));
        if (CollectionUtils.isEmpty(productionBatchIds)) {
            return Resp.error("入参为空");
        }
        List<ProductionBatchRelDto> productionBatchRelDtos = new ArrayList<>();

        //通过排产计划主键查询是否创建任务
        List<BrainCheckItemTask> brainCheckItemTasks = brainCheckItemTaskService.selectTasksByBatchIds(productionBatchIds);

        if (CollectionUtils.isEmpty(brainCheckItemTasks)) {
            //没有查到数据全都返回未关联
            productionBatchIds.stream().forEach(x -> {
                ProductionBatchRelDto productionBatchRelDto = new ProductionBatchRelDto();
                productionBatchRelDto.setProductionBatchId(x);
                productionBatchRelDto.setStatus(YesOrNo._0.getCode());
                productionBatchRelDtos.add(productionBatchRelDto);
            });
            log.info("一码追溯排产计划主键查询是否关联接口，出参：{}", JsonUtil.toJson(productionBatchRelDtos));
            return Resp.ok(productionBatchRelDtos);
        }
        List<Long> taskBatchIds = brainCheckItemTasks.stream().map(BrainCheckItemTask::getProductionBatchId).collect(Collectors.toList());

        productionBatchIds.stream().forEach(x -> {
            ProductionBatchRelDto productionBatchRelDto = new ProductionBatchRelDto();
            productionBatchRelDto.setProductionBatchId(x);

            if (taskBatchIds.contains(x)) {
                productionBatchRelDto.setStatus(YesOrNo._1.getCode());
            } else {
                productionBatchRelDto.setStatus(YesOrNo._0.getCode());
            }
            productionBatchRelDtos.add(productionBatchRelDto);
        });
        log.info("一码追溯排产计划主键查询是否关联接口，出参：{}", JsonUtil.toJson(productionBatchRelDtos));
        return Resp.ok(productionBatchRelDtos);
    }

    @Override
    public RdfaResult<Integer> delProjectBatchRel(Long productionBatchId, Long eid) {
        //判断是否已经关联实例
        BrainProjectProductionBatchRel batchRel = batchRelService.queryProjectBatchRel(productionBatchId, eid);
        if (batchRel == null) return Resp.ok(-1);
        BrainProjectProductionBatchRel delBatchRel = new BrainProjectProductionBatchRel();
        delBatchRel.setProjectBatchPlanRelId(batchRel.getProjectBatchPlanRelId());
        delBatchRel.setUpdateTime(new Date());
        delBatchRel.setDeleteFlag(YesOrNo._1.getCode());
        return Resp.ok(batchRelService.update(delBatchRel));
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public RdfaResult<Integer> addOrUpdateProjectBatchRel(ProjectProductionParam param) {
        log.info("一码追溯批次更新，同步关联实例Dubbo接口，入参：{}", JsonUtil.toJson(param));
        if (param == null || StringUtils.isBlank(param.getBatchNo()) || param.getProductionBatchId() == null || param.getEnterpriseId() == null || param.getProductionDate() == null)
            return Resp.error("入参为空");
        //判断是否已经绑定实例
        BrainProjectProductionBatchRel batchRel = batchRelService.queryProjectBatchRel(param.getProductionBatchId(), param.getEnterpriseId());
        if (batchRel == null) {
            //调用添加进行关联
            return this.addProjectProductionBatch(param);
        }
        //已绑定只更新处理
        BrainProjectProductionBatchRel updateBatchRel = new BrainProjectProductionBatchRel();
        updateBatchRel.setProjectBatchPlanRelId(batchRel.getProjectBatchPlanRelId());
        updateBatchRel.setBatchNo(param.getBatchNo());
        updateBatchRel.setProductionDate(param.getProductionDate());
        updateBatchRel.setUpdateTime(new Date());
        return Resp.ok(batchRelService.update(updateBatchRel) > 0 ? 1 : 0);
    }

    @Override
    public RdfaResult<Integer> rawMaterialRelCheckItem(ProjectProductionParam param) {
        log.info("一码追溯更新关联关系,入参：{}", JsonUtil.toJson(param));
        String entName = enterpriseHandler.getEntName(param.getEnterpriseId());
        ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();
        ProductionBatchDataMsg msg = new ProductionBatchDataMsg();
        msg.setCategoryCode(param.getCategoryUniqueCode());
        msg.setCheckKeyType(CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER.getCode());
        msg.setCheckKeyValue(param.getBatchNo());
        msg.setEnterpriseId(param.getEnterpriseId());
        msg.setCompanyName(entName);
        msg.setGoodsCodes(Lists.newArrayList(param.getGoodsCode()));
        msg.setUuid("");
        msg.setProductionBatchId(param.getProductionBatchId());
        scheduledExecutorService.schedule(() -> ApplicationContext.getApplicationContext().publishEvent(new PlanItemCheckEvent(this, msg)), 1, TimeUnit.MINUTES);
        scheduledExecutorService.shutdown();
        return Resp.ok(1);
    }
}