package cn.ygyg.quality.sleuth.application.eventlocal.listener;

import cn.ygyg.quality.sleuth.application.eventlocal.event.WarnConfigChangeEvent;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckWarningConfig;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckWarningConfigService;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.event.SmartApplicationListener;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class WarnConfigChangeListener implements SmartApplicationListener {

    private static final Logger log = LoggerFactory.getLogger(WarnConfigChangeListener.class);

    @Autowired
    SleuthCheckPlanNodeSettingService checkPlanNodeSettingService;

    @Autowired
    SleuthCheckWarningConfigService checkWarningConfigService;

    @Override
    public boolean supportsEventType(Class<? extends ApplicationEvent> aClass) {
        return aClass == WarnConfigChangeEvent.class;
    }

    @Override
    public void onApplicationEvent(ApplicationEvent applicationEvent) {
        log.info("接收到方案变动,更新告警配置,参数为：{}", JsonUtil.toJson(applicationEvent));
        if (applicationEvent instanceof WarnConfigChangeEvent) {
            WarnConfigChangeEvent warnConfigChangeEvent = (WarnConfigChangeEvent) applicationEvent;
            //查询当前方案质控项
            List<SleuthCheckPlanNodeSetting> planNodeSettings = checkPlanNodeSettingService.queryPlanNodeByLevel(warnConfigChangeEvent.getPlanId(), PlanNodeLevelEnum.LEVEL_2);
            List<String> itemNameList = planNodeSettings.stream().map(x -> x.getPlanNodeName()).collect(Collectors.toList());
            //再查询警告规则中的质控项
            List<SleuthCheckWarningConfig> warningConfigList = checkWarningConfigService.queryByPlanUniqueCodeOrId(warnConfigChangeEvent.getPlanUniqueCode(), null);
            //记录需要更新的配置
            List<SleuthCheckWarningConfig> updateList = Lists.newArrayList();
            warningConfigList.forEach(x -> {
                String warningItemNames = x.getWarningItemNames();
                List<String> configItemList = Arrays.asList(warningItemNames.split(","));
                //不在方案中的质控项需要删除
                if (configItemList.stream().filter(z -> !itemNameList.contains(z)).count() > 0) {
                    SleuthCheckWarningConfig warningConfig = new SleuthCheckWarningConfig();
                    warningConfig.setWarningConfigId(x.getWarningConfigId());
                    String newItemNmes = configItemList.stream().filter(s -> itemNameList.contains(s)).collect(Collectors.joining(","));
                    if (StringUtils.isBlank(newItemNmes)) {
                        warningConfig.setDeleteFlag(YesOrNo._1.getCode());
                    } else {
                        warningConfig.setWarningItemNames(newItemNmes);
                    }
                    updateList.add(warningConfig);
                }
            });
            //更新告警配置
            if (CollectionUtils.isNotEmpty(updateList)) {
                Integer count = checkWarningConfigService.updateList(updateList);
                log.info("接收到方案变动,更新告警配置成功:{}条", count);
            } else {
                log.info("接收到方案变动,没有需要更新的告警配置");
            }
        }
    }

}
