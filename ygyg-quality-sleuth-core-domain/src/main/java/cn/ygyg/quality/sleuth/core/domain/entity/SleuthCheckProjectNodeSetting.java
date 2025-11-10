package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project_node_setting - SleuthCheckProjectNodeSetting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2023/03/14 15:32
 */
@Table(name = "sleuth_check_project_node_setting")
public class SleuthCheckProjectNodeSetting extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckProjectNodeSetting";

    /**
     * 模版节点主键ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "project_node_setting_id")
    private Long projectNodeSettingId;
    /**
     * 实例主键
     * Code generator automatic generation
     */
    @Column(name = "project_id")
    private Long projectId;
    /**
     * 方案ID
     * Code generator automatic generation
     */
    @Column(name = "plan_id")
    private Long planId;
    /**
     * 方案节点主键ID
     * Code generator automatic generation
     */
    @Column(name = "plan_node_id")
    private Long planNodeId;
    /**
     * 方案节点配置ID
     * Code generator automatic generation
     */
    @Column(name = "plan_node_setting_id")
    private Long planNodeSettingId;
    /**
     * 节点等级 0场景 1模块 2质检项
     * Code generator automatic generation
     */
    @Column(name = "node_level")
    private Integer nodeLevel;
    /**
     * 节点类型 -1未知 0成品 1半成品
     * Code generator automatic generation
     */
    @Column(name = "check_node_type")
    private Integer checkNodeType;
    /**
     * 节点类型 0实时监控 1实验监控
     * Code generator automatic generation
     */
    @Column(name = "node_type")
    private Integer nodeType;
    /**
     * 父级节点id
     * Code generator automatic generation
     */
    @Column(name = "parent_node_id")
    private Long parentNodeId;
    /**
     * 排序编号
     * Code generator automatic generation
     */
    @Column(name = "sort_no")
    private Integer sortNo;
    /**
     * 节点范围 0单品 1批次
     * Code generator automatic generation
     */
    @Column(name = "node_scope")
    private Integer nodeScope;
    /**
     * 节点名称
     * Code generator automatic generation
     */
    @Column(name = "node_name")
    private String nodeName;
    /**
     * 规则配置json
     * Code generator automatic generation
     */
    @Column(name = "rule_config")
    private String ruleConfig;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
    /**
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;
    /**
     * 创建人用户ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_user_id")
    private Long createByUserId;
    /**
     * 创建人企业ID
     * Code generator automatic generation
     */
    @Column(name = "create_by_enterprise_id")
    private Long createByEnterpriseId;
    /**
     * 更新人用户ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_user_id")
    private Long updateByUserId;
    /**
     * 更新人企业ID
     * Code generator automatic generation
     */
    @Column(name = "update_by_enterprise_id")
    private Long updateByEnterpriseId;

    /**
     * Gets the value of projectNodeSettingId.
     *
     * @return the value of projectNodeSettingId.
     */
    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    /**
     * Sets the value of projectNodeSettingId.
     *
     * @param projectNodeSettingId projectNodeSettingId
     */
    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    /**
     * Gets the value of projectId.
     *
     * @return the value of projectId.
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the value of projectId.
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of planId.
     *
     * @return the value of planId.
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the value of planId.
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    /**
     * Gets the value of planNodeId.
     *
     * @return the value of planNodeId.
     */
    public Long getPlanNodeId() {
        return planNodeId;
    }

    /**
     * Sets the value of planNodeId.
     *
     * @param planNodeId planNodeId
     */
    public void setPlanNodeId(Long planNodeId) {
        this.planNodeId = planNodeId;
    }

    /**
     * Gets the value of planNodeSettingId.
     *
     * @return the value of planNodeSettingId.
     */
    public Long getPlanNodeSettingId() {
        return planNodeSettingId;
    }

    /**
     * Sets the value of planNodeSettingId.
     *
     * @param planNodeSettingId planNodeSettingId
     */
    public void setPlanNodeSettingId(Long planNodeSettingId) {
        this.planNodeSettingId = planNodeSettingId;
    }

    /**
     * Gets the value of nodeLevel.
     *
     * @return the value of nodeLevel.
     */
    public Integer getNodeLevel() {
        return nodeLevel;
    }

    /**
     * Sets the value of nodeLevel.
     *
     * @param nodeLevel nodeLevel
     */
    public void setNodeLevel(Integer nodeLevel) {
        this.nodeLevel = nodeLevel;
    }

    /**
     * Gets the value of checkNodeType.
     *
     * @return the value of checkNodeType.
     */
    public Integer getCheckNodeType() {
        return checkNodeType;
    }

    /**
     * Sets the value of checkNodeType.
     *
     * @param checkNodeType checkNodeType
     */
    public void setCheckNodeType(Integer checkNodeType) {
        this.checkNodeType = checkNodeType;
    }

    /**
     * Gets the value of nodeType.
     *
     * @return the value of nodeType.
     */
    public Integer getNodeType() {
        return nodeType;
    }

    /**
     * Sets the value of nodeType.
     *
     * @param nodeType nodeType
     */
    public void setNodeType(Integer nodeType) {
        this.nodeType = nodeType;
    }

    /**
     * Gets the value of parentNodeId.
     *
     * @return the value of parentNodeId.
     */
    public Long getParentNodeId() {
        return parentNodeId;
    }

    /**
     * Sets the value of parentNodeId.
     *
     * @param parentNodeId parentNodeId
     */
    public void setParentNodeId(Long parentNodeId) {
        this.parentNodeId = parentNodeId;
    }

    /**
     * Gets the value of sortNo.
     *
     * @return the value of sortNo.
     */
    public Integer getSortNo() {
        return sortNo;
    }

    /**
     * Sets the value of sortNo.
     *
     * @param sortNo sortNo
     */
    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    /**
     * Gets the value of nodeScope.
     *
     * @return the value of nodeScope.
     */
    public Integer getNodeScope() {
        return nodeScope;
    }

    /**
     * Sets the value of nodeScope.
     *
     * @param nodeScope nodeScope
     */
    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }

    /**
     * Gets the value of nodeName.
     *
     * @return the value of nodeName.
     */
    public String getNodeName() {
        return nodeName;
    }

    /**
     * Sets the value of nodeName.
     *
     * @param nodeName nodeName
     */
    public void setNodeName(String nodeName) {
        this.nodeName = nodeName;
    }

    /**
     * Gets the value of ruleConfig.
     *
     * @return the value of ruleConfig.
     */
    public String getRuleConfig() {
        return ruleConfig;
    }

    /**
     * Sets the value of ruleConfig.
     *
     * @param ruleConfig ruleConfig
     */
    public void setRuleConfig(String ruleConfig) {
        this.ruleConfig = ruleConfig;
    }

    /**
     * Gets the value of deleteFlag.
     *
     * @return the value of deleteFlag.
     */
    public Integer getDeleteFlag() {
        return deleteFlag;
    }

    /**
     * Sets the value of deleteFlag.
     *
     * @param deleteFlag deleteFlag
     */
    public void setDeleteFlag(Integer deleteFlag) {
        this.deleteFlag = deleteFlag;
    }

    /**
     * Gets the value of createTime.
     *
     * @return the value of createTime.
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the value of createTime.
     *
     * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    /**
     * Gets the value of updateTime.
     *
     * @return the value of updateTime.
     */
    public Date getUpdateTime() {
        return updateTime;
    }

    /**
     * Sets the value of updateTime.
     *
     * @param updateTime updateTime
     */
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }

    /**
     * Gets the value of createByUserId.
     *
     * @return the value of createByUserId.
     */
    public Long getCreateByUserId() {
        return createByUserId;
    }

    /**
     * Sets the value of createByUserId.
     *
     * @param createByUserId createByUserId
     */
    public void setCreateByUserId(Long createByUserId) {
        this.createByUserId = createByUserId;
    }

    /**
     * Gets the value of createByEnterpriseId.
     *
     * @return the value of createByEnterpriseId.
     */
    public Long getCreateByEnterpriseId() {
        return createByEnterpriseId;
    }

    /**
     * Sets the value of createByEnterpriseId.
     *
     * @param createByEnterpriseId createByEnterpriseId
     */
    public void setCreateByEnterpriseId(Long createByEnterpriseId) {
        this.createByEnterpriseId = createByEnterpriseId;
    }

    /**
     * Gets the value of updateByUserId.
     *
     * @return the value of updateByUserId.
     */
    public Long getUpdateByUserId() {
        return updateByUserId;
    }

    /**
     * Sets the value of updateByUserId.
     *
     * @param updateByUserId updateByUserId
     */
    public void setUpdateByUserId(Long updateByUserId) {
        this.updateByUserId = updateByUserId;
    }

    /**
     * Gets the value of updateByEnterpriseId.
     *
     * @return the value of updateByEnterpriseId.
     */
    public Long getUpdateByEnterpriseId() {
        return updateByEnterpriseId;
    }

    /**
     * Sets the value of updateByEnterpriseId.
     *
     * @param updateByEnterpriseId updateByEnterpriseId
     */
    public void setUpdateByEnterpriseId(Long updateByEnterpriseId) {
        this.updateByEnterpriseId = updateByEnterpriseId;
    }


    /**
     * Code generator automatic generation
     */
	@Override
    public String toString()
    {
        return JSON.toJSONString(this);
    }

    /**
     * Code generator automatic generation
     */
    @Override
    public String toLog() {
        return JSON.toJSONString(this);
    }
}