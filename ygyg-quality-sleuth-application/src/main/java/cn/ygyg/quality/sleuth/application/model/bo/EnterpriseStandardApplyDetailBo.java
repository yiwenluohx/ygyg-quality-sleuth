package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import cn.ygyg.quality.sleuth.core.domain.model.ApplyOptContent;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 企业标准申请提交cmd
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 14:58
 * @menu 企业标准申请详细内容bo
 */
public class EnterpriseStandardApplyDetailBo implements Serializable {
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
     * 类别名称路径
     */
    private String categoryNamePath;
    /**
     * 是否分享平台 0-不分享，1-分享
     */
    private Integer shareFlag;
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
    private Long applyUserId;
    /**
     * 创建人企业ID
     */
    private Long eid;
    /**
     * 企业名称
     */
    private String eName;
    /**
     * 创建时间
     */
    private Date createTime;
    /**
     * 附件列表
     */
    private List<AttachmentModel> attachmentList;
    /**
     * 操作日志
     */
    private List<ApplyOptContent> applyOptContents;
    /**
     * 标准ID
     */
    private Long standardId;
    /**
     * 标准名称
     */
    private String standardName;
    /**
     * 标准code
     */
    private String standardCode;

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
     * Gets the value of categoryNamePath. *
     *
     * @return the value of categoryNamePath
     */
    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    /**
     * Sets the categoryNamePath.
     *
     * <p>You can use getCategoryNamePath() to get the value of categoryNamePath</p>
     *
     * @param categoryNamePath categoryNamePath
     */
    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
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
     * Gets the value of applyUserId. *
     *
     * @return the value of applyUserId
     */
    public Long getApplyUserId() {
        return applyUserId;
    }

    /**
     * Sets the applyUserId.
     *
     * <p>You can use getApplyUserId() to get the value of applyUserId</p>
     *
     * @param applyUserId applyUserId
     */
    public void setApplyUserId(Long applyUserId) {
        this.applyUserId = applyUserId;
    }

    /**
     * Gets the value of eid. *
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid.
     *
     * <p>You can use getEid() to get the value of eid</p>
     *
     * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
    }

    /**
     * Gets the value of eName. *
     *
     * @return the value of eName
     */
    public String geteName() {
        return eName;
    }

    /**
     * Sets the eName.
     *
     * <p>You can use geteName() to get the value of eName</p>
     *
     * @param eName eName
     */
    public void seteName(String eName) {
        this.eName = eName;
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

    /**
     * Gets the value of attachmentList. *
     *
     * @return the value of attachmentList
     */
    public List<AttachmentModel> getAttachmentList() {
        return attachmentList;
    }

    /**
     * Sets the attachmentList.
     *
     * <p>You can use getAttachmentList() to get the value of attachmentList</p>
     *
     * @param attachmentList attachmentList
     */
    public void setAttachmentList(List<AttachmentModel> attachmentList) {
        this.attachmentList = attachmentList;
    }

    /**
     * Gets the value of applyOptContents. *
     *
     * @return the value of applyOptContents
     */
    public List<ApplyOptContent> getApplyOptContents() {
        return applyOptContents;
    }

    /**
     * Sets the applyOptContents.
     *
     * <p>You can use getApplyOptContents() to get the value of applyOptContents</p>
     *
     * @param applyOptContents applyOptContents
     */
    public void setApplyOptContents(List<ApplyOptContent> applyOptContents) {
        this.applyOptContents = applyOptContents;
    }

    /**
     * Gets the value of standardId. *
     *
     * @return the value of standardId
     */
    public Long getStandardId() {
        return standardId;
    }

    /**
     * Sets the standardId.
     *
     * <p>You can use getStandardId() to get the value of standardId</p>
     *
     * @param standardId standardId
     */
    public void setStandardId(Long standardId) {
        this.standardId = standardId;
    }

    /**
     * Gets the value of standardName. *
     *
     * @return the value of standardName
     */
    public String getStandardName() {
        return standardName;
    }

    /**
     * Sets the standardName.
     *
     * <p>You can use getStandardName() to get the value of standardName</p>
     *
     * @param standardName standardName
     */
    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    /**
     * Gets the value of standardCode. *
     *
     * @return the value of standardCode
     */
    public String getStandardCode() {
        return standardCode;
    }

    /**
     * Sets the standardCode.
     *
     * <p>You can use getStandardCode() to get the value of standardCode</p>
     *
     * @param standardCode standardCode
     */
    public void setStandardCode(String standardCode) {
        this.standardCode = standardCode;
    }
}
