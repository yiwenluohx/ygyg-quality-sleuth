package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.NotNull;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:41
 * @menu
 */
public class PlanNodeSettingModelParam {


    /**
     * 节点配置主键ID
     * Code generator automatic generation
     */
    private Long planNodeSettingId;

    private Long planId;
    /**
     * 节点等级 0场景 1模块 2质检项
     * Code generator automatic generation
     */
    @NotNull(message = "nodeLevel不能为null")
    private Integer nodeLevel;
    /**
     * 节点范围 0单品 1批次 2原材料
     * Code generator automatic generation
     */
    @NotNull(message = "nodeScope不能为null")
    private Integer nodeScope;
    /**
     * 节点名称
     * Code generator automatic generation
     */
    //@NotNull(message = "planNodeName不能为null")
    private String planNodeName = "";

    /**
     * 实施方法
     */
    @NotNull(message = "achieveParty不能为null")
    private Integer achieveParty;

    /**
     * 节点类型 0成品 1半成品,2 运营
     */
    @NotNull(message = "checkNodeType不能为null")
    private Integer checkNodeType;

    /**
     * 全局锁
     */
    private Long globalLock;


    public Long getPlanNodeSettingId() {
        return planNodeSettingId;
    }

    public void setPlanNodeSettingId(Long planNodeSettingId) {
        this.planNodeSettingId = planNodeSettingId;
    }

    public Integer getNodeLevel() {
        return nodeLevel;
    }

    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    public Integer getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    public String getPlanNodeName() {
        return planNodeName == null ? null : planNodeName.trim();
    }

    public void setPlanNodeName(String planNodeName) {
        this.planNodeName = planNodeName;
    }

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public Long getGlobalLock() {
        return globalLock;
    }

    public void setGlobalLock(Long globalLock) {
        this.globalLock = globalLock;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }
}
