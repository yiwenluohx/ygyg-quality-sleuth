package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.util.List;

/**
 * 方案node
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/29 15:00
 */
public class PlanNodeModel implements Serializable {
    /**
     * 节点id
     */
    private Long planNodeId;
    /**
     * 节点名称
     */
    private String planNodeName;
    /**
     * 节点层级
     */
    private Integer nodeLevel;
    /**
     * 节点类型
     */
    private Integer nodeType;

    /**
     * 节点配置id
     */
    private Long planNodeSettingId;
    /**
     * 是否必选 0必选 1不必选
     */
    private int required;

    private Integer achieveParty;

    /**
     * 子节点
     */
    private List<PlanNodeModel> children;

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    public int getRequired() {
        return required;
    }

    public void setRequired(int required) {
        this.required = required;
    }

    public Long getPlanNodeSettingId() {
        return planNodeSettingId;
    }

    public void setPlanNodeSettingId(Long planNodeSettingId) {
        this.planNodeSettingId = planNodeSettingId;
    }

    public Long getPlanNodeId() {
        return planNodeId;
    }

    public void setPlanNodeId(Long planNodeId) {
        this.planNodeId = planNodeId;
    }

    public String getPlanNodeName() {
        return planNodeName;
    }

    public void setPlanNodeName(String planNodeName) {
        this.planNodeName = planNodeName;
    }

    public List<PlanNodeModel> getChildren() {
        return children;
    }

    public void setChildren(List<PlanNodeModel> children) {
        this.children = children;
    }

    public Integer getNodeLevel() {
        return nodeLevel;
    }

    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    public Integer getNodeType() {
        return nodeType;
    }

    public void setNodeType(Integer nodeType) {
        this.nodeType = nodeType;
    }
}
