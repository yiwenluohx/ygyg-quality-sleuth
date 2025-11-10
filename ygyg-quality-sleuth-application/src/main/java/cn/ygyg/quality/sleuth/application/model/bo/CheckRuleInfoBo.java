package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectNode1Setting;

import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/5 16:42
 * @menu
 */
public class CheckRuleInfoBo implements Serializable {

    /**
     * 实例节点id
     */
    private Long projectNodeSettingId;
    /**
     * 节点名称
     */
    private String nodeName;
    /**
     * 节点类型 -1 - 未知 0 - 成品 1 - 半成品
     */
    private Integer checkNodeType;
    /**
     * 监测/检测对象 (0, "单品"), BATCH(1, "批次"), RAW_MATERIAL(2, "原材料"),
     */
    private Integer nodeScope;
    /**
     * 质控规则详情
     */
    private ProjectNode1Setting projectNode1Setting;

    /**
     * 全部质控项
     */
    private List<CheckItemInfo> checkItemInfoList;

    /**
     * 可选质控项
     */
    private List<CheckItemInfo> selectCheckItemInfoList;

    /**
     * Gets the value of nodeScope
     *
     * @return the value of nodeScope
     */
    public Integer getNodeScope() {
        return nodeScope;
    }

    /**
     * Sets the nodeScope
     * <p>You can use getNodeScope() to get the value of nodeScope</p>
     *
     * @param nodeScope nodeScope
     */
    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    /**
     * Gets the value of nodeName
     *
     * @return the value of nodeName
     */
    public String getNodeName() {
        return nodeName;
    }

    /**
     * Sets the nodeName
     * <p>You can use getNodeName() to get the value of nodeName</p>
     *
     * @param nodeName nodeName
     */
    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    /**
     * Gets the value of selectCheckItemInfoList
     *
     * @return the value of selectCheckItemInfoList
     */
    public List<CheckItemInfo> getSelectCheckItemInfoList() {
        return selectCheckItemInfoList;
    }

    /**
     * Sets the selectCheckItemInfoList
     * <p>You can use getSelectCheckItemInfoList() to get the value of selectCheckItemInfoList</p>
     *
     * @param selectCheckItemInfoList selectCheckItemInfoList
     */
    public void setSelectCheckItemInfoList(List<CheckItemInfo> selectCheckItemInfoList) {
        this.selectCheckItemInfoList = selectCheckItemInfoList;
    }

    /**
     * Gets the value of projectNodeSettingId
     *
     * @return the value of projectNodeSettingId
     */
    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    /**
     * Sets the projectNodeSettingId
     * <p>You can use getProjectNodeSettingId() to get the value of projectNodeSettingId</p>
     *
     * @param projectNodeSettingId projectNodeSettingId
     */
    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    /**
     * Gets the value of projectNode1Setting
     *
     * @return the value of projectNode1Setting
     */
    public ProjectNode1Setting getProjectNode1Setting() {
        return projectNode1Setting;
    }

    /**
     * Sets the projectNode1Setting
     * <p>You can use getProjectNode1Setting() to get the value of projectNode1Setting</p>
     *
     * @param projectNode1Setting projectNode1Setting
     */
    public void setProjectNode1Setting(ProjectNode1Setting projectNode1Setting) {
        this.projectNode1Setting = projectNode1Setting;
    }

    /**
     * Gets the value of checkItemInfoList
     *
     * @return the value of checkItemInfoList
     */
    public List<CheckItemInfo> getCheckItemInfoList() {
        return checkItemInfoList;
    }

    /**
     * Sets the checkItemInfoList
     * <p>You can use getCheckItemInfoList() to get the value of checkItemInfoList</p>
     *
     * @param checkItemInfoList checkItemInfoList
     */
    public void setCheckItemInfoList(List<CheckItemInfo> checkItemInfoList) {
        this.checkItemInfoList = checkItemInfoList;
    }

    /**
     * Gets the value of checkNodeType. *
     *
     * @return the value of checkNodeType
     */
    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    /**
     * Sets the checkNodeType.
     *
     * <p>You can use getCheckNodeType() to get the value of checkNodeType</p>
     *
     * @param checkNodeType checkNodeType
     */
    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }

    public static class CheckItemInfo {

        /**
         * 模版节点主键ID
         */
        private Long projectNodeSettingId;
        /**
         * 质控项id
         */
        private Long planNodeId;

        /**
         * 质控项名称
         */
        private String nodeName;

        /**
         * Gets the value of projectNodeSettingId
         *
         * @return the value of projectNodeSettingId
         */
        public Long getProjectNodeSettingId() {
            return projectNodeSettingId;
        }

        /**
         * Sets the projectNodeSettingId
         * <p>You can use getProjectNodeSettingId() to get the value of projectNodeSettingId</p>
         *
         * @param projectNodeSettingId projectNodeSettingId
         */
        public void setProjectNodeSettingId(Long projectNodeSettingId) {
            this.projectNodeSettingId = projectNodeSettingId;
        }

        /**
         * Gets the value of planNodeId
         *
         * @return the value of planNodeId
         */
        public Long getPlanNodeId() {
            return planNodeId;
        }

        /**
         * Sets the planNodeId
         * <p>You can use getPlanNodeId() to get the value of planNodeId</p>
         *
         * @param planNodeId planNodeId
         */
        public void setPlanNodeId(Long planNodeId) {
            this.planNodeId = planNodeId;
        }

        /**
         * Gets the value of nodeName
         *
         * @return the value of nodeName
         */
        public String getNodeName() {
            return nodeName;
        }

        /**
         * Sets the nodeName
         * <p>You can use getNodeName() to get the value of nodeName</p>
         *
         * @param nodeName nodeName
         */
        public void setNodeName(String nodeName) {
            this.nodeName = nodeName;
        }
    }

}
