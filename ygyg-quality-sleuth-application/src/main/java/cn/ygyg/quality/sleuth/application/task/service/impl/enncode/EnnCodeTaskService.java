package cn.ygyg.quality.sleuth.application.task.service.impl.enncode;

import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.bo.TraceCodeInfoBo;
import cn.ygyg.quality.sleuth.application.task.dto.ConfigInfo;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.ItemExecuteRuleDetail;
import cn.ygyg.quality.sleuth.application.task.dto.ItemTaskInfo;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.task.service.impl.AbstractTaskService;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/11 下午6:41
 * @menu
 */
@Service
public class EnnCodeTaskService extends AbstractTaskService {

    private final static Logger logger = LoggerFactory.getLogger(EnnCodeTaskService.class);

    @Autowired
    private QualityTraceHandler qualityTraceHandler;

    @Autowired
    private BrainCheckItemTaskService itemTaskService;

    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;
    @Autowired
    private SnowflakeHandler snowflakeHandler;


    /**
     * 查询配置信息
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    public ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg) {
        TraceCodeInfoBo traceCodeInfo = findTraceCodeInfo(iotCheckDataMsg);
        ConfigInfo config = super.getItemRuleConfig(iotCheckDataMsg, Lists.newArrayList(GoodsBatch.of(traceCodeInfo.getBatchNo(), traceCodeInfo.getGoodsCode())), CheckNodeTypeEnum.ENN_CODE.getCode());
        config.setTraceCodeInfo(traceCodeInfo);
        return config;
    }

    /**
     * 通过过程数据 构建出任务数据
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    public ItemTaskInfo build(ConfigInfo config, DoRuleContext doRuleContext, BrainCheckItemTask task, List<ItemExecuteRuleDetail> details) {
        ItemTaskInfo taskInfo = new ItemTaskInfo();
        List<BrainCheckItemTaskDetail> taskDetails = Lists.newArrayList();
        for (ItemExecuteRuleDetail detail : details) {
            taskDetails.add(createTaskDetailBaseInfo(task, detail));
        }
        TraceCodeInfoBo traceCodeInfo = config.getTraceCodeInfo();
        task.setEnnCode(traceCodeInfo.getTraceCode());
        task.setBatchNo(traceCodeInfo.getBatchNo());
        task.setRawMaterialBatchNo(doRuleContext.getTraceInfo().getRawMaterialBatchNo());
        task.setSnCode(details.stream().map(it -> it.getSnCode()).filter(it -> StringUtils.isNotBlank(it)).findFirst().orElse(""));
        BrainCheckItemTask recheckCount = getRecheck(doRuleContext.getItemRule().getProductionBatchId() ,task.getProjectId(), task.getEnnCode(), task.getProjectNodeSettingId());
        task.setLatestRecheckFlag(YesOrNo._1.getCode());
        if (recheckCount != null) {
            task.setRecheckCount(recheckCount.getRecheckCount() + 1);
            task.setRecheckCode(recheckCount.getRecheckCode());
            taskInfo.getRecheckCodeUpdateLatest().add(recheckCount.getRecheckCode());
        } else {
            task.setRecheckCount(1);
            task.setRecheckCode(snowflakeHandler.nextId() + "");
        }
        task.setIotCheckTime(details.stream().map(it -> it.getIotCheckTime()).filter(it -> it != null).max(Date::compareTo).orElse(new Date()));
        buildStatus(details, task);
        buildExtInfo( config,  task);
        taskInfo.setTask(task);
        taskInfo.setTaskDetails(taskDetails);

        return taskInfo;
    }

    /**
     * 执行类型
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    protected CheckNodeTypeEnum getCheckNodeTypeEnumService() {
        return CheckNodeTypeEnum.ENN_CODE;
    }


    /**
     * 通过enncode查询追溯信息
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    private TraceCodeInfoBo findTraceCodeInfo(DataMsg iotCheckDataMsg) {
        String batchNo = bigDataSleuthHandler.queryScheduleBatch(iotCheckDataMsg.getCategoryCode(), iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCheckKeyValue());
        if (StringUtils.isNotEmpty(batchNo)) {
            TraceCodeInfoBo traceCodeInfoBo = new TraceCodeInfoBo();
            traceCodeInfoBo.setBatchNo(batchNo);
            traceCodeInfoBo.setCategoryUniqueCode(iotCheckDataMsg.getCategoryCode());
            traceCodeInfoBo.setEnterpriseId(iotCheckDataMsg.getEnterpriseId());
            traceCodeInfoBo.setTraceCode(iotCheckDataMsg.getCheckKeyValue());
            return traceCodeInfoBo;
        }

        TraceCodeInfoBo traceCodeInfo = qualityTraceHandler.getTraceCodeInfo(iotCheckDataMsg.getCheckKeyValue());
        if (traceCodeInfo == null || traceCodeInfo.getTraceCode() == null) {
            logger.warn("createEvent_查询不到商品ennCode={}", iotCheckDataMsg.getCheckKeyValue());
            throw new EventException(EventException.not_enn_code, "查询不到追溯码ennCode=" + iotCheckDataMsg.getCheckKeyValue());
        }
        return traceCodeInfo;
    }


    /**
     * 查询 这个项 这个实例 样品 有没有检测过
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    private BrainCheckItemTask getRecheck(Long productionBatchId,Long projectId, String ennCode, Long projectNodeSettingId) {
        BrainCheckItemTask itemTask = new BrainCheckItemTask();
        itemTask.setProjectId(projectId);
        itemTask.setEnnCode(ennCode);
        itemTask.setProductionBatchId(productionBatchId);
        itemTask.setProjectNodeSettingId(projectNodeSettingId);
        itemTask.setDeleteFlag(YesOrNo._0.getCode());
        List<BrainCheckItemTask> brainCheckItemTasks = itemTaskService.selectList(itemTask,1,1,"recheck_count desc");
        return brainCheckItemTasks.stream().max((o1, o2) -> o1.getRecheckCount() - o2.getRecheckCount()).orElse(null);
    }


}
