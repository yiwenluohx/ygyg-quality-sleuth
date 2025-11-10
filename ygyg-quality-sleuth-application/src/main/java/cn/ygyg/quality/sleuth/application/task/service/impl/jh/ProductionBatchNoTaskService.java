package cn.ygyg.quality.sleuth.application.task.service.impl.jh;

import cn.ygyg.quality.sleuth.application.task.dto.*;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import cn.ygyg.quality.sleuth.application.task.service.impl.enncode.BatchNoTaskService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/2/8 上午10:22
 * @menu
 */
@Service
public class ProductionBatchNoTaskService extends BatchNoTaskService {

    @Autowired
    private BrainCheckItemTaskService itemTaskService;

    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;

    @Override
    public ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg) {
        ProductionBatchDataMsg msg = (ProductionBatchDataMsg) iotCheckDataMsg;
        List<String> goodsByBatchNo = msg.getGoodsCodes();
        List<GoodsBatch> collect = goodsByBatchNo.stream().map(it -> GoodsBatch.of(iotCheckDataMsg.getCheckKeyValue(), it)).collect(Collectors.toList());
        ConfigInfo config = this.getItemRuleConfig(msg, collect,CheckNodeTypeEnum.ENN_CODE.getCode());
        return config;
    }


    protected ConfigInfo getItemRuleConfig(ProductionBatchDataMsg dataMsg, List<GoodsBatch> goodsBatches, Integer checkNodeType) {
        ConfigInfo configInfo = new ConfigInfo();
        //通过实例 企业 类目 过滤出 执行项 规则
        logger.info("计划与标准规则goodsBatches={}", JsonUtil.toJson(goodsBatches));
        List<ProductionProjectItemRuleBo> checkProjectItemRules = projectItemRuleService.findExecuteRule(dataMsg.getEnterpriseId(),
                goodsBatches, dataMsg.getCategoryCode(),
                CheckKeyTypeEnum.ofNodeSettingScopes(dataMsg.getCheckKeyType()), PlanNodeItemRuleConditionEnum.notScCondition, dataMsg.getProductionBatchId(), checkNodeType);
        if (CollectionUtils.isEmpty(checkProjectItemRules)) {
            logger.warn("未找到计划与标准规则配置信息,dataMsg={}", JsonUtil.toJson(dataMsg));
            throw new EventException(EventException.code_not_setting, String.format("未找到计划与标准规则配置信息,dataMsg=%s", JsonUtil.toJson(dataMsg)));
        }
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = checkProjectItemRules.stream().collect(Collectors.groupingBy(it -> it.getProjectId()));
        configInfo.setCheckCodeValueDic(new HashMap());
        configInfo.setProjectGroup(projectGroup);
        buildExtInfo(configInfo);
        return configInfo;
    }

    @Override
    protected void processTaskInfos(List<ItemTaskInfo> itemTaskInfos) {

        for (ItemTaskInfo itemTaskInfo : itemTaskInfos) {
            if (itemTaskInfo.getThrowable() != null) {
                continue;
            }
            BrainCheckItemTask insetTask = itemTaskInfo.getTask();
            BrainCheckItemTask param = new BrainCheckItemTask();
            param.setProductionBatchId(insetTask.getProductionBatchId());
            param.setProjectId(insetTask.getProjectId());
            param.setProjectNodeSettingId(insetTask.getProjectNodeSettingId());
            param.setCategoryUniqueCode(insetTask.getCategoryUniqueCode());
            param.setDeleteFlag(YesOrNo._0.getCode());
            List<BrainCheckItemTask> tasks = itemTaskService.selectList(param);
            if (!CollectionUtils.isEmpty(tasks)) {
                itemTaskInfo.setDeleteTaskIds(tasks.stream().map(it -> it.getItemTaskId()).collect(Collectors.toList()));
            }
        }
    }
}
