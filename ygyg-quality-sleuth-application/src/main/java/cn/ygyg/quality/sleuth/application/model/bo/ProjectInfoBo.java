package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/4 10:45
 * @menu
 */
public class ProjectInfoBo implements Serializable {

    /**
     * 实例主键
     */
    private Long projectId;
    /**
     * 唯一类目编码
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 状态 0-待生效, 1-已通过, 2-已失效
     */
    private Integer state;
    /**
     * 方案唯一code
     */
    private String planUniqueCode;
    /**
     * 方案ID
     */
    private Long planId;
    /**
     * 方案名称
     */
    private String planName;
    /**
     * 方案版本
     */
    private Integer planVersion;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 实施方 0 - 供应商
     */
    private Integer achieveParty;
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 企业名称
     */
    private String enterpriseName;
    /**
     * 版本号
     */
    private Integer dataVersion;
    /**
     * 授权状态 0未授权 1已授权
     */
    private Integer authStatus;
    /**
     * 质控规则
     */
    private List<CheckConfigInfo> checkConfigInfoList;
    /**
     * 物联信息
     */
    private List<IotInfo> iotInfoList;
    /**
     * 版本信息
     */
    private List<ProjectVersionInfo> projectVersionInfoList;

    public Integer getAuthStatus() {
        return authStatus;
    }

    public void setAuthStatus(Integer authStatus) {
        this.authStatus = authStatus;
    }

    /**
     * Gets the value of projectVersionInfoList
     *
     * @return the value of projectVersionInfoList
     */
    public List<ProjectVersionInfo> getProjectVersionInfoList() {
        return projectVersionInfoList;
    }

    /**
     * Sets the projectVersionInfoList
     * <p>You can use getProjectVersionInfoList() to get the value of projectVersionInfoList</p>
     *
     * @param projectVersionInfoList projectVersionInfoList
     */
    public void setProjectVersionInfoList(List<ProjectVersionInfo> projectVersionInfoList) {
        this.projectVersionInfoList = projectVersionInfoList;
    }

    /**
     * Gets the value of planVersion
     *
     * @return the value of planVersion
     */
    public Integer getPlanVersion() {
        return planVersion;
    }

    /**
     * Sets the planVersion
     * <p>You can use getPlanVersion() to get the value of planVersion</p>
     *
     * @param planVersion planVersion
     */
    public void setPlanVersion(Integer planVersion) {
        this.planVersion = planVersion;
    }

    /**
     * Gets the value of planName
     *
     * @return the value of planName
     */
    public String getPlanName() {
        return planName;
    }

    /**
     * Sets the planName
     * <p>You can use getPlanName() to get the value of planName</p>
     *
     * @param planName planName
     */
    public void setPlanName(String planName) {
        this.planName = planName;
    }

    /**
     * Gets the value of state
     *
     * @return the value of state
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the state
     * <p>You can use getState() to get the value of state</p>
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }

    /**
     * Gets the value of categoryName
     *
     * @return the value of categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Sets the categoryName
     * <p>You can use getCategoryName() to get the value of categoryName</p>
     *
     * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * Gets the value of iotInfoList
     *
     * @return the value of iotInfoList
     */
    public List<IotInfo> getIotInfoList() {
        return iotInfoList;
    }

    /**
     * Sets the iotInfoList
     * <p>You can use getIotInfoList() to get the value of iotInfoList</p>
     *
     * @param iotInfoList iotInfoList
     */
    public void setIotInfoList(List<IotInfo> iotInfoList) {
        this.iotInfoList = iotInfoList;
    }

    /**
     * Gets the value of checkConfigInfoList
     *
     * @return the value of checkConfigInfoList
     */
    public List<CheckConfigInfo> getCheckConfigInfoList() {
        return checkConfigInfoList;
    }

    /**
     * Sets the checkConfigInfoList
     * <p>You can use getCheckConfigInfoList() to get the value of checkConfigInfoList</p>
     *
     * @param checkConfigInfoList checkConfigInfoList
     */
    public void setCheckConfigInfoList(List<CheckConfigInfo> checkConfigInfoList) {
        this.checkConfigInfoList = checkConfigInfoList;
    }

    /**
     * Gets the value of projectId
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId
     * <p>You can use getProjectId() to get the value of projectId</p>
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of categoryUniqueCode
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of planUniqueCode
     *
     * @return the value of planUniqueCode
     */
    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    /**
     * Sets the planUniqueCode
     * <p>You can use getPlanUniqueCode() to get the value of planUniqueCode</p>
     *
     * @param planUniqueCode planUniqueCode
     */
    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    /**
     * Gets the value of planId
     *
     * @return the value of planId
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the planId
     * <p>You can use getPlanId() to get the value of planId</p>
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    /**
     * Gets the value of projectName
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName
     * <p>You can use getProjectName() to get the value of projectName</p>
     *
     * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of enterpriseId
     *
     * @return the value of enterpriseId
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the enterpriseId
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p>
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of dataVersion
     *
     * @return the value of dataVersion
     */
    public Integer getDataVersion() {
        return dataVersion;
    }

    /**
     * Sets the dataVersion
     * <p>You can use getDataVersion() to get the value of dataVersion</p>
     *
     * @param dataVersion dataVersion
     */
    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    /**
     * Gets the value of achieveParty. *
     *
     * @return the value of achieveParty
     */
    public Integer getAchieveParty() {
        return achieveParty;
    }

    /**
     * Sets the achieveParty.
     *
     * <p>You can use getAchieveParty() to get the value of achieveParty</p>
     *
     * @param achieveParty achieveParty
     */
    public void setAchieveParty(Integer achieveParty) {
        this.achieveParty = achieveParty;
    }

    /**
     * Gets the value of enterpriseName. *
     *
     * @return the value of enterpriseName
     */
    public String getEnterpriseName() {
        return enterpriseName;
    }

    /**
     * Sets the enterpriseName.
     *
     * <p>You can use getEnterpriseName() to get the value of enterpriseName</p>
     *
     * @param enterpriseName enterpriseName
     */
    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public static class CheckConfigInfo {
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
         * 节点类型 0实时监控 1实验监控
         */
        private Integer nodeType;
        /**
         * 节点等级 0场景 1模块 2质检项
         */
        private Integer nodeLevel;
        /**
         * 是否配置 0否1是
         */
        private String ruleConfig;
        /**
         * 排序编号
         */
        private Integer sortNo;

        private int required;

        private int selected;
        /**
         * 实施方 0供应商 1采购商
         */
        private Integer achieveParty;
        /**
         * 子集
         */
        private List<CheckConfigInfo> children = new ArrayList<>();

        public Integer getAchieveParty() {
            return achieveParty;
        }

        public void setAchieveParty(Integer achieveParty) {
            this.achieveParty = achieveParty;
        }

        /**
         * Gets the value of sortNo
         *
         * @return the value of sortNo
         */
        public Integer getSortNo() {
            return sortNo;
        }

        /**
         * Sets the sortNo
         * <p>You can use getSortNo() to get the value of sortNo</p>
         *
         * @param sortNo sortNo
         */
        public void setSortNo(Integer sortNo) {
            this.sortNo = sortNo;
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
         * Gets the value of children
         *
         * @return the value of children
         */
        public List<CheckConfigInfo> getChildren() {
            return children;
        }

        /**
         * Sets the children
         * <p>You can use getChildren() to get the value of children</p>
         *
         * @param children children
         */
        public void setChildren(List<CheckConfigInfo> children) {
            this.children = children;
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
         * Gets the value of nodeType
         *
         * @return the value of nodeType
         */
        public Integer getNodeType() {
            return nodeType;
        }

        /**
         * Sets the nodeType
         * <p>You can use getNodeType() to get the value of nodeType</p>
         *
         * @param nodeType nodeType
         */
        public void setNodeType(Integer nodeType) {
            this.nodeType = nodeType;
        }

        /**
         * Gets the value of nodeLevel
         *
         * @return the value of nodeLevel
         */
        public Integer getNodeLevel() {
            return nodeLevel;
        }

        /**
         * Sets the nodeLevel
         * <p>You can use getNodeLevel() to get the value of nodeLevel</p>
         *
         * @param nodeLevel nodeLevel
         */
        public void setNodeLevel(Integer nodeLevel) {
            this.nodeLevel = nodeLevel;
        }

        /**
         * Gets the value of ruleConfig
         *
         * @return the value of ruleConfig
         */
        public String getRuleConfig() {
            return ruleConfig;
        }

        /**
         * Sets the ruleConfig
         * <p>You can use getRuleConfig() to get the value of ruleConfig</p>
         *
         * @param ruleConfig ruleConfig
         */
        public void setRuleConfig(String ruleConfig) {
            this.ruleConfig = ruleConfig;
        }

        public int getRequired() {
            return required;
        }

        public void setRequired(int required) {
            this.required = required;
        }

        public int getSelected() {
            return selected;
        }

        public void setSelected(int selected) {
            this.selected = selected;
        }
    }

    public static class IotInfo {
        /**
         * 节点id
         */
        private Long iotNodeId;
        /**
         * 场景id
         */
        private Long planNodeId;
        /**
         * 节点名称
         */
        private String iotNodeName;
        /**
         * 节点等级 0场景 1设备 2质检项
         */
        private Integer iotNodeLevel;
        /**
         * 业务主键ID,level1是设备ID,level2实测值Code
         */
        private String bizCode;
        /**
         * 业务描述,level1是设备,level2实测值
         */
        private String bizName;
        /**
         * 排序编号
         */
        private Integer sortNo;
        /**
         * 子集
         */
        private List<IotInfo> children = new ArrayList<>();

        /**
         * Gets the value of sortNo
         *
         * @return the value of sortNo
         */
        public Integer getSortNo() {
            return sortNo;
        }

        /**
         * Sets the sortNo
         * <p>You can use getSortNo() to get the value of sortNo</p>
         *
         * @param sortNo sortNo
         */
        public void setSortNo(Integer sortNo) {
            this.sortNo = sortNo;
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
         * Gets the value of iotNodeId
         *
         * @return the value of iotNodeId
         */
        public Long getIotNodeId() {
            return iotNodeId;
        }

        /**
         * Sets the iotNodeId
         * <p>You can use getIotNodeId() to get the value of iotNodeId</p>
         *
         * @param iotNodeId iotNodeId
         */
        public void setIotNodeId(Long iotNodeId) {
            this.iotNodeId = iotNodeId;
        }

        /**
         * Gets the value of iotNodeName
         *
         * @return the value of iotNodeName
         */
        public String getIotNodeName() {
            return iotNodeName;
        }

        /**
         * Sets the iotNodeName
         * <p>You can use getIotNodeName() to get the value of iotNodeName</p>
         *
         * @param iotNodeName iotNodeName
         */
        public void setIotNodeName(String iotNodeName) {
            this.iotNodeName = iotNodeName;
        }

        /**
         * Gets the value of iotNodeLevel
         *
         * @return the value of iotNodeLevel
         */
        public Integer getIotNodeLevel() {
            return iotNodeLevel;
        }

        /**
         * Sets the iotNodeLevel
         * <p>You can use getIotNodeLevel() to get the value of iotNodeLevel</p>
         *
         * @param iotNodeLevel iotNodeLevel
         */
        public void setIotNodeLevel(Integer iotNodeLevel) {
            this.iotNodeLevel = iotNodeLevel;
        }

        /**
         * Gets the value of bizCode
         *
         * @return the value of bizCode
         */
        public String getBizCode() {
            return bizCode;
        }

        /**
         * Sets the bizCode
         * <p>You can use getBizCode() to get the value of bizCode</p>
         *
         * @param bizCode bizCode
         */
        public void setBizCode(String bizCode) {
            this.bizCode = bizCode;
        }

        /**
         * Gets the value of bizName
         *
         * @return the value of bizName
         */
        public String getBizName() {
            return bizName;
        }

        /**
         * Sets the bizName
         * <p>You can use getBizName() to get the value of bizName</p>
         *
         * @param bizName bizName
         */
        public void setBizName(String bizName) {
            this.bizName = bizName;
        }

        /**
         * Gets the value of children
         *
         * @return the value of children
         */
        public List<IotInfo> getChildren() {
            return children;
        }

        /**
         * Sets the children
         * <p>You can use getChildren() to get the value of children</p>
         *
         * @param children children
         */
        public void setChildren(List<IotInfo> children) {
            this.children = children;
        }
    }

    public static class ProjectVersionInfo implements Serializable {
        /**
         * 实例id
         */
        private Long projectId;
        /**
         * 版本
         */
        private Integer dataVersion;

        /**
         * 实例状态 方案状态 0-待生效, 1-已通过, 2-已失效'
         */
        private Integer state;

        /**
         * 是否最新 0否1是
         */
        private Integer latestFlag;

        /**
         * Gets the value of projectId
         *
         * @return the value of projectId
         */
        public Long getProjectId() {
            return projectId;
        }

        /**
         * Sets the projectId
         * <p>You can use getProjectId() to get the value of projectId</p>
         *
         * @param projectId projectId
         */
        public void setProjectId(Long projectId) {
            this.projectId = projectId;
        }

        /**
         * Gets the value of dataVersion
         *
         * @return the value of dataVersion
         */
        public Integer getDataVersion() {
            return dataVersion;
        }

        /**
         * Sets the dataVersion
         * <p>You can use getDataVersion() to get the value of dataVersion</p>
         *
         * @param dataVersion dataVersion
         */
        public void setDataVersion(Integer dataVersion) {
            this.dataVersion = dataVersion;
        }

        /**
         * Gets the value of state
         *
         * @return the value of state
         */
        public Integer getState() {
            return state;
        }

        /**
         * Sets the state
         * <p>You can use getState() to get the value of state</p>
         *
         * @param state state
         */
        public void setState(Integer state) {
            this.state = state;
        }

        /**
         * Gets the value of latestFlag
         *
         * @return the value of latestFlag
         */
        public Integer getLatestFlag() {
            return latestFlag;
        }

        /**
         * Sets the latestFlag
         * <p>You can use getLatestFlag() to get the value of latestFlag</p>
         *
         * @param latestFlag latestFlag
         */
        public void setLatestFlag(Integer latestFlag) {
            this.latestFlag = latestFlag;
        }


    }

}
