package cn.ygyg.quality.sleuth.application.task.service.impl.operate;

import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.task.dto.ConfigInfo;
import cn.ygyg.quality.sleuth.application.task.dto.msg.CheckPointData;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/27 下午3:11
 * @menu
 */
@Service
public class OperateBodyTaskService extends OperateEnnCodeTaskService {

    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;


    @Autowired
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;


    protected ConfigInfo buildCheckValueData(List<ProductionProjectItemRuleBo> checkProjectItemRules, DataMsg iotCheckDataMsg) {
        ConfigInfo configInfo = new ConfigInfo();
        configInfo.setIotCheckDataMsg(iotCheckDataMsg);
        OperateCheckDataMsg operateCheckDataMsg = (OperateCheckDataMsg) iotCheckDataMsg;
        //查询 检测项;
        //反查流程
        List<CheckPointData> checkPointData = operateCheckDataMsg.getCheckPointData();
        Map<String, List<IotCheckResult>> checkCodeValueDic = checkPointData.stream().map(CheckPointData::of).collect(Collectors.toMap(it -> it.getCheckCode(), it -> Lists.newArrayList(it), (o1, o2) -> o2));
        configInfo.setCheckCodeValueDic(checkCodeValueDic);
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = checkProjectItemRules.stream().collect(Collectors.groupingBy(it -> it.getProjectId()));
        configInfo.setIotCheckDataMsg(iotCheckDataMsg);
        configInfo.setProjectGroup(projectGroup);
        this.buildExtInfo(configInfo);
        return configInfo;
    }


    protected void buildExtInfo(ConfigInfo configInfo) {
        OperateCheckDataMsg iotCheckDataMsg = (OperateCheckDataMsg) configInfo.getIotCheckDataMsg();
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = configInfo.getProjectGroup();
        List<Long> projectNodeSettingId = projectGroup.values().stream().flatMap(Collection::stream).map(it -> it.getProjectNodeSettingId()).distinct().collect(Collectors.toList());
        Map<Long, List<ItemExtInfo>> result = projectNodeSettingService.getItemExtInfoBySettingIds(projectNodeSettingId);
        if (result.isEmpty()) {
            logger.warn("createOperateEvent_未查询到附检信息{}", iotCheckDataMsg.getCheckKeyValue());
            return;
        }
        Map<String, String> deviceData = iotCheckDataMsg.getDeviceData();
        configInfo.setExtDic(result);
        if (CollectionUtils.isEmpty(deviceData)) {
            configInfo.setCheckCodeExtValueDic(new HashMap());
        } else {
            Map<String, List<IotCheckResult>> checkCodeValueDic = Maps.newHashMap();
            deviceData.forEach((k, v) -> {
                IotCheckResult iotCheckResult = new IotCheckResult();
                iotCheckResult.setCheckCode(k);
                iotCheckResult.setCheckResultValue(v);
                checkCodeValueDic.put(k, Lists.newArrayList(iotCheckResult));

            });
            configInfo.setCheckCodeExtValueDic(checkCodeValueDic);
        }
    }



}
