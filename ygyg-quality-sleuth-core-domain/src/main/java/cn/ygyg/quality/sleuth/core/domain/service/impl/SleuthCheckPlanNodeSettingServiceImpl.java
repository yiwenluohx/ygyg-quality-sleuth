package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.framework.core.jackson.JSON;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNode;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanNodeItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.QuoteStandardItem;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckPlanNodeSettingMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeSettingService;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * sleuth_check_plan_node_setting
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
@Service("sleuthCheckPlanNodeSettingService")
public class SleuthCheckPlanNodeSettingServiceImpl extends BaseService<SleuthCheckPlanNodeSetting, SleuthCheckPlanNodeSettingMapper> implements SleuthCheckPlanNodeSettingService {

    @Autowired
    private SleuthCheckPlanNodeService sleuthCheckPlanNodeService;

    @Override
    public SleuthCheckPlanNodeSetting oneBySettingId(Long planNodeSettingId) {
        SleuthCheckPlanNodeSetting param = new SleuthCheckPlanNodeSetting();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setPlanNodeSettingId(planNodeSettingId);
        return this.getMapper().selectOne(param);
    }

    @Override
    public SleuthCheckPlanNodeSetting oneByPlanNodeId(Long planNodeId) {
        SleuthCheckPlanNodeSetting param = new SleuthCheckPlanNodeSetting();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setPlanNodeId(planNodeId);
        return this.getMapper().selectOne(param);
    }

    @Override
    public List<SleuthCheckPlanNodeSetting> settingListByPlanId(Long planId) {
        SleuthCheckPlanNodeSetting nodeSetting = new SleuthCheckPlanNodeSetting();
        nodeSetting.setPlanId(planId);
        nodeSetting.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(nodeSetting);
    }

    @Override
    @Transactional
    public void delete(Long planNodeSettingId, Long planNodeId) {
        SleuthCheckPlanNodeSetting param = new SleuthCheckPlanNodeSetting();
        param.setDeleteFlag(YesOrNo._1.getCode());
        param.setPlanNodeSettingId(planNodeSettingId);
        this.getMapper().update(param);

        // 判断子节点是否存在，并删除子节点和子节点设置
        SleuthCheckPlanNode childNodeQuery = new SleuthCheckPlanNode();
        childNodeQuery.setParentNodeId(planNodeId);
        childNodeQuery.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckPlanNode> childNodes = this.sleuthCheckPlanNodeService.selectList(childNodeQuery);
        if (!CollectionUtils.isEmpty(childNodes)) {
            List<SleuthCheckPlanNode> delNodes = childNodes.stream().map(node -> {
                SleuthCheckPlanNode update = new SleuthCheckPlanNode();
                update.setPlanNodeId(node.getPlanNodeId());
                update.setDeleteFlag(YesOrNo._1.getCode());
                update.setUpdateByEnterpriseId(LocalContext.getEid());
                update.setUpdateByUserId(LocalContext.getUserId());
                return update;
            }).collect(Collectors.toList());

            this.sleuthCheckPlanNodeService.updateList(delNodes);

        }

        // 删除本节点
        SleuthCheckPlanNode node = new SleuthCheckPlanNode();
        node.setDeleteFlag(YesOrNo._1.getCode());
        node.setPlanNodeId(planNodeId);
        sleuthCheckPlanNodeService.update(node);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public void deleteByPlanId(Long planId, PlanNodeLevelEnum nodeLevel, Long userId, Long eid) {
        this.getMapper().delByPlanId(planId, nodeLevel.getLevel(), userId, eid);
    }

    @Override
    public void updateLevel3nodeScope(List<Long> planNodeSettingIds, Integer nodeScope) {
        this.getMapper().updateLevel3nodeScope(planNodeSettingIds, nodeScope);

    }

    @Override
    public void updateLevel3nodeType(List<Long> planNodeSettingIds, Integer checkNodeType) {
        this.getMapper().updateLevel3nodeType(planNodeSettingIds, checkNodeType);
    }

    @Override
    public void updateLevel3AchieveParty(List<Long> planNodeSettingIds, Integer achieveParty){
        this.getMapper().updateLevel3AchieveParty(planNodeSettingIds,achieveParty);
    }


    @Override
    public List<SleuthCheckPlanNodeSetting> queryPlanNodeByLevel(Long planId, PlanNodeLevelEnum planNodeLevelEnum) {
        SleuthCheckPlanNodeSetting planNodeSetting = new SleuthCheckPlanNodeSetting();
        planNodeSetting.setPlanId(planId);
        planNodeSetting.setNodeLevel(planNodeLevelEnum.getLevel());
        planNodeSetting.setDeleteFlag(YesOrNo._0.getCode());
        return this.selectList(planNodeSetting);
    }

    @Override
    public List<PlanNodeItemBo> queryPlanNodeItems(Long planId) {
        return this.getMapper().queryPlanNodeItems(planId);
    }


    @Override
    public List<Map<String, String>> queryErrorInfoLM(Long nodeSettingId, Date time, int limit) {
        return this.getMapper().queryErrorInfoLM(nodeSettingId, time, limit);
    }

    @Override
    public List<SleuthCheckPlanNodeSetting> queryErrorInfoLN() {
        return this.getMapper().queryErrorInfoLN();
    }

    @Override
    public void updateTime(Long planNodeSettingId) {
        this.getMapper().updateTime(planNodeSettingId);
    }

    @Override
    public List<QuoteStandardItem> getStandardItemUniqueCodeList(String standardCode) {
        // 获取引用的编码
        List<QuoteStandardItem> uniqueCodeList = this.getMapper().getStandardItemUniqueCodeList(standardCode);
        if (CollectionUtils.isEmpty(uniqueCodeList)) {
            return Lists.newArrayList();
        }
        uniqueCodeList.forEach(x -> {
            x.setItemUniqueCodeList(JSON.parseArray(x.getItemUniqueCodes(), String.class));
        });
        return uniqueCodeList;
    }

    @Override
    public void removeByPlanId(Long planId) {
        this.getMapper().removeByPlanId(planId);
    }

    @Override
    public void updateConfig(SleuthCheckPlanNodeSetting newSetting) {
        this.getMapper().updateConfig(newSetting);
    }

}

