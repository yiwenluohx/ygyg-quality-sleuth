package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectDetailCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectHandleCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.ProjectNodeConfigCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.SleuthProjectInitCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanLinkedProjectCmd;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface SleuthProjectAppService {

    void disableProject(Long projectId,Integer type);

    void deleteProject(Long projectId,Integer type);

    void saveConfig(ProjectNodeConfigCmd configCmd);

    ProjectPlanDetailBo planDetail(String planUniqueCode);

    /**
     * 初始化
     *
     * @param copyProperties 复制属性
     * @param source         创建源头 0 - 运营 1 - 供应商
     * @return {@link Long}
     */
    Long init(SleuthProjectInitCmd copyProperties,int source);

     Long shengji(Long projectId, Long planId);

    /**
     * 获取实例详情
     *
     * @param param
     * @return
     */
    ProjectInfoBo getProjectInfo(ProjectDetailCmd param);

    Long edit(Long projectId,Integer type);

    ProjectNodeSettingItemBo viewItem(Long projectNodeSettingId);

    /**
     * 获取质控规则
     *
     * @param projectNodeSettingId
     * @return
     */
    CheckRuleInfoBo getCheckConfig(Long projectNodeSettingId);

    /**
     * 初始化设备场景节点
     *
     * @param planId
     * @param projectId
     */
    void initIotSceneNode(Long planId, Long projectId);

    /**
     * 根据 质控项projectNodeSettingId 获取整个树信息
     * @param projectNodeSettingId
     * @return
     */
    ProjectTreeBo queryProjectSettingInfo(Long projectNodeSettingId);

    /**
     * 根据 质控项projectNodeSettingId 获取路径
     * @param projectNodeSettingId
     * @return
     */
    ProjectPathBo queryProjectPath(Long projectNodeSettingId);

    List<String> queryProjectPathName(Long projectNodeSettingId);

    /**
     * 查询实例下的模块和项信息
     * @param project
     * @return
     */
    List<ProjectModuleInfoBo>  queryProjectInfo(Long project);

    PagedResultVo<LinkedProjectInfoBo> linkedProject(PlanLinkedProjectCmd projectCmd);

    /**
     * 平台运营批量自动创建实例
     * 当前实例失效，在生成新的实例
     * @param projectHandleCmd
     */
    void autoCreateProject(ProjectHandleCmd projectHandleCmd);



    /**
     * 企业授权
     * @param infoModel
     */
    Long enterpriseAuth(EnterpriseInfoModel infoModel,Boolean specialFlag);
    /**
     * 创建实例时 查询已经授权过的供应商
     */
    List<EnterpriseInfoModel> queryAuthEnterpriseInfo();
}
