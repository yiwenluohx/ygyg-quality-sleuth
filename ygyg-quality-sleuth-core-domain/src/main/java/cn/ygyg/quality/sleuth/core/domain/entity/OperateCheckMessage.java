package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * operate_check_message - OperateCheckMessage
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 14:19
 */
@Table(name = "operate_check_message")
public class OperateCheckMessage extends BasePo {

    public static final String TABLE_ALIAS = "OperateCheckMessage";

    /**
     * 质检消息
     * Code generator automatic generation
     */
    @Id
    @Column(name = "check_message_id")
    private Long checkMessageId;
    /**
     * 唯一类目编码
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
     * 企业ID
     * Code generator automatic generation
     */
    @Column(name = "msg_enterprise_id")
    private Long msgEnterpriseId;
    /**
     * 消息唯一ID
     * Code generator automatic generation
     */
    @Column(name = "uuid")
    private String uuid;
    /**
     * 公司名称
     * Code generator automatic generation
     */
    @Column(name = "company_name")
    private String companyName;
    /**
     * key值
     * Code generator automatic generation
     */
    @Column(name = "check_key_value")
    private String checkKeyValue;
    /**
     * key值
     * Code generator automatic generation
     */
    @Column(name = "check_key_type")
    private String checkKeyType;
    /**
     * 0未执行 ,1成功 ,2失败,3没有配置实例或排产计划，4一个质检项没有生成成功，5没有查到批次信息
     * Code generator automatic generation
     */
    @Column(name = "success_flag")
    private Integer successFlag;
    /**
     * 执行补偿次数
     * Code generator automatic generation
     */
    @Column(name = "job_count")
    private Integer jobCount;
    /**
     * 报文信息
     * Code generator automatic generation
     */
    @Column(name = "message")
    private String message;
    /**
     * 错误信息
     * Code generator automatic generation
     */
    @Column(name = "error_msg")
    private String errorMsg;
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
     * Gets the value of checkMessageId.
     *
     * @return the value of checkMessageId.
     */
    public Long getCheckMessageId() {
        return checkMessageId;
    }

    /**
     * Sets the value of checkMessageId.
     *
     * @param checkMessageId checkMessageId
     */
    public void setCheckMessageId(Long checkMessageId) {
        this.checkMessageId = checkMessageId;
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
     * Gets the value of msgEnterpriseId.
     *
     * @return the value of msgEnterpriseId.
     */
    public Long getMsgEnterpriseId() {
        return msgEnterpriseId;
    }

    /**
     * Sets the value of msgEnterpriseId.
     *
     * @param msgEnterpriseId msgEnterpriseId
     */
    public void setMsgEnterpriseId(Long msgEnterpriseId) {
        this.msgEnterpriseId = msgEnterpriseId;
    }

    /**
     * Gets the value of uuid.
     *
     * @return the value of uuid.
     */
    public String getUuid() {
        return uuid;
    }

    /**
     * Sets the value of uuid.
     *
     * @param uuid uuid
     */
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    /**
     * Gets the value of companyName.
     *
     * @return the value of companyName.
     */
    public String getCompanyName() {
        return companyName;
    }

    /**
     * Sets the value of companyName.
     *
     * @param companyName companyName
     */
    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    /**
     * Gets the value of checkKeyValue.
     *
     * @return the value of checkKeyValue.
     */
    public String getCheckKeyValue() {
        return checkKeyValue;
    }

    /**
     * Sets the value of checkKeyValue.
     *
     * @param checkKeyValue checkKeyValue
     */
    public void setCheckKeyValue(String checkKeyValue) {
        this.checkKeyValue = checkKeyValue;
    }

    /**
     * Gets the value of checkKeyType.
     *
     * @return the value of checkKeyType.
     */
    public String getCheckKeyType() {
        return checkKeyType;
    }

    /**
     * Sets the value of checkKeyType.
     *
     * @param checkKeyType checkKeyType
     */
    public void setCheckKeyType(String checkKeyType) {
        this.checkKeyType = checkKeyType;
    }

    /**
     * Gets the value of successFlag.
     *
     * @return the value of successFlag.
     */
    public Integer getSuccessFlag() {
        return successFlag;
    }

    /**
     * Sets the value of successFlag.
     *
     * @param successFlag successFlag
     */
    public void setSuccessFlag(Integer successFlag) {
        this.successFlag = successFlag;
    }

    /**
     * Gets the value of jobCount.
     *
     * @return the value of jobCount.
     */
    public Integer getJobCount() {
        return jobCount;
    }

    /**
     * Sets the value of jobCount.
     *
     * @param jobCount jobCount
     */
    public void setJobCount(Integer jobCount) {
        this.jobCount = jobCount;
    }

    /**
     * Gets the value of message.
     *
     * @return the value of message.
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the value of message.
     *
     * @param message message
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Gets the value of errorMsg.
     *
     * @return the value of errorMsg.
     */
    public String getErrorMsg() {
        return errorMsg;
    }

    /**
     * Sets the value of errorMsg.
     *
     * @param errorMsg errorMsg
     */
    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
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
    public String toString() {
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