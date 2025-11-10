package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 方案结构节点Cmd
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/29 15:36
 * @menu 方案结构节点Cmd
 */
public class CheckPlanNodeCmd implements Serializable {

    /**
     * 方案节点主键ID
     */
    private Long planNodeId;
    /**
     * 节点名称
     */
    private String planNodeName;
    /**
     * 节点等级 0场景 1模块 2质检项
     */
    private Integer nodeLevel;
    /**
     * 节点类型 0实时监控 1实验监控
     * - nodeLevel=2 值有意义
     */
    private Integer nodeType;

    /**
     * 配置ID
     */
    private Long planNodeSettingId;
    /**
     * 设置的范围值，从配置中获取
     */
    private Integer scope;

    /**
     *  设置的范围值，从配置中获取
     */
    private Integer checkNodeType;

    /**
     * 0:供应商，1：采购商
     */
    private Integer achieveParty;
    /**
     * 下个等级集合
     */
    private List<CheckPlanNodeCmd> children;

    public Integer getAchieveParty() {
        return achieveParty;
    }

    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    /**
     * Gets the value of planNodeId. *
     *
     * @return the value of planNodeId
     */
    public Long getPlanNodeId() {
        return planNodeId;
    }

    /**
     * Sets the planNodeId.
     *
     * <p>You can use getPlanNodeId() to get the value of planNodeId</p>
     *
     * @param planNodeId planNodeId
     */
    public void setPlanNodeId(Long planNodeId) {
        this.planNodeId = planNodeId;
    }

    /**
     * Gets the value of planNodeName. *
     *
     * @return the value of planNodeName
     */
    public String getPlanNodeName() {
        if (planNodeName == null) return null;
        return planNodeName.trim();
    }

    /**
     * Sets the planNodeName.
     *
     * <p>You can use getPlanNodeName() to get the value of planNodeName</p>
     *
     * @param planNodeName planNodeName
     */
    public void setPlanNodeName(String planNodeName) {
        this.planNodeName = planNodeName;
    }

    /**
     * Gets the value of nodeLevel. *
     *
     * @return the value of nodeLevel
     */
    public Integer getNodeLevel() {
        return nodeLevel;
    }

    /**
     * Sets the nodeLevel.
     *
     * <p>You can use getNodeLevel() to get the value of nodeLevel</p>
     *
     * @param nodeLevel nodeLevel
     */
    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    /**
     * Gets the value of nodeType. *
     *
     * @return the value of nodeType
     */
    public Integer getNodeType() {
        return nodeType;
    }

    /**
     * Sets the nodeType.
     *
     * <p>You can use getNodeType() to get the value of nodeType</p>
     *
     * @param nodeType nodeType
     */
    public void setNodeType(Integer nodeType) {
        this.nodeType = nodeType;
    }

    /**
     * Gets the value of planNodeSettingId. *
     *
     * @return the value of planNodeSettingId
     */
    public Long getPlanNodeSettingId() {
        return planNodeSettingId;
    }

    /**
     * Sets the planNodeSettingId.
     *
     * <p>You can use getPlanNodeSettingId() to get the value of planNodeSettingId</p>
     *
     * @param planNodeSettingId planNodeSettingId
     */
    public void setPlanNodeSettingId(Long planNodeSettingId) {
        this.planNodeSettingId = planNodeSettingId;
    }

    /**
     * Gets the value of children. *
     *
     * @return the value of children
     */
    public List<CheckPlanNodeCmd> getChildren() {
        return children;
    }

    /**
     * Sets the children.
     *
     * <p>You can use getChildren() to get the value of children</p>
     *
     * @param children children
     */
    public void setChildren(List<CheckPlanNodeCmd> children) {
        this.children = children;
    }

    /**
     * Gets the value of scope. *
     *
     * @return the value of scope
     */
    public Integer getScope() {
        return scope;
    }

    /**
     * Sets the scope.
     *
     * <p>You can use getScope() to get the value of scope</p>
     *
     * @param scope scope
     */
    public void setScope(Integer scope) {
        this.scope = scope;
    }

    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }
}
