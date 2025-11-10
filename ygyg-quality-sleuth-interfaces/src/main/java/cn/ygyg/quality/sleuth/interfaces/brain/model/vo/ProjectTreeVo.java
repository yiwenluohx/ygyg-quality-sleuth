package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 实例项树状信息
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/12 16:49
 * @menu 实例项树状信息
 */
public class ProjectTreeVo implements Serializable {
    /**
     * 实例主键
     */
    @ApiModelProperty(value = "实例主键")
    private Long projectId;
    /**
     * 实例名称
     */
    @ApiModelProperty(value = "名称")
    private String projectName;
    /**
     * 子集
     */
    @ApiModelProperty(value = "实例下信息")
    private List<ProjectTreeVo.ProjectNodeSettingBo> projectNodeSettings;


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

    public List<ProjectNodeSettingBo> getProjectNodeSettings() {
        return projectNodeSettings;
    }

    public void setProjectNodeSettings(List<ProjectNodeSettingBo> projectNodeSettings) {
        this.projectNodeSettings = projectNodeSettings;
    }

    /**
     * 实例子集
     */
    public static class ProjectNodeSettingBo{
        /**
         * 节点id
         */
        @ApiModelProperty(value = "节点主键")
        private Long projectNodeSettingId;
        /**
         * 节点名称
         */
        @ApiModelProperty(value = "节点名称")
        private String nodeName;
        /**
         * 节点等级 0场景 1模块 2质检项
         */
        @ApiModelProperty(value = "节点等级 0场景 1模块 2质检项")
        private Integer nodeLevel;
        /**
         * 子集
         */
        @ApiModelProperty(value = "节点子集")
        private List<ProjectTreeVo.ProjectNodeSettingBo> children;

        public Long getProjectNodeSettingId() {
            return projectNodeSettingId;
        }

        public void setProjectNodeSettingId(Long projectNodeSettingId) {
            this.projectNodeSettingId = projectNodeSettingId;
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

        public List<ProjectNodeSettingBo> getChildren() {
            return children;
        }

        public void setChildren(List<ProjectNodeSettingBo> children) {
            this.children = children;
        }
    }
}
