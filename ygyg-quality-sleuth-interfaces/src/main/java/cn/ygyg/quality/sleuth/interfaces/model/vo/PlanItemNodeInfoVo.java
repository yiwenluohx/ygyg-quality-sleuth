package cn.ygyg.quality.sleuth.interfaces.model.vo;

import java.io.Serializable;

/**
 * 方案项详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/27 11:00
 */
public class PlanItemNodeInfoVo implements Serializable {

    /**
     * 模块详情
     */
    PlanNodeSettingModelVo planNodeSettingModelVo;

    /**
     * 项详情
     */
    PlanNodeSettingItemVo planNodeSettingItemVo;


    public PlanNodeSettingModelVo getPlanNodeSettingModelVo() {
        return planNodeSettingModelVo;
    }

    public void setPlanNodeSettingModelVo(PlanNodeSettingModelVo planNodeSettingModelVo) {
        this.planNodeSettingModelVo = planNodeSettingModelVo;
    }

    public PlanNodeSettingItemVo getPlanNodeSettingItemVo() {
        return planNodeSettingItemVo;
    }

    public void setPlanNodeSettingItemVo(PlanNodeSettingItemVo planNodeSettingItemVo) {
        this.planNodeSettingItemVo = planNodeSettingItemVo;
    }
}
