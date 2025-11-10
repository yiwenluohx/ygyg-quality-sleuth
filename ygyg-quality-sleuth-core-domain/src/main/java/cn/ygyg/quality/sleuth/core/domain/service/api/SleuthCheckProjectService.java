package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckProjectBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanLinkedProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProjectInfoCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_project
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
public interface SleuthCheckProjectService extends IBaseService<SleuthCheckProject> {
    /**
     * 实例列表
     *
     * @param checkProjectCmd
     * @return
     */
    Page<CheckProjectBo> checkProjectSearch(CheckProjectCmd checkProjectCmd);

    SleuthCheckProject findByProjectId(Long projectId);

    SleuthCheckProject findByPlanId(String planUniqueCode, Long enterpriseId, Integer achieveParty);

    List<SleuthCheckProject> queryByProjectCode(String projectCode);

    void deleteByProjectId(Long projectId);

    /**
     * 锁增加
     *
     * @param projectId 项目id
     * @param oldLock   旧锁
     * @return long
     */
    void lockIncr(long projectId, int oldLock);

    /**
     * 根据实例code查询
     *
     * @param projectUniqueCode
     * @return
     */
    List<SleuthCheckProject> findByProjectUniqueCode(String projectUniqueCode);

    /**
     * 获取供应商引用方案实例数
     *
     * @param planCodes
     * @return
     */
    List<ProjectPlanBo> querySupplierObjectCount(List<String> planCodes);

    List<SleuthCheckProject> selectByPlanId(Long planId);

    /**
     * 查询生效的企业实例
     *
     * @param enterpriseId
     * @return
     */
    List<SleuthCheckProject> selectValidByEnterpriseId(Long enterpriseId);

    List<Long> selectValidProject(List<Integer> states, String categoryUniqueCode);

    List<SleuthCheckProject> selectByStatesAndEntId(Long enterpriseId, List<Integer> stateList);

    SleuthCheckProject findMaxUpdateValidProject( String categoryCode, Long enterpriseId,Integer achieveParty);

    SleuthCheckProject findTemp(String projectUniqueCode);

    Page<SleuthCheckProject> pageList(PlanLinkedProjectCmd projectCmd);

    List<SleuthCheckProject> selectLatestProjectByUniqueCode(List<String> uniqueCodes);

    List<SleuthCheckProject> selectByParam(ProjectInfoCmd infoCmd);

    void deleteByProjectIds(List<Long> projectIds);

    List<ProjectPlanBo> querySupplierObject(List<String> planUniqueCodes, Integer achieveParty);
}
