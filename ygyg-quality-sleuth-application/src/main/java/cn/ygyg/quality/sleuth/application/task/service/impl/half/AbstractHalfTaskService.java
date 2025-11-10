package cn.ygyg.quality.sleuth.application.task.service.impl.half;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.task.dto.*;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.service.impl.AbstractTaskService;
import cn.ygyg.quality.sleuth.common.enums.ProjectAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.CheckKeyTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ValueTypeEnum;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainHalfCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainHalfCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @author S·D 半成品
 * @version 1.0.0
 * @date: 2023/3/14 下午3:37
 * @menu
 */
public abstract class AbstractHalfTaskService extends AbstractTaskService {


    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;
    @Autowired
    private BrainHalfCheckItemTaskDetailService halfCheckItemTaskDetailService;
    @Autowired
    private BrainHalfCheckItemTaskService halfCheckItemTaskService;

    protected abstract ValueTypeEnum getHalfValueType();


    @Override
    protected  ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg) {
        //查询最新实例
        List<SleuthCheckProjectItemRule> executeHalfRule = projectItemRuleService.findExecuteRuleByCategoryCode(iotCheckDataMsg.getCategoryCode(),  ProjectAchievePartyEnum.YGS.getCode(),iotCheckDataMsg.getEnterpriseId(), CheckNodeTypeEnum.HALF);
        if (CollectionUtils.isEmpty(executeHalfRule)) {
            logger.warn("未找到半成品配置信息,dataMsg={}", JsonUtil.toJson(iotCheckDataMsg));
            throw new EventException(EventException.code_not_setting, String.format("未找到半成品配置信息,dataMsg=%s", JsonUtil.toJson(iotCheckDataMsg)));
        }
        List<ProductionProjectItemRuleBo> ruleBos = executeHalfRule.stream().map(it -> {
            ProductionProjectItemRuleBo ruleBo = BeanMapperUtils.copyProperties(it, ProductionProjectItemRuleBo.class);
            ruleBo.setProductionBatchId(-1L);
            ruleBo.setGoodsCode("");
            ruleBo.setGoodsName("");
            ruleBo.setBatchNo("");
            return ruleBo;
        }).collect(Collectors.toList());
        return buildCheckValueData(ruleBos, iotCheckDataMsg);
    }

    protected List<String> findUseUUId(List<IotCheckResult> iotCheckResults) {
        //查询已经使用过的数据
        List<BrainHalfCheckItemTaskDetail> taskDetails = halfCheckItemTaskDetailService.listByDataUUIds(iotCheckResults.stream().map(it -> it.getId()).distinct().collect(Collectors.toList()));
        List<String> useUUId = taskDetails.stream().map(it -> it.getDataUuid()).collect(Collectors.toList());
        return useUUId;
    }


    @Transactional
    public void intoDb(List<ItemTaskInfo> taskInfos, IntoDbDto intoDbDto, CheckKeyTypeEnum checkKeyTypeEnum) {

        Set<String> recheckCodeUpdateLatest = intoDbDto.getRecheckCodeUpdateLatest();

        if (recheckCodeUpdateLatest.size() > 0) {
            halfCheckItemTaskService.updateRecheckCodeUpdateLatest(recheckCodeUpdateLatest);
        }

        List<BrainCheckItemTask> intoTask = intoDbDto.getIntoTask();
        List<BrainCheckItemTaskDetail> intoTaskDetail = intoDbDto.getIntoTaskDetail();

        if (intoTask.size() != 0) {
            logger.warn("creat_task_info={}", JsonUtil.toJson(intoTask));
            logger.warn("creat_task_detail_info={}", JsonUtil.toJson(intoTaskDetail));
            logger.warn("delete_info={}", JsonUtil.toJson(intoTaskDetail));
            List<BrainHalfCheckItemTask> brainHalfCheckItemTasks = Lists.newArrayList();
            for (BrainCheckItemTask task : intoTask) {
                BrainHalfCheckItemTask brainHalfCheckItemTask = BeanMapperUtils.copyProperties(task, BrainHalfCheckItemTask.class);
                brainHalfCheckItemTask.setHalfItemTaskId(task.getItemTaskId());
                brainHalfCheckItemTask.setValueType(getHalfValueType().getCode());
                brainHalfCheckItemTasks.add(brainHalfCheckItemTask);
            }
            halfCheckItemTaskService.insertList(brainHalfCheckItemTasks);

            List<BrainHalfCheckItemTaskDetail> brainHalfCheckItemTaskDetails = Lists.newArrayList();
            for (BrainCheckItemTaskDetail taskDetail : intoTaskDetail) {
                BrainHalfCheckItemTaskDetail halfCheckItemTaskDetail = BeanMapperUtils.copyProperties(taskDetail, BrainHalfCheckItemTaskDetail.class);
                halfCheckItemTaskDetail.setHalfItemTaskId(taskDetail.getItemTaskId());
                halfCheckItemTaskDetail.setHalfItemTaskDetailId(taskDetail.getItemTaskDetailId());
                brainHalfCheckItemTaskDetails.add(halfCheckItemTaskDetail);
            }
            halfCheckItemTaskDetailService.insertList(brainHalfCheckItemTaskDetails);
        }
        List<Long> deleteTask = intoDbDto.getDeleteTask();
        if (deleteTask.size() > 0) {
            halfCheckItemTaskService.deleteLogicBatchTask(deleteTask);
            halfCheckItemTaskDetailService.deleteLogicBatchTask(deleteTask);
        }

    }

}
