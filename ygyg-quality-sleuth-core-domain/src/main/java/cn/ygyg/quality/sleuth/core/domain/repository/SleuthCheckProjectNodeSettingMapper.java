package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseProjectNodeSetting;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_project_node_setting
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
public interface SleuthCheckProjectNodeSettingMapper extends Mapper<SleuthCheckProjectNodeSetting> {

    void deleteByProjectId(@Param("projectId") Long projectId);

    List<SleuthCheckProjectNodeSetting> listByProjectIds(@Param("projectIds") List<Long> projectIds);

    List<EnterpriseProjectNodeSetting> enterpriseIdListByProjectId(@Param("projectId") Long projectId);

    List<SleuthCheckProjectNodeSetting> queryErrorInfoLN();

    List<SleuthCheckProjectNodeSetting> queryErrorInfoLM();

    void updateSelectedJson(@Param("projectId") Long projectId, @Param("selectedProjectNodeSettingIds") List<Long> selectedProjectNodeSettingIds);

    void updateSelectedJsonAll(@Param("projectId") Long projectId);


    void updateNotSelectedJson(@Param("projectId") Long projectId, @Param("selectedProjectNodeSettingIds") List<Long> selectedProjectNodeSettingIds);

    void updateConfigByPlanNodeSettingId(@Param("plnNodeSettingId") Long plnNodeSettingId,@Param("configJson") String configJson);


    List<SleuthCheckProjectNodeSetting> selectNodeListByProjectIds(@Param("projectIds") List<Long> projectIds);
}