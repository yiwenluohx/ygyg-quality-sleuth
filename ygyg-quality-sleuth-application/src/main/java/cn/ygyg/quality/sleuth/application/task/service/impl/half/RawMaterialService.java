package cn.ygyg.quality.sleuth.application.task.service.impl.half;

import cn.ygyg.quality.sleuth.application.task.dto.*;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ValueTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import com.google.common.collect.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/11 下午9:08
 * @menu
 */
@Service
public class RawMaterialService extends AbstractHalfTaskService {

    private final static Logger logger = LoggerFactory.getLogger(RawMaterialService.class);

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    @Override
    protected ItemTaskInfo build(ConfigInfo config, DoRuleContext doRuleContext, BrainCheckItemTask task, List<ItemExecuteRuleDetail> details) {
        ItemTaskInfo taskInfo = new ItemTaskInfo();
        List<BrainCheckItemTaskDetail> taskDetails = Lists.newArrayList();
        for (ItemExecuteRuleDetail detail : details) {
            taskDetails.add(createTaskDetailBaseInfo(task, detail));
        }
        task.setEnnCode("");
        task.setRawMaterialBatchNo(config.getIotCheckDataMsg().getCheckKeyValue());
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

    @Override
    protected CheckNodeTypeEnum getCheckNodeTypeEnumService() {
        return CheckNodeTypeEnum.HALF;
    }


    @Override
    protected ValueTypeEnum getHalfValueType() {
        return ValueTypeEnum.RAW;
    }
}
