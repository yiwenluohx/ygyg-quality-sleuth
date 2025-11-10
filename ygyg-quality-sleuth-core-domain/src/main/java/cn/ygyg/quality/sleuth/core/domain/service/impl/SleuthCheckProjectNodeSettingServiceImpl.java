package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckProjectNodeSettingMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * sleuth_check_project_node_setting
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
@Service("sleuthCheckProjectNodeSettingService")
public class SleuthCheckProjectNodeSettingServiceImpl extends BaseService<SleuthCheckProjectNodeSetting, SleuthCheckProjectNodeSettingMapper> implements SleuthCheckProjectNodeSettingService {

    @Override
    public List<SleuthCheckProjectNodeSetting> listByProjectId(Long projectId) {
        SleuthCheckProjectNodeSetting param = new SleuthCheckProjectNodeSetting();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectId(projectId);
        return this.getMapper().selectList(param);
    }

    public List<EnterpriseProjectNodeSetting> enterpriseIdListByProjectId(Long projectId) {
        return this.getMapper().enterpriseIdListByProjectId(projectId);
    }

    @Override
    public List<SleuthCheckProjectNodeSetting> listByProjectIdAndLevel(long projectId, Integer nodeLevel) {
        SleuthCheckProjectNodeSetting param = new SleuthCheckProjectNodeSetting();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectId(projectId);
        param.setNodeLevel(nodeLevel);
        return this.getMapper().selectList(param);
    }

    @Override
    public void deleteByProjectId(Long projectId) {
        this.getMapper().deleteByProjectId(projectId);
    }

    @Override
    public SleuthCheckProjectNodeSetting findByProjectNodeSettingId(Long projectNodeSettingId) {
        SleuthCheckProjectNodeSetting param = new SleuthCheckProjectNodeSetting();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectNodeSettingId(projectNodeSettingId);
        return this.getMapper().selectOne(param);
    }


    @Override
    public List<SleuthCheckProjectNodeSetting> selectByProjectIdAndParentNodeId(Long projectId, Long nodeId) {
        if (nodeId == null || nodeId <= 0L) {
            return Lists.newArrayList();
        }
        SleuthCheckProjectNodeSetting nodeSetting = new SleuthCheckProjectNodeSetting();
        nodeSetting.setProjectId(projectId);
        nodeSetting.setParentNodeId(nodeId);
        nodeSetting.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(nodeSetting);
    }

    @Override
    public List<SleuthCheckProjectNodeSetting> queryErrorInfoLM() {
        return this.getMapper().queryErrorInfoLM();
    }

    @Override
    public List<SleuthCheckProjectNodeSetting> queryErrorInfoLN() {
        return this.getMapper().queryErrorInfoLN();
    }

    @Override
    public void updateSelectedJson(Long projectId, List<Long> selectedProjectNodeSettingIds) {
        this.getMapper().updateSelectedJson(projectId, selectedProjectNodeSettingIds);
    }

    public void updateSelectedJsonAll(Long projectId) {
        this.getMapper().updateSelectedJsonAll(projectId);
    }

    @Override
    public void updateNotSelectedJson(Long projectId, List<Long> selectedProjectNodeSettingIds) {
        this.getMapper().updateNotSelectedJson(projectId, selectedProjectNodeSettingIds);
    }

    public void updateConfigByPlanNodeSettingId(Long plnNodeSettingId, String configJson) {
        this.getMapper().updateConfigByPlanNodeSettingId(plnNodeSettingId, configJson);
    }

    @Override
    public Map<Long, List<ItemExtInfo>> getItemExtInfoBySettingIds(List<Long> projectNodeSettingId) {
        List<SleuthCheckProjectNodeSetting> settings = this.selectList(projectNodeSettingId).stream().filter(it -> it.getDeleteFlag() == YesOrNo._0.getCode()).collect(Collectors.toList());
        Map<Long, List<ItemExtInfo>> result = Maps.newHashMap();
        for (SleuthCheckProjectNodeSetting setting : settings) {
            PlanNode2Setting planNode2Setting = JsonUtil.toBean(setting.getRuleConfig(), PlanNode2Setting.class);
            List<ItemExtInfo> itemExtInfos = planNode2Setting.getItemExtInfos();
            if (itemExtInfos != null) {
                result.put(setting.getProjectNodeSettingId(), itemExtInfos);
            }
        }
        return result;
    }

    @Override
    public List<SleuthCheckProjectNodeSetting> listByProjectIds(List<Long> projectIds) {
        return this.getMapper().listByProjectIds(projectIds);
    }

    @Override
    public List<SleuthCheckProjectNodeSetting> selectNodeListByProjectIds(List<Long> projectIds){
        if(CollectionUtils.isEmpty(projectIds)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectNodeListByProjectIds(projectIds);
    }
}
