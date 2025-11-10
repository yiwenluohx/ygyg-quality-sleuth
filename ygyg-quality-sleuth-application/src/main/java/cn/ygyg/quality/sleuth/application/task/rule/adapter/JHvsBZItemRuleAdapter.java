package cn.ygyg.quality.sleuth.application.task.rule.adapter;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.utils.QlExpressUtil;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.mongo.repository.OperateCheckItemTaskRepository;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskService;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 实测值对应标准值
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午4:46
 * @menu
 */
@Service
public class JHvsBZItemRuleAdapter extends AbstractBZItemRuleAdapter {

    @Autowired
    private BrainCheckItemTaskService itemTaskService;

    @Autowired
    private OperateCheckItemTaskRepository operateCheckItemTaskRepository;

    @Autowired
    private BrainOperateCheckItemTaskService brainOperateCheckItemTaskService;

    public boolean condition(String code) {
        return PlanNodeItemRuleConditionEnum.JHvsBZ.name().equals(code);
    }

    /**
     * 具体执行方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    ItemResultCodeEnum doCheckRule(DoRuleContext doRuleContext) {
        if (doRuleContext.getCheckNodeTypeEnum() != CheckNodeTypeEnum.OPERATE) {
            check(doRuleContext.getTraceInfo().getMessageUuId(),
                    doRuleContext.getIotCheckDataMsg(),
                    doRuleContext.getItemRule().getProjectNodeSettingId(),
                    doRuleContext.getItemRule().getProjectId(),
                    doRuleContext.getItemRule().getProductionBatchId()
            );
        }
        if (doRuleContext.getCheckNodeTypeEnum() == CheckNodeTypeEnum.OPERATE) {
            check(doRuleContext.getTraceInfo().getMessageUuId(), doRuleContext.getIotCheckDataMsg().getCheckKeyValue(), doRuleContext.getItemRule().getProjectNodeSettingId(), doRuleContext.getItemRule().getProjectId());
        }

        Map<String, String> info = Maps.newHashMap();
        String planValues = getPlanValues(doRuleContext);
        info.put(QlExpressConstant.Field.value.param, planValues);
        //ql一定要执行下 设置一些属性进去
        String ql = getQl(doRuleContext);
        if (StringUtils.isEmpty(planValues)) {
            return ItemResultCodeEnum.INVALID;
        }
        return ItemResultCodeEnum.parse(QlExpressUtil.hitBoolean(ql, info, ""));
    }

    //判断此项uuId有没有检测过 检测过不用在检测
    private void check(String messageUUid, DataMsg iotCheckDataMsg, Long projectNodeSettingId, Long projectId, Long productionBatchId) {
        if (StringUtils.isEmpty(messageUUid)) {
            return;
        }
        BrainCheckItemTask param = new BrainCheckItemTask();

        if (CheckKeyTypeEnum.ofCode(iotCheckDataMsg.getCheckKeyType()) == CheckKeyTypeEnum.ENN_CODE) {
            param.setEnnCode(iotCheckDataMsg.getCheckKeyValue());
        } else {
            param.setMessageUuid(messageUUid);
        }
        param.setProjectNodeSettingId(projectNodeSettingId);
        param.setProjectId(projectId);
        param.setProductionBatchId(productionBatchId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        BrainCheckItemTask task = itemTaskService.selectOne(param);
        if (task != null) {
            throw new ServiceException(
                    String.format(
                            "messageUUid=%s,projectNodeSettingId=%s,projectId=%s,productionBatchId=%s,已经检测过",
                            messageUUid, projectNodeSettingId, projectId, productionBatchId));
        }
    }



    private void check(String messageUUid, String ennCode, Long projectNodeSettingId, Long projectId) {
        if (StringUtils.isEmpty(messageUUid)) {
            return;
        }
        BrainOperateCheckItemTask param = new BrainOperateCheckItemTask();
        param.setEnnCode(ennCode);
        param.setMessageUuid(messageUUid);
        param.setProjectNodeSettingId(projectNodeSettingId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectId(projectId);
        BrainOperateCheckItemTask task = brainOperateCheckItemTaskService.selectOne(param);

        if (task != null) {
            throw new ServiceException(
                    String.format(
                            "messageUUid=%s,projectNodeSettingId=%s,projectId=%s,ennCode=%s,已经检测过",
                            messageUUid, projectNodeSettingId, projectId, ennCode));
        }
    }


}
