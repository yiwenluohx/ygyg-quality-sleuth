package cn.ygyg.quality.sleuth.application.model;


import cn.ygyg.quality.sleuth.application.model.bo.ItemInfoBo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 17:02
 * @menu
 */
public class HalfCheckItemTaskDetailBo extends ItemInfoBo {
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long halfItemTaskDetailId;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long halfItemTaskId;
    /**
     * 规则ID
     * Code generator automatic generation
     */
    private Long projectItemRuleId;
    /**
     * 项规则条件名称
     * Code generator automatic generation
     */
    private String itemRuleName;
    /**
     * 数据来源
     * Code generator automatic generation
     */
    private String detectSourceType;
    /**
     * 实测值
     * Code generator automatic generation
     */
    private String actualValue;
    /**
     * 计划值
     * Code generator automatic generation
     */
    private String planValue;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;
    /**
     * 同样品第几次数
     * Code generator automatic generation
     */
    private Integer recheckCount;
    /**
     * 最后检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;

    public Integer getRecheckCount() {
        return recheckCount;
    }

    public void setRecheckCount(Integer recheckCount) {
        this.recheckCount = recheckCount;
    }

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Long getHalfItemTaskDetailId() {
        return halfItemTaskDetailId;
    }

    public void setHalfItemTaskDetailId(Long halfItemTaskDetailId) {
        this.halfItemTaskDetailId = halfItemTaskDetailId;
    }

    public Long getHalfItemTaskId() {
        return halfItemTaskId;
    }

    public void setHalfItemTaskId(Long halfItemTaskId) {
        this.halfItemTaskId = halfItemTaskId;
    }

    public Long getProjectItemRuleId() {
        return projectItemRuleId;
    }

    public void setProjectItemRuleId(Long projectItemRuleId) {
        this.projectItemRuleId = projectItemRuleId;
    }

    public String getItemRuleName() {
        return itemRuleName;
    }

    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

    public String getDetectSourceType() {
        return detectSourceType;
    }

    public void setDetectSourceType(String detectSourceType) {
        this.detectSourceType = detectSourceType;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public String getPlanValue() {
        return planValue;
    }

    public void setPlanValue(String planValue) {
        this.planValue = planValue;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }
}
