package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.PlanDetailBo;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/4 15:24
 */
public class ProjectPlanDetailVo extends PlanDetailBo {

    /**
     * 方案使用数量
     */
    private Integer planUsedCount;

    public Integer getPlanUsedCount() {
        return planUsedCount;
    }

    public void setPlanUsedCount(Integer planUsedCount) {
        this.planUsedCount = planUsedCount;
    }
}
