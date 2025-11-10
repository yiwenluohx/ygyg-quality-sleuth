package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/27 14:11
 */
public class PlanItemNodeInfoBo implements Serializable {
    /**
     * 模块详情
     */
    PlanNodeSettingModelBo planNodeSettingModelBo;
    /**
     * 项详情
     */
    PlanNodeSettingItemBo planNodeSettingItemBo;

    public PlanNodeSettingModelBo getPlanNodeSettingModelBo() {
        return planNodeSettingModelBo;
    }

    public void setPlanNodeSettingModelBo(PlanNodeSettingModelBo planNodeSettingModelBo) {
        this.planNodeSettingModelBo = planNodeSettingModelBo;
    }

    public PlanNodeSettingItemBo getPlanNodeSettingItemBo() {
        return planNodeSettingItemBo;
    }

    public void setPlanNodeSettingItemBo(PlanNodeSettingItemBo planNodeSettingItemBo) {
        this.planNodeSettingItemBo = planNodeSettingItemBo;
    }
}
