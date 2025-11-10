package cn.ygyg.quality.sleuth.application.task.service.impl.half;

import cn.ygyg.quality.sleuth.application.task.dto.ConfigInfo;
import cn.ygyg.quality.sleuth.application.task.dto.ItemExecuteRuleDetail;
import cn.ygyg.quality.sleuth.application.task.dto.ItemTaskInfo;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ValueTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainHalfCheckItemTaskService;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/14 下午3:36
 * @menu
 */
@Service
public class SnTaskService extends AbstractHalfTaskService {


    @Autowired
    private SnowflakeHandler snowflakeHandler;
    @Autowired
    private BrainHalfCheckItemTaskService halfCheckItemTaskService;

    @Override
    protected ItemTaskInfo build(ConfigInfo config, DoRuleContext doRuleContext, BrainCheckItemTask task, List<ItemExecuteRuleDetail> details) {
        ItemTaskInfo taskInfo = new ItemTaskInfo();
        List<BrainCheckItemTaskDetail> taskDetails = Lists.newArrayList();
        for (ItemExecuteRuleDetail detail : details) {
            taskDetails.add(createTaskDetailBaseInfo(task, detail));
        }
        task.setEnnCode("");
        task.setRawMaterialBatchNo(doRuleContext.getTraceInfo().getRawMaterialBatchNo());
        task.setSnCode(config.getIotCheckDataMsg().getCheckKeyValue());

        BrainHalfCheckItemTask recheck = getRecheck(config.getIotCheckDataMsg().getCheckKeyValue(), task.getItemName(), task.getEnterpriseId(), task.getCategoryUniqueCode());
        if (recheck == null) {
            task.setRecheckCount(1);
            task.setLatestRecheckFlag(YesOrNo._1.getCode());
            task.setRecheckCode(snowflakeHandler.nextId() + "");
        } else {
            task.setRecheckCount(recheck.getRecheckCount() + 1);
            task.setLatestRecheckFlag(YesOrNo._1.getCode());
            task.setRecheckCode(recheck.getRecheckCode());
            taskInfo.getRecheckCodeUpdateLatest().add(recheck.getRecheckCode());
        }

        task.setIotCheckTime(details.stream().map(it -> it.getIotCheckTime()).filter(it -> it != null).max(Date::compareTo).orElse(new Date()));
        buildStatus(details, task);
        buildExtInfo(config, task);
        taskInfo.setTask(task);
        taskInfo.setTaskDetails(taskDetails);
        return taskInfo;
    }

    @Override
    protected CheckNodeTypeEnum getCheckNodeTypeEnumService() {
        return CheckNodeTypeEnum.HALF;
    }


    //查询 这个项 这个实例 样品 有没有检测过
    private BrainHalfCheckItemTask getRecheck(String sn, String itemName, Long eid, String categoryCode) {
        BrainHalfCheckItemTask param = new BrainHalfCheckItemTask();
        param.setSnCode(sn);
        param.setItemName(itemName);
        param.setEnterpriseId(eid);
        param.setCategoryUniqueCode(categoryCode);
        List<BrainHalfCheckItemTask> brainHalfCheckItemTasks = halfCheckItemTaskService.selectList(param);
        return brainHalfCheckItemTasks.stream().max((o1, o2) -> o1.getRecheckCount() - o2.getRecheckCount()).orElse(null);
    }

    @Override
    protected ValueTypeEnum getHalfValueType() {
        return ValueTypeEnum.SN;
    }
}
