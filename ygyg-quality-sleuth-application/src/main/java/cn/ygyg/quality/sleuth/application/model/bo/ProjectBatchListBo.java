package cn.ygyg.quality.sleuth.application.model.bo;

import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.List;

/**
 * 实例生产批次列表信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/10 21:43
 * @menu 实例生产批次列表信息
 */
public class ProjectBatchListBo implements Serializable {
    /**
     * 实例主键
     */
    private Long projectId;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 排序编号
     */
    private Integer sortNo;
    /**
     * 场景名称
     */
    private String sceneName;
    /**
     * 场景排序
     */
    private Integer sceneNo;
    /**
     * 模块名称
     */
    private String moduleName;
    /**
     * 模块排序
     */
    private Integer moduleNo;
    /**
     * 项名称
     */
    private String nodeName;
    /**
     * 项排序
     */
    private Integer nodeNo ;
    /**
     * 节点id
     */
    private Long projectNodeSettingId;
    /**
     * 方案节点主键ID
     */
    private Long planNodeId;
    /**
     * 父节点
     */
    private Long parentNodeId;
    /**
     * 检测样品数
     */
    private Integer checkCount;
    /**
     * 不合格数
     */
    private Integer unqualifiedCount;
    /**
     * 检测日期
     */
    private String lastDate;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Integer getSortNo() {
        return sortNo;
    }

    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    public String getSceneName() {
        return sceneName;
    }

    public void setSceneName(String sceneName) {
        this.sceneName = sceneName;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getNodeName() {
        return nodeName;
    }

    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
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

    public Long getParentNodeId() {
        return parentNodeId;
    }

    public void setParentNodeId(Long parentNodeId) {
        this.parentNodeId = parentNodeId;
    }

    public Integer getCheckCount() {
        return checkCount;
    }

    public void setCheckCount(Integer checkCount) {
        this.checkCount = checkCount;
    }

    public Integer getUnqualifiedCount() {
        return unqualifiedCount;
    }

    public void setUnqualifiedCount(Integer unqualifiedCount) {
        this.unqualifiedCount = unqualifiedCount;
    }

    public String getLastDate() {
        return lastDate;
    }

    public void setLastDate(String lastDate) {
        this.lastDate = lastDate;
    }

    public Integer getSceneNo() {
        return sceneNo;
    }

    public void setSceneNo(Integer sceneNo) {
        this.sceneNo = sceneNo;
    }

    public Integer getModuleNo() {
        return moduleNo;
    }

    public void setModuleNo(Integer moduleNo) {
        this.moduleNo = moduleNo;
    }

    public Integer getNodeNo() {
        return nodeNo;
    }

    public void setNodeNo(Integer nodeNo) {
        this.nodeNo = nodeNo;
    }
}
