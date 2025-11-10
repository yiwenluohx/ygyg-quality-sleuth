package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.io.Serializable;
import java.util.List;

/**
 * 企业标准申请提交Param
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 17:42
 * @menu 企业标准申请提交Param
 */
public class EnterpriseStandardApplySubmitParam implements Serializable {

    /**
     * 申请单名称
     */
    @NotBlank(message = "申请单名称为空")
    @Pattern(regexp = "^[a-zA-Z0-9_\u4e00-\u9fa5]+$",message = "名称格式错误")
    private String applyName;
    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;
    /**
     * 是否分享到平台
     * 0-不分享 1-分享
     */
    private Integer shareFlag;
    /**
     * 申请描述
     */
    private String applyDesc;
    /**
     * 附件
     */
    @Valid
    private List<AttachmentModel> attachments;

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
     * Gets the value of attachments. *
     *
     * @return the value of attachments
     */
    public List<AttachmentModel> getAttachments() {
        return attachments;
    }

    /**
     * Sets the attachments.
     *
     * <p>You can use getAttachments() to get the value of attachments</p>
     *
     * @param attachments attachments
     */
    public void setAttachments(List<AttachmentModel> attachments) {
        this.attachments = attachments;
    }
}
