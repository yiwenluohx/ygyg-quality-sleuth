package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;

import java.util.List;
import java.util.Map;

/**
 * sleuth_check_project_node_setting
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
public interface SleuthCheckProjectNodeSettingService extends IBaseService<SleuthCheckProjectNodeSetting> {

    /**
     * 根据方案id查询配置列表
     *
     * @param projectId 项目id
     * @return {@link List}<{@link SleuthCheckProjectNodeSetting}>
     */
    List<SleuthCheckProjectNodeSetting> listByProjectId(Long projectId);

    List<EnterpriseProjectNodeSetting> enterpriseIdListByProjectId(Long projectId);

    /**
     * 通过项目id列表和等级
     *
     * @param projectId 项目id
     * @param nodeLevel 节点级别
     * @return {@link List}<{@link SleuthCheckProjectNodeSetting}>
     */
    List<SleuthCheckProjectNodeSetting> listByProjectIdAndLevel(long projectId, Integer nodeLevel);

    void deleteByProjectId(Long projectId);

    SleuthCheckProjectNodeSetting findByProjectNodeSettingId(Long projectNodeSettingId);

    List<SleuthCheckProjectNodeSetting> listByProjectIds(List<Long> projectIds);

    List<SleuthCheckProjectNodeSetting> selectByProjectIdAndParentNodeId(Long projectId, Long nodeId);

    List<SleuthCheckProjectNodeSetting> queryErrorInfoLM();

    List<SleuthCheckProjectNodeSetting> queryErrorInfoLN();

    void updateSelectedJson(Long projectId, List<Long> selectedProjectNodeSettingIds);

    void updateSelectedJsonAll(Long projectId);

    void updateNotSelectedJson(Long projectId, List<Long> selectedProjectNodeSettingIds);

    void updateConfigByPlanNodeSettingId(Long plnNodeSettingId, String configJson);


    Map<Long, List<ItemExtInfo>> getItemExtInfoBySettingIds(List<Long> projectNodeSettingId);

    List<SleuthCheckProjectNodeSetting> selectNodeListByProjectIds(List<Long> projectIds);

}
