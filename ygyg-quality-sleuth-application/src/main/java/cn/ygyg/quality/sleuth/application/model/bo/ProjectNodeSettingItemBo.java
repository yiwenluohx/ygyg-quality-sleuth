package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午4:59
 * @menu
 */
public class ProjectNodeSettingItemBo implements Serializable {


    /**
     * 规则
     */
    private List<ItemRuleConfig> itemRuleConfigs;

    /**
     * 附加信息
     */
    private List<ItemExtInfo> itemExtInfos;

    private int required;
    /**
     * 模块名称
     */
    private String moduleName;
    /**
     * 实施方 0供应商
     * Code generator automatic generation
     */
    private Integer achieveParty;
    /**
     * 节点类型 -1未知 0成品 1半成品
     * Code generator automatic generation
     */
    private Integer checkNodeType;
    /**
     * 节点范围 0单品 1批次 2半成品
     * Code generator automatic generation
     */
    private Integer nodeScope;
    /**
     * 实例配置Id
     */
    private Long projectNodeSettingId;
    /**
     * 实例主键
     * Code generator automatic generation
     */
    private Long projectId;

    private String detectSourceType;

    private String iotScene;

    private String iotSceneName;

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }

    public Integer getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    public List<ItemExtInfo> getItemExtInfos() {
        return itemExtInfos;
    }

    public void setItemExtInfos(List<ItemExtInfo> itemExtInfos) {
        this.itemExtInfos = itemExtInfos;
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

    public List<ItemRuleConfig> getItemRuleConfigs() {
        return itemRuleConfigs;
    }

    public void setItemRuleConfigs(List<ItemRuleConfig> itemRuleConfigs) {
        this.itemRuleConfigs = itemRuleConfigs;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public int getRequired() {
        return required;
    }

    public void setRequired(int required) {
        this.required = required;
    }
}

