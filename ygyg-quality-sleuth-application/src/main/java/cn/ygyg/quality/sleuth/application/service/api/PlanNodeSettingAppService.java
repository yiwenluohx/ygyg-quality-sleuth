package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.bo.PlanItemNodeInfoBo;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingCmd;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import org.apache.commons.lang3.tuple.Pair;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:42
 * @menu
 */
public interface PlanNodeSettingAppService {


    Pair<Long, Integer> addOrUpdate(PlanNodeSettingCmd cmd);


    PlanNodeSettingCmd view(Long settingId, Integer nodeLevel);

    SleuthCheckPlanNodeSetting addItemSetting(Long planNodeSettingId, boolean addVersionFlag, String planNodeSettingName, Integer nodeLevel, Long planId, Long planNodeId);

    Integer delete(Long planNodeSettingId, Integer nodeLevel, Integer globalLock);

    Long tempSettingRedis(SleuthCheckPlanNodeSetting setting);

    PlanItemNodeInfoBo planSecondItemInfo(Long itemNodeSettingId, Long modelNodeSettingId);
}
