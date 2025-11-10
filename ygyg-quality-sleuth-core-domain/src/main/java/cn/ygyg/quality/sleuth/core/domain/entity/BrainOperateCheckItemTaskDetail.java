package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * brain_operate_check_item_task_detail - BrainOperateCheckItemTaskDetail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
@Table(name = "brain_operate_check_item_task_detail")
public class BrainOperateCheckItemTaskDetail extends BasePo {

    public static final String TABLE_ALIAS = "BrainOperateCheckItemTaskDetail";

    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    @Id
    @Column(name = "operate_item_task_detail_id")
    private Long operateItemTaskDetailId;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    @Column(name = "operate_item_task_id")
    private Long operateItemTaskId;
    /**
     * 规则ID
     * Code generator automatic generation
     */
    @Column(name = "project_item_rule_id")
    private Long projectItemRuleId;
    /**
     * 项规则条件名称
     * Code generator automatic generation
     */
    @Column(name = "item_rule_name")
    private String itemRuleName;
    /**
     * 实测值唯一ID
     * Code generator automatic generation
     */
    @Column(name = "data_uuid")
    private String dataUuid;
    /**
     * 消息报文唯一Id
     * Code generator automatic generation
     */
    @Column(name = "message_uuid")
    private String messageUuid;
    /**
     * 执行表达式
     * Code generator automatic generation
     */
    @Column(name = "execute_express")
    private String executeExpress;
    /**
     * 数据来源
     * Code generator automatic generation
     */
    @Column(name = "detect_source_type")
    private String detectSourceType;
    /**
     * 规则条件
     * Code generator automatic generation
     */
    @Column(name = "item_rule_condition")
    private String itemRuleCondition;
    /**
     * 规则配置
     * Code generator automatic generation
     */
    @Column(name = "rule_config")
    private String ruleConfig;
    /**
     * 实测值
     * Code generator automatic generation
     */
    @Column(name = "actual_value")
    private String actualValue;
    /**
     * 计划值
     * Code generator automatic generation
     */
    @Column(name = "plan_value")
    private String planValue;
    /**
     * 业务编码(实测qCode)
     * Code generator automatic generation
     */
    @Column(name = "biz_code")
    private String bizCode;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    @Column(name = "iot_check_time")
    private Date iotCheckTime;
    /**
     * IP地址
     * Code generator automatic generation
     */
    @Column(name = "ip_address")
    private String ipAddress;
    /**
     * MAC编码
     * Code generator automatic generation
     */
    @Column(name = "mac_code")
    private String macCode;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    @Column(name = "result_code")
    private Integer resultCode;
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
     * Gets the value of operateItemTaskDetailId.
     *
     * @return the value of operateItemTaskDetailId.
     */
    public Long getOperateItemTaskDetailId() {
        return operateItemTaskDetailId;
    }

    /**
     * Sets the value of operateItemTaskDetailId.
     *
     * @param operateItemTaskDetailId operateItemTaskDetailId
     */
    public void setOperateItemTaskDetailId(Long operateItemTaskDetailId) {
        this.operateItemTaskDetailId = operateItemTaskDetailId;
    }

    /**
     * Gets the value of operateItemTaskId.
     *
     * @return the value of operateItemTaskId.
     */
    public Long getOperateItemTaskId() {
        return operateItemTaskId;
    }

    /**
     * Sets the value of operateItemTaskId.
     *
     * @param operateItemTaskId operateItemTaskId
     */
    public void setOperateItemTaskId(Long operateItemTaskId) {
        this.operateItemTaskId = operateItemTaskId;
    }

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
     * Gets the value of dataUuid.
     *
     * @return the value of dataUuid.
     */
    public String getDataUuid() {
        return dataUuid;
    }

    /**
     * Sets the value of dataUuid.
     *
     * @param dataUuid dataUuid
     */
    public void setDataUuid(String dataUuid) {
        this.dataUuid = dataUuid;
    }

    /**
     * Gets the value of messageUuid.
     *
     * @return the value of messageUuid.
     */
    public String getMessageUuid() {
        return messageUuid;
    }

    /**
     * Sets the value of messageUuid.
     *
     * @param messageUuid messageUuid
     */
    public void setMessageUuid(String messageUuid) {
        this.messageUuid = messageUuid;
    }

    /**
     * Gets the value of executeExpress.
     *
     * @return the value of executeExpress.
     */
    public String getExecuteExpress() {
        return executeExpress;
    }

    /**
     * Sets the value of executeExpress.
     *
     * @param executeExpress executeExpress
     */
    public void setExecuteExpress(String executeExpress) {
        this.executeExpress = executeExpress;
    }

    /**
     * Gets the value of detectSourceType.
     *
     * @return the value of detectSourceType.
     */
    public String getDetectSourceType() {
        return detectSourceType;
    }

    /**
     * Sets the value of detectSourceType.
     *
     * @param detectSourceType detectSourceType
     */
    public void setDetectSourceType(String detectSourceType) {
        this.detectSourceType = detectSourceType;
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
     * Gets the value of actualValue.
     *
     * @return the value of actualValue.
     */
    public String getActualValue() {
        return actualValue;
    }

    /**
     * Sets the value of actualValue.
     *
     * @param actualValue actualValue
     */
    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    /**
     * Gets the value of planValue.
     *
     * @return the value of planValue.
     */
    public String getPlanValue() {
        return planValue;
    }

    /**
     * Sets the value of planValue.
     *
     * @param planValue planValue
     */
    public void setPlanValue(String planValue) {
        this.planValue = planValue;
    }

    /**
     * Gets the value of bizCode.
     *
     * @return the value of bizCode.
     */
    public String getBizCode() {
        return bizCode;
    }

    /**
     * Sets the value of bizCode.
     *
     * @param bizCode bizCode
     */
    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    /**
     * Gets the value of iotCheckTime.
     *
     * @return the value of iotCheckTime.
     */
    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    /**
     * Sets the value of iotCheckTime.
     *
     * @param iotCheckTime iotCheckTime
     */
    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    /**
     * Gets the value of ipAddress.
     *
     * @return the value of ipAddress.
     */
    public String getIpAddress() {
        return ipAddress;
    }

    /**
     * Sets the value of ipAddress.
     *
     * @param ipAddress ipAddress
     */
    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    /**
     * Gets the value of macCode.
     *
     * @return the value of macCode.
     */
    public String getMacCode() {
        return macCode;
    }

    /**
     * Sets the value of macCode.
     *
     * @param macCode macCode
     */
    public void setMacCode(String macCode) {
        this.macCode = macCode;
    }

    /**
     * Gets the value of resultCode.
     *
     * @return the value of resultCode.
     */
    public Integer getResultCode() {
        return resultCode;
    }

    /**
     * Sets the value of resultCode.
     *
     * @param resultCode resultCode
     */
    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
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