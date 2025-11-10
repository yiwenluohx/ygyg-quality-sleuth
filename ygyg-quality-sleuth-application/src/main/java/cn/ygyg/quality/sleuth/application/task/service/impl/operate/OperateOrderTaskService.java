package cn.ygyg.quality.sleuth.application.task.service.impl.operate;

import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.task.dto.ConfigInfo;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/4/10 下午6:09
 * @menu
 */
@Service
public class OperateOrderTaskService extends OperateEnnCodeTaskService {


    @Autowired
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;


    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;




    protected void buildExtInfo(ConfigInfo configInfo) {
        OperateCheckDataMsg iotCheckDataMsg = (OperateCheckDataMsg) configInfo.getIotCheckDataMsg();
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = configInfo.getProjectGroup();
        List<Long> projectNodeSettingId = projectGroup.values().stream().flatMap(Collection::stream).map(it -> it.getProjectNodeSettingId()).distinct().collect(Collectors.toList());
        Map<Long, List<ItemExtInfo>> result = projectNodeSettingService.getItemExtInfoBySettingIds(projectNodeSettingId);
        if (result.isEmpty()) {
            logger.warn("createOperateEvent_未查询到附检信息{}", iotCheckDataMsg.getCheckKeyValue());
            return;
        }
        configInfo.setExtDic(result);
        List<String> extQCode = result.values().stream().flatMap(Collection::stream).map(it -> it.getItemInfos()).flatMap(Collection::stream).map(it -> it.getqCode()).distinct().collect(Collectors.toList());


        List<IotCheckResult> iotCheckResults = bigDataSleuthHandler.queryCheckResult(iotCheckDataMsg.getCategoryCode(), extQCode, iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCheckKeyType(), iotCheckDataMsg.getCheckKeyValue(), iotCheckDataMsg.getUuid());
        if (CollectionUtils.isEmpty(iotCheckResults)) {
            configInfo.setCheckCodeExtValueDic(new HashMap());
        } else {
            Map<String, List<IotCheckResult>> checkCodeValueDic = iotCheckResults.stream().collect(Collectors.groupingBy(it -> it.getCheckCode()));
            configInfo.setCheckCodeExtValueDic(checkCodeValueDic);
        }

    }



}
