package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * sleuth_check_project_item_rule - SleuthCheckProjectItemRule
 *
 * @author songdi
 * @version 1.0.0
 * @date 2023/03/14 15:32
 */
@Table(name = "sleuth_check_project_item_rule")
public class SleuthCheckProjectItemRule extends BasePo {

    public static final String TABLE_ALIAS = "SleuthCheckProjectItemRule";

    /**
     * 规则ID
     * Code generator automatic generation
     */
    @Id
    @Column(name = "project_item_rule_id")
    private Long projectItemRuleId;
    /**
     * 实例code
     * Code generator automatic generation
     */
    @Column(name = "project_unique_code")
    private String projectUniqueCode;
    /**
     * 实例主键
     * Code generator automatic generation
     */
    @Column(name = "project_id")
    private Long projectId;
    /**
     * 实例节点主键ID
     * Code generator automatic generation
     */
    @Column(name = "project_node_setting_id")
    private Long projectNodeSettingId;
    /**
     * 类目Code
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "enterprise_id")
    private Long enterpriseId;
    /**
     * 节点类型 0实时监控 1实验监控
     * Code generator automatic generation
     */
    @Column(name = "node_type")
    private Integer nodeType;
    /**
     * 节点类型 -1未知 0成品 1半成品
     * Code generator automatic generation
     */
    @Column(name = "check_node_type")
    private Integer checkNodeType;
    /**
     * 节点范围 0单品 1批次
     * Code generator automatic generation
     */
    @Column(name = "node_scope")
    private Integer nodeScope;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @Column(name = "item_name")
    private String itemName;
    /**
     * 父级节点名称
     * Code generator automatic generation
     */
    @Column(name = "parent_note_names")
    private String parentNoteNames;
    /**
     * 表达式
     * Code generator automatic generation
     */
    @Column(name = "rule_qlexpress")
    private String ruleQlexpress;
    /**
     * 规则配置
     * Code generator automatic generation
     */
    @Column(name = "rule_config")
    private String ruleConfig;
    /**
     * 项规则条件:SCvsBZ("实测对比标准"),JHvsBZ("计划对比标准"),SCvsJH("实测对比计划")
     * Code generator automatic generation
     */
    @Column(name = "item_rule_condition")
    private String itemRuleCondition;
    /**
     * 项规则条件名称
     * Code generator automatic generation
     */
    @Column(name = "item_rule_name")
    private String itemRuleName;
    /**
     *  0.1:通用区间,0.2:属性区间,1:定性,2,枚举,3:判定
     * Code generator automatic generation
     */
    @Column(name = "standard_type_code")
    private String standardTypeCode;
    /**
     * 0检测 1不检测
     * Code generator automatic generation
     */
    @Column(name = "selected_flag")
    private Integer selectedFlag;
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
     * Gets the value of projectItemRuleId.
     *
     * @return the value of projectItemRuleId.
     */
    public Long getProjectItemRuleId() {
        return projectItemRuleId;
    }

    /**
     * Sets the value of projectItemRuleId.
     *
     * @param projectItemRuleId projectItemRuleId
     */
    public void setProjectItemRuleId(Long projectItemRuleId) {
        this.projectItemRuleId = projectItemRuleId;
    }

    /**
     * Gets the value of projectUniqueCode.
     *
     * @return the value of projectUniqueCode.
     */
    public String getProjectUniqueCode() {
        return projectUniqueCode;
    }

    /**
     * Sets the value of projectUniqueCode.
     *
     * @param projectUniqueCode projectUniqueCode
     */
    public void setProjectUniqueCode(String projectUniqueCode) {
        this.projectUniqueCode = projectUniqueCode;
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
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode.
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the value of categoryUniqueCode.
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of enterpriseId.
     *
     * @return the value of enterpriseId.
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the value of enterpriseId.
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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
     * Gets the value of itemName.
     *
     * @return the value of itemName.
     */
    public String getItemName() {
        return itemName;
    }

    /**
     * Sets the value of itemName.
     *
     * @param itemName itemName
     */
    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    /**
     * Gets the value of parentNoteNames.
     *
     * @return the value of parentNoteNames.
     */
    public String getParentNoteNames() {
        return parentNoteNames;
    }

    /**
     * Sets the value of parentNoteNames.
     *
     * @param parentNoteNames parentNoteNames
     */
    public void setParentNoteNames(String parentNoteNames) {
        this.parentNoteNames = parentNoteNames;
    }

    /**
     * Gets the value of ruleQlexpress.
     *
     * @return the value of ruleQlexpress.
     */
    public String getRuleQlexpress() {
        return ruleQlexpress;
    }

    /**
     * Sets the value of ruleQlexpress.
     *
     * @param ruleQlexpress ruleQlexpress
     */
    public void setRuleQlexpress(String ruleQlexpress) {
        this.ruleQlexpress = ruleQlexpress;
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
     * Gets the value of itemRuleCondition.
     *
     * @return the value of itemRuleCondition.
     */
    public String getItemRuleCondition() {
        return itemRuleCondition;
    }

    /**
     * Sets the value of itemRuleCondition.
     *
     * @param itemRuleCondition itemRuleCondition
     */
    public void setItemRuleCondition(String itemRuleCondition) {
        this.itemRuleCondition = itemRuleCondition;
    }

    /**
     * Gets the value of itemRuleName.
     *
     * @return the value of itemRuleName.
     */
    public String getItemRuleName() {
        return itemRuleName;
    }

    /**
     * Sets the value of itemRuleName.
     *
     * @param itemRuleName itemRuleName
     */
    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

    /**
     * Gets the value of standardTypeCode.
     *
     * @return the value of standardTypeCode.
     */
    public String getStandardTypeCode() {
        return standardTypeCode;
    }

    /**
     * Sets the value of standardTypeCode.
     *
     * @param standardTypeCode standardTypeCode
     */
    public void setStandardTypeCode(String standardTypeCode) {
        this.standardTypeCode = standardTypeCode;
    }

    /**
     * Gets the value of selectedFlag.
     *
     * @return the value of selectedFlag.
     */
    public Integer getSelectedFlag() {
        return selectedFlag;
    }

    /**
     * Sets the value of selectedFlag.
     *
     * @param selectedFlag selectedFlag
     */
    public void setSelectedFlag(Integer selectedFlag) {
        this.selectedFlag = selectedFlag;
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