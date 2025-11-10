package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;

import javax.persistence.Column;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:41
 * @menu
 */
@Valid
public class PlanNodeSettingItemParam {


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
    @Column(name = "node_level")
    @NotNull(message = "nodeLevel不能为null")
    private Integer nodeLevel;

    /**
     * 节点名称
     * Code generator automatic generation
     */
    //@NotNull(message = "planNodeName不能为null")
    private String planNodeName = "";

    /**
     * 配置
     */
    @NotNull(message = "ruleConfigs不能为null")
    @Valid
    private List<ItemRuleConfig> ruleConfigs;

    /**
     * 是否必选 0必选 1不必选
     */
    private int required;

    /*
     * PROD_IOT 生产物联采集
     * PROD_PLAN 供应商生产计划
     */
    @NotNull(message = "detectSourceType不能为空")
    private String detectSourceType;

    /**
     * 场景code
     */
    private String iotScene;

    /**
     * 场景名称
     */
    private String iotSceneName;


    /**
     * 全局锁
     */
    private Long globalLock;

    /**
     * 附加信息
     */
    private List<ItemExtInfo> itemExtInfos;

    /**
     * 实施方
     */
    @NotNull(message = "achieveParty不能为null")
    private Integer achieveParty;

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public List<ItemExtInfo> getItemExtInfos() {
        return itemExtInfos;
    }

    public void setItemExtInfos(List<ItemExtInfo> itemExtInfos) {
        this.itemExtInfos = itemExtInfos;
    }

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


    public String getPlanNodeName() {
        return planNodeName == null ? null : planNodeName.trim();
    }

    public void setPlanNodeName(String planNodeName) {
        this.planNodeName = planNodeName;
    }

    public List<ItemRuleConfig> getRuleConfigs() {
        return ruleConfigs;
    }

    public void setRuleConfigs(List<ItemRuleConfig> ruleConfigs) {
        this.ruleConfigs = ruleConfigs;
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

    public int getRequired() {
        return required;
    }

    public void setRequired(int required) {
        this.required = required;
    }
    public String getDetectSourceType() {
        return detectSourceType;
    }

    public void setDetectSourceType(String detectSourceType) {
        this.detectSourceType = detectSourceType;
    }

    public String getIotScene() {
        return iotScene;
    }

    public void setIotScene(String iotScene) {
        this.iotScene = iotScene;
    }

    public String getIotSceneName() {
        return iotSceneName;
    }

    public void setIotSceneName(String iotSceneName) {
        this.iotSceneName = iotSceneName;
    }
}
