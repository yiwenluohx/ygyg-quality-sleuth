package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanNodeItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.QuoteStandardItem;
import org.apache.ibatis.annotations.Param;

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
public interface SleuthCheckPlanNodeSettingMapper extends Mapper<SleuthCheckPlanNodeSetting> {


    void updateLevel3nodeScope(@Param("planNodeSettingIds") List<Long> planNodeSettingIds, @Param("nodeScope") Integer nodeScope);


    void updateLevel3nodeType(@Param("planNodeSettingIds")List<Long> planNodeSettingIds,  @Param("checkNodeType") Integer checkNodeType);


    void updateLevel3AchieveParty(@Param("planNodeSettingIds")List<Long> planNodeSettingIds,  @Param("achieveParty") Integer achieveParty);

    /**
     * 根据方案id、场景查询实测类型数据项
     *
     * @param planId
     * @return
     */
    List<PlanNodeItemBo> queryPlanNodeItems(@Param("planId") Long planId);

    /**
     * 通过planId 删除配置
     *
     * @param planId    方案ID
     * @param nodeLevel 等级
     * @param userId    用户id
     * @param eid       企业ID
     * @return long
     */
    long delByPlanId(@Param("planId") Long planId, @Param("nodeLevel") Integer nodeLevel, @Param("userId") Long userId, @Param("eid") Long eid);

    List<Map<String,String>> queryErrorInfoLM(@Param("nodeSettingId") Long nodeSettingId,@Param("time") Date time,@Param("limit") int limit);

    List<SleuthCheckPlanNodeSetting> queryErrorInfoLN();

    void updateTime(@Param("planNodeSettingId") Long planNodeSettingId);


    /**
     * 获取方案引用标准项的唯一编码集合
     *
     * @param standardCode 标准唯一编码
     * @return {@link List}<{@link List}<{@link String}>>
     */
    List<QuoteStandardItem> getStandardItemUniqueCodeList(@Param("standardCode") String standardCode);

    void removeByPlanId(@Param("planId")Long planId);

    void updateConfig(SleuthCheckPlanNodeSetting newSetting);

}
