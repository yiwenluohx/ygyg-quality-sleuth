package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.ProjectStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckProjectBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanLinkedProjectCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProjectInfoCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckProjectMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.apache.commons.compress.utils.Lists;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * sleuth_check_project
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
@Service("sleuthCheckProjectService")
public class SleuthCheckProjectServiceImpl extends BaseService<SleuthCheckProject, SleuthCheckProjectMapper> implements SleuthCheckProjectService {

    @Override
    public Page<CheckProjectBo> checkProjectSearch(CheckProjectCmd checkProjectCmd) {
        PageHelper.startPage(checkProjectCmd.getPageNum(), checkProjectCmd.getPageSize());
        return this.getMapper().checkProjectSearch(checkProjectCmd);
    }


    @Override
    public SleuthCheckProject findByProjectId(Long projectId) {
        SleuthCheckProject project = new SleuthCheckProject();
        project.setProjectId(projectId);
        project.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectOne(project);
    }

    @Override
    public SleuthCheckProject findByPlanId(String planUniqueCode, Long enterpriseId,Integer achieveParty) {
        SleuthCheckProject project = new SleuthCheckProject();
        project.setPlanUniqueCode(planUniqueCode);
        project.setDeleteFlag(YesOrNo._0.getCode());
        project.setEnterpriseId(enterpriseId);
        project.setAchieveParty(achieveParty);
        return this.getMapper().selectOne(project);
    }

    @Override
    public void deleteByProjectId(Long projectId) {
        SleuthCheckProject project = new SleuthCheckProject();
        project.setDeleteFlag(YesOrNo._1.getCode());
        project.setProjectId(projectId);
        this.getMapper().update(project);
    }


    @Override
    public List<SleuthCheckProject> queryByProjectCode(String projectCode) {
        SleuthCheckProject project = new SleuthCheckProject();
        project.setDeleteFlag(YesOrNo._0.getCode());
        project.setProjectUniqueCode(projectCode);
        return this.getMapper().selectList(project);
    }

    @Override
    @Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
    public void lockIncr(long projectId, int olLock) {
        if (getMapper().lockIncr(projectId, olLock) == 0) {
            throw new ServiceException("实例信息已更新");
        }
    }

    @Override
    public List<SleuthCheckProject> findByProjectUniqueCode(String projectUniqueCode) {
        SleuthCheckProject param = new SleuthCheckProject();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setProjectUniqueCode(projectUniqueCode);
        return this.getMapper().selectList(param);
    }


    @Override
    public List<ProjectPlanBo> querySupplierObjectCount(List<String> planCodes) {
        return this.getMapper().querySupplierObjectCount(planCodes);
    }


    @Override
    public List<SleuthCheckProject> selectByPlanId(Long planId){
        SleuthCheckProject project = new SleuthCheckProject();
        project.setPlanId(planId);
        project.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(project);
    }

    @Override
    public List<SleuthCheckProject> selectValidByEnterpriseId(Long enterpriseId) {
        SleuthCheckProject project = new SleuthCheckProject();
        project.setEnterpriseId(enterpriseId);
        project.setDeleteFlag(YesOrNo._0.getCode());
        project.setState(ProjectStateEnum.VALID.getCode());
        return this.getMapper().selectList(project);
    }

    @Override
    public List<Long> selectValidProject(List<Integer> states,String categoryUniqueCode){
        if(CollectionUtils.isEmpty(states)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectByStates(states,categoryUniqueCode);
    }

    @Override
    public List<SleuthCheckProject> selectByStatesAndEntId(Long enterpriseId,List<Integer> stateList){
        if(CollectionUtils.isEmpty(stateList)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectByStatesAndEntId(enterpriseId,stateList);
    }

    @Override
    public SleuthCheckProject findMaxUpdateValidProject(String categoryCode,Long enterpriseId,Integer achieveParty) {
        return this.getMapper().findMaxUpdateValidProject(categoryCode,achieveParty,enterpriseId);
    }

    @Override
    public SleuthCheckProject findTemp(String projectUniqueCode) {
        return this.getMapper().findTemp(projectUniqueCode);
    }

    @Override
    public Page<SleuthCheckProject> pageList(PlanLinkedProjectCmd projectCmd) {
        PageHelper.startPage(projectCmd.getPageNum(), projectCmd.getPageSize());
        return this.getMapper().pageQuery(projectCmd);
    }


    @Override
    public List<SleuthCheckProject> selectLatestProjectByUniqueCode(List<String> uniqueCodes){
        if(CollectionUtils.isEmpty(uniqueCodes)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectByUniqueCodes(uniqueCodes);
    }

    @Override
    public List<SleuthCheckProject> selectByParam(ProjectInfoCmd infoCmd){
        if(infoCmd.getPlanId()==null){
            return Lists.newArrayList();
        }
        return this.getMapper().selectByParam(infoCmd);
    }

    @Override
    public void deleteByProjectIds(List<Long> projectIds){
        if(CollectionUtils.isEmpty(projectIds)){
            return;
        }
        this.getMapper().updateForDeletedByProjectIds(projectIds);
    }

    @Override
    public List<ProjectPlanBo> querySupplierObject(List<String> planUniqueCodes, Integer achieveParty) {
        return this.getMapper().querySupplierObject(planUniqueCodes,achieveParty);
    }

}
