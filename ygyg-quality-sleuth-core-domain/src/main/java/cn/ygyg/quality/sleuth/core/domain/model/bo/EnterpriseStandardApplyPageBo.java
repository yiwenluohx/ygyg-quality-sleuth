package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.Date;

/**
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 10:36
 * @menu
 */
public class EnterpriseStandardApplyPageBo implements Serializable {

    /**
     * 企业标准申请Id
     */
    private Long enterpriseStandardApplyId;
    /**
     * 申请标准名称
     */
    private String applyName;
    /**
     * 申请编码
     */
    private String applyCode;
    /**
     * 申请类型 1-新增整套标准
     */
    private Integer applyType;
    /**
     * 申请描述
     */
    private String applyDesc;
    /**
     * 申请状态 1-已提交，2-已受理，3-已反馈
     */
    private Integer applyState;
    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;
    /**
     * 是否分享平台 0-不分享，1-分享
     */
    private Integer shareFlag;
    /**
     * 附件列表 {"name":"","url":"","suffix":"","type":""}
     */
    private String attachment;
    /**
     * 申请人名称
     */
    private String applyUserName;
    /**
     * 申请人电话
     */
    private String applyUserPhone;
    /**
     * 创建人ID
     */
    private Long createByUserId;
    /**
     * 创建人企业ID
     */
    private Long createByEnterpriseId;
    /**
     * 创建时间
     */
    private Date createTime;


    /**
     * Gets the value of enterpriseStandardApplyId. *
     *
     * @return the value of enterpriseStandardApplyId
     */
    public Long getEnterpriseStandardApplyId() {
        return enterpriseStandardApplyId;
    }

    /**
     * Sets the enterpriseStandardApplyId.
     *
     * <p>You can use getEnterpriseStandardApplyId() to get the value of enterpriseStandardApplyId</p>
     *
     * @param enterpriseStandardApplyId enterpriseStandardApplyId
     */
    public void setEnterpriseStandardApplyId(Long enterpriseStandardApplyId) {
        this.enterpriseStandardApplyId = enterpriseStandardApplyId;
    }

    /**
     * Gets the value of applyName. *
     *
     * @return the value of applyName
     */
    public String getApplyName() {
        return applyName;
    }

    /**
     * Sets the applyName.
     *
     * <p>You can use getApplyName() to get the value of applyName</p>
     *
     * @param applyName applyName
     */
    public void setApplyName(String applyName) {
        this.applyName = applyName;
    }

    /**
     * Gets the value of applyCode. *
     *
     * @return the value of applyCode
     */
    public String getApplyCode() {
        return applyCode;
    }

    /**
     * Sets the applyCode.
     *
     * <p>You can use getApplyCode() to get the value of applyCode</p>
     *
     * @param applyCode applyCode
     */
    public void setApplyCode(String applyCode) {
        this.applyCode = applyCode;
    }

    /**
     * Gets the value of applyType. *
     *
     * @return the value of applyType
     */
    public Integer getApplyType() {
        return applyType;
    }

    /**
     * Sets the applyType.
     *
     * <p>You can use getApplyType() to get the value of applyType</p>
     *
     * @param applyType applyType
     */
    public void setApplyType(Integer applyType) {
        this.applyType = applyType;
    }

    /**
     * Gets the value of applyDesc. *
     *
     * @return the value of applyDesc
     */
    public String getApplyDesc() {
        return applyDesc;
    }

    /**
     * Sets the applyDesc.
     *
     * <p>You can use getApplyDesc() to get the value of applyDesc</p>
     *
     * @param applyDesc applyDesc
     */
    public void setApplyDesc(String applyDesc) {
        this.applyDesc = applyDesc;
    }

    /**
     * Gets the value of applyState. *
     *
     * @return the value of applyState
     */
    public Integer getApplyState() {
        return applyState;
    }

    /**
     * Sets the applyState.
     *
     * <p>You can use getApplyState() to get the value of applyState</p>
     *
     * @param applyState applyState
     */
    public void setApplyState(Integer applyState) {
        this.applyState = applyState;
    }

    /**
     * Gets the value of categoryUniqueCode. *
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode.
     *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of shareFlag. *
     *
     * @return the value of shareFlag
     */
    public Integer getShareFlag() {
        return shareFlag;
    }

    /**
     * Sets the shareFlag.
     *
     * <p>You can use getShareFlag() to get the value of shareFlag</p>
     *
     * @param shareFlag shareFlag
     */
    public void setShareFlag(Integer shareFlag) {
        this.shareFlag = shareFlag;
    }

    /**
     * Gets the value of attachment. *
     *
     * @return the value of attachment
     */
    public String getAttachment() {
        return attachment;
    }

    /**
     * Sets the attachment.
     *
     * <p>You can use getAttachment() to get the value of attachment</p>
     *
     * @param attachment attachment
     */
    public void setAttachment(String attachment) {
        this.attachment = attachment;
    }

    /**
     * Gets the value of applyUserName. *
     *
     * @return the value of applyUserName
     */
    public String getApplyUserName() {
        return applyUserName;
    }

    /**
     * Sets the applyUserName.
     *
     * <p>You can use getApplyUserName() to get the value of applyUserName</p>
     *
     * @param applyUserName applyUserName
     */
    public void setApplyUserName(String applyUserName) {
        this.applyUserName = applyUserName;
    }

    /**
     * Gets the value of applyUserPhone. *
     *
     * @return the value of applyUserPhone
     */
    public String getApplyUserPhone() {
        return applyUserPhone;
    }

    /**
     * Sets the applyUserPhone.
     *
     * <p>You can use getApplyUserPhone() to get the value of applyUserPhone</p>
     *
     * @param applyUserPhone applyUserPhone
     */
    public void setApplyUserPhone(String applyUserPhone) {
        this.applyUserPhone = applyUserPhone;
    }

    /**
     * Gets the value of createByUserId. *
     *
     * @return the value of createByUserId
     */
    public Long getCreateByUserId() {
        return createByUserId;
    }

    /**
     * Sets the createByUserId.
     *
     * <p>You can use getCreateByUserId() to get the value of createByUserId</p>
     *
     * @param createByUserId createByUserId
     */
    public void setCreateByUserId(Long createByUserId) {
        this.createByUserId = createByUserId;
    }

    /**
     * Gets the value of createByEnterpriseId. *
     *
     * @return the value of createByEnterpriseId
     */
    public Long getCreateByEnterpriseId() {
        return createByEnterpriseId;
    }

    /**
     * Sets the createByEnterpriseId.
     *
     * <p>You can use getCreateByEnterpriseId() to get the value of createByEnterpriseId</p>
     *
     * @param createByEnterpriseId createByEnterpriseId
     */
    public void setCreateByEnterpriseId(Long createByEnterpriseId) {
        this.createByEnterpriseId = createByEnterpriseId;
    }

    /**
     * Gets the value of createTime. *
     *
     * @return the value of createTime
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the createTime.
     *
     * <p>You can use getCreateTime() to get the value of createTime</p>
     *
     * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
