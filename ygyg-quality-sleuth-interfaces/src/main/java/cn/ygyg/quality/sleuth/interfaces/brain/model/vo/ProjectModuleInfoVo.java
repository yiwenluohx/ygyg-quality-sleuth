package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/15 16:39
 * @menu
 */
public class ProjectModuleInfoVo implements Serializable {
    /**
     * 实例主键
     */
    private Long projectId;
    /**
     * 节点id
     */
    private Long projectNodeSettingId;
    /**
     * 方案节点主键ID
     */
    private Long planNodeId;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 节点等级 0场景 1模块 2质检项
     */
    private Integer nodeLevel;
    /**
     *节点范围 0单品 1批次
     */
    private Integer nodeScope;
    /**
     * 质控项信息
     */
    private List<ProjectItemInfoVo> projectItemInfoLists;

    public List<ProjectItemInfoVo> getProjectItemInfoLists() {
        return projectItemInfoLists;
    }

    public void setProjectItemInfoLists(List<ProjectItemInfoVo> projectItemInfoLists) {
        this.projectItemInfoLists = projectItemInfoLists;
    }

    public Integer getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public Long getPlanNodeId() {
        return planNodeId;
    }

    public void setPlanNodeId(Long planNodeId) {
        this.planNodeId = planNodeId;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    public Integer getNodeLevel() {
        return nodeLevel;
    }

    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

}
