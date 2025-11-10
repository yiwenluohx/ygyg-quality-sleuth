package cn.ygyg.quality.sleuth.core.domain.entity;

import com.alibaba.fastjson.JSON;
import top.rdfa.framework.biz.po.BasePo;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.Date;


/**
 * enterprise_standard_apply - EnterpriseStandardApply
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/11 10:03
 */
@Table(name = "enterprise_standard_apply")
public class EnterpriseStandardApply extends BasePo {

    public static final String TABLE_ALIAS = "EnterpriseStandardApply";

    /**
     * 企业标准申请Id
     * Code generator automatic generation
     */
    @Id
    @Column(name = "enterprise_standard_apply_id")
    private Long enterpriseStandardApplyId;
    /**
     * 申请标准名称
     * Code generator automatic generation
     */
    @Column(name = "apply_name")
    private String applyName;
    /**
     * 申请编码
     * Code generator automatic generation
     */
    @Column(name = "apply_code")
    private String applyCode;
    /**
     * 申请类型 1-新增整套标准
     * Code generator automatic generation
     */
    @Column(name = "apply_type")
    private Integer applyType;
    /**
     * 申请描述
     * Code generator automatic generation
     */
    @Column(name = "apply_desc")
    private String applyDesc;
    /**
     * 申请状态 1-已提交，2-已受理，3-已反馈
     * Code generator automatic generation
     */
    @Column(name = "apply_state")
    private Integer applyState;
    /**
     * 类目唯一编码
     * Code generator automatic generation
     */
    @Column(name = "category_unique_code")
    private String categoryUniqueCode;
    /**
     * 是否分享平台 0-不分享，1-分享
     * Code generator automatic generation
     */
    @Column(name = "share_flag")
    private Integer shareFlag;
    /**
     * 附件列表 {"name":"","url":"","suffix":"","type":""}
     * Code generator automatic generation
     */
    @Column(name = "attachment")
    private String attachment;
    /**
     * 申请人名称
     * Code generator automatic generation
     */
    @Column(name = "apply_user_name")
    private String applyUserName;
    /**
     * 申请人电话
     * Code generator automatic generation
     */
    @Column(name = "apply_user_phone")
    private String applyUserPhone;
    /**
     * 删除标志：0：未删除，1：已删除
     * Code generator automatic generation
     */
    @Column(name = "delete_flag")
    private Integer deleteFlag;
    /**
     * 创建人ID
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
     * 创建时间
     * Code generator automatic generation
     */
    @Column(name = "create_time")
    private Date createTime;
    /**
     * 更新人ID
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
     * 更新时间
     * Code generator automatic generation
     */
    @Column(name = "update_time")
    private Date updateTime;

    /**
     * Gets the value of enterpriseStandardApplyId.
     *
     * @return the value of enterpriseStandardApplyId.
     */
    public Long getEnterpriseStandardApplyId() {
        return enterpriseStandardApplyId;
    }

    /**
     * Sets the value of enterpriseStandardApplyId.
     *
     * @param enterpriseStandardApplyId enterpriseStandardApplyId
     */
    public void setEnterpriseStandardApplyId(Long enterpriseStandardApplyId) {
        this.enterpriseStandardApplyId = enterpriseStandardApplyId;
    }

    /**
     * Gets the value of applyName.
     *
     * @return the value of applyName.
     */
    public String getApplyName() {
        return applyName;
    }

    /**
     * Sets the value of applyName.
     *
     * @param applyName applyName
     */
    public void setApplyName(String applyName) {
        this.applyName = applyName;
    }

    /**
     * Gets the value of applyCode.
     *
     * @return the value of applyCode.
     */
    public String getApplyCode() {
        return applyCode;
    }

    /**
     * Sets the value of applyCode.
     *
     * @param applyCode applyCode
     */
    public void setApplyCode(String applyCode) {
        this.applyCode = applyCode;
    }

    /**
     * Gets the value of applyType.
     *
     * @return the value of applyType.
     */
    public Integer getApplyType() {
        return applyType;
    }

    /**
     * Sets the value of applyType.
     *
     * @param applyType applyType
     */
    public void setApplyType(Integer applyType) {
        this.applyType = applyType;
    }

    /**
     * Gets the value of applyDesc.
     *
     * @return the value of applyDesc.
     */
    public String getApplyDesc() {
        return applyDesc;
    }

    /**
     * Sets the value of applyDesc.
     *
     * @param applyDesc applyDesc
     */
    public void setApplyDesc(String applyDesc) {
        this.applyDesc = applyDesc;
    }

    /**
     * Gets the value of applyState.
     *
     * @return the value of applyState.
     */
    public Integer getApplyState() {
        return applyState;
    }

    /**
     * Sets the value of applyState.
     *
     * @param applyState applyState
     */
    public void setApplyState(Integer applyState) {
        this.applyState = applyState;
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
     * Gets the value of shareFlag.
     *
     * @return the value of shareFlag.
     */
    public Integer getShareFlag() {
        return shareFlag;
    }

    /**
     * Sets the value of shareFlag.
     *
     * @param shareFlag shareFlag
     */
    public void setShareFlag(Integer shareFlag) {
        this.shareFlag = shareFlag;
    }

    /**
     * Gets the value of attachment.
     *
     * @return the value of attachment.
     */
    public String getAttachment() {
        return attachment;
    }

    /**
     * Sets the value of attachment.
     *
     * @param attachment attachment
     */
    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    /**
     * Gets the value of applyUserName.
     *
     * @return the value of applyUserName.
     */
    public String getApplyUserName() {
        return applyUserName;
    }

    /**
     * Sets the value of applyUserName.
     *
     * @param applyUserName applyUserName
     */
    public void setApplyUserName(String applyUserName) {
        this.applyUserName = applyUserName;
    }

    /**
     * Gets the value of applyUserPhone.
     *
     * @return the value of applyUserPhone.
     */
    public String getApplyUserPhone() {
        return applyUserPhone;
    }

    /**
     * Sets the value of applyUserPhone.
     *
     * @param applyUserPhone applyUserPhone
     */
    public void setApplyUserPhone(String applyUserPhone) {
        this.applyUserPhone = applyUserPhone;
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