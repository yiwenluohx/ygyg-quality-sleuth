package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanNodeItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.QuoteStandardItem;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * sleuth_check_plan_node_setting
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
public interface SleuthCheckPlanNodeSettingService extends IBaseService<SleuthCheckPlanNodeSetting> {

    SleuthCheckPlanNodeSetting oneBySettingId(Long planNodeSettingId);

    SleuthCheckPlanNodeSetting oneByPlanNodeId(Long planNodeId);

    List<SleuthCheckPlanNodeSetting> settingListByPlanId(Long planId);

    void delete(Long planNodeSettingId, Long planNodeId);

    /**
     * 通过方案ID，删除所有配置
     *
     * @param planId    计划id
     * @param nodeLevel 方案节点等级
     * @param userId    用户id
     * @param eid       开斋节
     */
    void deleteByPlanId(Long planId, PlanNodeLevelEnum nodeLevel, Long userId, Long eid);

    void updateLevel3nodeScope(List<Long> planNodeSettingIds, Integer nodeScope);

    void updateLevel3nodeType(List<Long> planNodeSettingIds, Integer checkNodeType);

    void updateLevel3AchieveParty(List<Long> planNodeSettingIds, Integer achieveParty);

    /**
     * 根据方案id 等级查
     *
     * @param planId
     * @param planNodeLevelEnum
     * @return
     */
    List<SleuthCheckPlanNodeSetting> queryPlanNodeByLevel(Long planId, PlanNodeLevelEnum planNodeLevelEnum);

    /**
     * 根据方案id、场景查询实测类型数据项
     *
     * @param planId
     * @return
     */
    List<PlanNodeItemBo> queryPlanNodeItems(Long planId);

    List<Map<String, String>> queryErrorInfoLM(Long nodeSettingId, Date time, int limit);

    List<SleuthCheckPlanNodeSetting> queryErrorInfoLN();

    void updateTime(Long planNodeSettingId);

    /**
     * 获取方案引用标准项的唯一编码集合
     *
     * @param standardCode 标注唯一编码
     * @return
     */
    List<QuoteStandardItem> getStandardItemUniqueCodeList(String standardCode);

    /**
     * 移除草稿相关的配置规则
     * @param planId
     */
    void removeByPlanId(Long planId);

    void updateConfig(SleuthCheckPlanNodeSetting newSetting);
}

