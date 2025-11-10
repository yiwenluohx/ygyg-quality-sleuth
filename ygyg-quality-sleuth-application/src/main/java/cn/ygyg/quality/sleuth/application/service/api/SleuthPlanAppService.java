package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.bo.PlanBaseInfoBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanInfoBo;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanDetailCmd;
import io.swagger.models.auth.In;

public interface SleuthPlanAppService {
    /**
     * 方案失效
     * @param planId
     */
    void disablePlan(Long planId);

    /**
     * 方案详情
     * @param checkPlanDetailCmd
     * @return
     */
    PlanDetailBo viewPlan(CheckPlanDetailCmd checkPlanDetailCmd);

    /**
     * 复制方案详情回显
     * @param planNo
     * @return
     */
    PlanDetailBo latestDetail(String planNo);

    /**
     * 方案详情
     * @param planId
     * @return
     */
    PlanBaseInfoBo planBaseInfo(Long planId);


    PlanInfoBo planInfo(Long planId);

    //查询最新方案
    PlanInfoBo planInfo(String planCode, Integer achieveParty);
}
