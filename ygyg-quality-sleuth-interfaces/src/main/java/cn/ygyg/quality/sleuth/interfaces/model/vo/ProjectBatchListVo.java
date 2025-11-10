package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.ProjectBatchListBo;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * 指控大脑 实例详情 批次列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/11 15:20
 * @menu 指控大脑 实例详情 批次列表
 */
public class ProjectBatchListVo {
    /**
     * 实例主键
     */
    @ApiModelProperty(value = "实例主键")
    private Long projectId;
    /**
     * 实例名称
     */
    @ApiModelProperty(value = "实例名称")
    private String projectName;
    /**
     * 场景名称
     */
    @ApiModelProperty(value = "场景名称")
    private String sceneName;
    /**
     * 模块名称
     */
    @ApiModelProperty(value = "模块名称")
    private String moduleName;
    /**
     * 项名称
     */
    @ApiModelProperty(value = "项名称")
    private String nodeName;
    /**
     * 节点id
     */
    @ApiModelProperty(value = "节点id")
    private Long projectNodeSettingId;
    /**
     * 方案节点主键ID
     */
    @ApiModelProperty(value = "方案节点主键ID")
    private Long planNodeId;
    /**
     * 检测样品数
     */
    @ApiModelProperty(value = "检测样品数")
    private Integer checkCount;
    /**
     * 不合格数
     */
    @ApiModelProperty(value = "不合格数")
    private Integer unqualifiedCount;
    /**
     * 检测日期
     */
    @ApiModelProperty(value = "检测日期")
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
}
