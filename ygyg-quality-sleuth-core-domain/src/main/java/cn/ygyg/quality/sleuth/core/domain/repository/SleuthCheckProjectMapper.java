package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckProjectBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanLinkedProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProjectInfoCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_project
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
public interface SleuthCheckProjectMapper extends Mapper<SleuthCheckProject> {
    /**
     * 实例列表查询
     *
     * @param checkProjectCmd
     * @return
     */
    Page<CheckProjectBo> checkProjectSearch(CheckProjectCmd checkProjectCmd);

    /**
     * 锁增加
     *
     * @param id      id
     * @param oldLock 旧锁
     * @return int
     */
    int lockIncr(@Param("id") long id, @Param("oldLock") int oldLock);

    /**
     * 获取供应商引用实例数
     * @param planCodes
     * @return
     */
    List<ProjectPlanBo> querySupplierObjectCount(@Param("planCodes") List<String> planCodes);


    List<Long> selectByStates(@Param("list") List<Integer> stateList,@Param("categoryUniqueCode") String categoryUniqueCode);


    List<SleuthCheckProject> selectByStatesAndEntId(@Param("enterpriseId") Long enterpriseId,@Param("list") List<Integer> stateList);

    SleuthCheckProject findMaxUpdateValidProject(@Param("categoryUniqueCode") String categoryUniqueCode,@Param("achieveParty") Integer achieveParty,@Param("enterpriseId") Long enterpriseId);

    SleuthCheckProject findTemp(@Param("projectUniqueCode") String projectUniqueCode);

    Page<SleuthCheckProject> pageQuery(PlanLinkedProjectCmd project);

    /**
     * 通过实例code查询最新的实例
     * @param projectCodes
     * @return
     */
    List<SleuthCheckProject> selectByUniqueCodes(List<String> projectCodes);


    List<SleuthCheckProject> selectByParam(ProjectInfoCmd infoCmd);

    void updateForDeletedByProjectIds(@Param("list") List<Long> projectIds);

    List<ProjectPlanBo> querySupplierObject(@Param("planUniqueCodes")List<String> planUniqueCodes,@Param("achieveParty") Integer achieveParty);
}