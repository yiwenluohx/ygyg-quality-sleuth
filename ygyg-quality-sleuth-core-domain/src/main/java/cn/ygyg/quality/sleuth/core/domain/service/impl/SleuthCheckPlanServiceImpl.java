package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.PlanStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckPlanCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckPlanMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_plan
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
@Service("sleuthCheckPlanService")
public class SleuthCheckPlanServiceImpl extends BaseService<SleuthCheckPlan, SleuthCheckPlanMapper> implements SleuthCheckPlanService {



    @Override
    public List<SleuthCheckPlan> selectByPlanNo(String planNo){
        SleuthCheckPlan plan = new SleuthCheckPlan();
        plan.setPlanUniqueCode(planNo);
        plan.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(plan);
    }





    @Override
    public Page<CheckPlanBo> searchCheckPlanList(CheckPlanCmd checkPlanCmd) {
        PageHelper.startPage(checkPlanCmd.getPageNum(), checkPlanCmd.getPageSize());
        return this.getMapper().searchCheckPlanList(checkPlanCmd);
    }

    @Override
    public SleuthCheckPlan oneByPlanId(Long planId) {
        SleuthCheckPlan param = new SleuthCheckPlan();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setPlanId(planId);
        return this.getMapper().selectOne(param);
    }

    @Override
    public int updateGlobalLock(Long planId, Integer globalLock) {
        return this.getMapper().updateGlobalLock(planId, globalLock);
    }

    @Override
    public SleuthCheckPlan queryByPlanUniqueCode(String planUniqueCode) {
        SleuthCheckPlan param = new SleuthCheckPlan();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setPlanUniqueCode(planUniqueCode);
        param.setLatestFlag(YesOrNo._1.getCode());
        param.setState(PlanStateEnum.VALID.getCode());
        return this.getMapper().selectOne(param);
    }

    @Override
    public Page<CheckPlanBo> searchProjectPlanList(CheckPlanCmd checkPlanCmd) {
        PageHelper.startPage(checkPlanCmd.getPageNum(), checkPlanCmd.getPageSize());
        return this.getMapper().searchProjectPlanList(checkPlanCmd);
    }

    @Override
    public List<SleuthCheckPlan> selectLatestList(String planUniqueCode) {
        SleuthCheckPlan param = new SleuthCheckPlan();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setPlanUniqueCode(planUniqueCode);
        param.setLatestFlag(YesOrNo._1.getCode());
        return this.getMapper().selectList(param);
    }

}
