package cn.ygyg.quality.sleuth.application.task.service.impl.enncode;

import cn.ygyg.quality.sleuth.application.task.dto.*;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.task.service.impl.AbstractTaskService;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/11 下午9:03
 * @menu
 */
@Service
public class BatchNoTaskService extends AbstractTaskService {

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
    public  ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg) {
        List<String> goodsByBatchNo = super.qualityTraceHandler.getGoodsByBatchNo(iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCheckKeyValue());
        if (CollectionUtils.isEmpty(goodsByBatchNo)) {
            logger.warn("createEvent_批次号查询不到商品batchNo={}", iotCheckDataMsg.getCheckKeyValue());
            throw new EventException(EventException.code_not_setting, "批次号查询不到商品batchNo=" + iotCheckDataMsg.getCheckKeyValue());
        }
        List<GoodsBatch> collect = goodsByBatchNo.stream().map(it -> GoodsBatch.of(iotCheckDataMsg.getCheckKeyValue(), it)).collect(Collectors.toList());
        ConfigInfo config = super.getItemRuleConfig(iotCheckDataMsg, collect, CheckNodeTypeEnum.ENN_CODE.getCode());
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
        task.setEnnCode("");
        task.setBatchNo(config.getIotCheckDataMsg().getCheckKeyValue());
        task.setRawMaterialBatchNo(doRuleContext.getTraceInfo().getRawMaterialBatchNo());
        task.setSnCode(doRuleContext.getTraceInfo().getSnCode());
        task.setRecheckCount(1);
        task.setLatestRecheckFlag(YesOrNo._1.getCode());
        task.setRecheckCode(snowflakeHandler.nextId() + "");
        task.setIotCheckTime(details.stream().map(it -> it.getIotCheckTime()).filter(it -> it != null).max(Date::compareTo).orElse(new Date()));

        buildStatus(details, task);

        buildExtInfo( config,  task);
        taskInfo.setTask(task);
        taskInfo.setTaskDetails(taskDetails);
        return taskInfo;
    }

    /**
     *  每个子类对应的 各个场景环节
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    protected CheckNodeTypeEnum getCheckNodeTypeEnumService() {
        return CheckNodeTypeEnum.ENN_CODE;
    }


}
