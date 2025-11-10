package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 异常处理信息更新
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/6/7 16:43
 * @menu 异常处理信息更新
 */
public class AbnormalHandlingUpdateCmd implements Serializable {

    @ApiModelProperty(value = "主键ID")
    @NotNull(message = "主键ID不能为空")
    private Long disposeInfoId;
    /**
     * 企业ID
     */
    @ApiModelProperty(value = "企业Id")
    @NotNull(message = "企业Id不能为空")
    private Long enterpriseId;
    /**
     * 身份状态
     */
    @ApiModelProperty(value = "身份状态")
    @NotNull(message = "身份类型不能为空")
    private Integer identityType;
    /**
     * 0质量问题 1非质量问题
     */
    @ApiModelProperty(value = "处理结论：0质量问题 1非质量问题")
    private Integer disposeResult;
    /**
     * 处理结果枚举
     */
    @ApiModelProperty(value = "处理结果枚举")
    private Integer disposeResultType;

    /**
     * 处理原因
     */
    @ApiModelProperty(value = "处理原因、协同意见")
    @NotBlank(message = "不能为空")
    private String disposeReason;
    /**
     * 供应商优化
     */
    @ApiModelProperty(value = "供应商优化")
    private String supplierPlan;
    /**
     * 枚举
     */
    @ApiModelProperty(value = "平台质量运营优化枚举")
    private List<Integer> platformPlanType;
    /**
     * 平台优化方案
     */
    @ApiModelProperty(value = "平台优化方案")
    private String platformPlan;
    /**
     * 附件
     */
    @ApiModelProperty(value = "附件")
    private List<AttachmentModel> fileInfo;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getIdentityType() {
        return identityType;
    }

    public void setIdentityType(Integer identityType) {
        this.identityType = identityType;
    }

    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    public Integer getDisposeResult() {
        return disposeResult;
    }

    public void setDisposeResult(Integer disposeResult) {
        this.disposeResult = disposeResult;
    }

    public Integer getDisposeResultType() {
        return disposeResultType;
    }

    public void setDisposeResultType(Integer disposeResultType) {
        this.disposeResultType = disposeResultType;
    }

    public String getDisposeReason() {
        return disposeReason;
    }

    public void setDisposeReason(String disposeReason) {
        this.disposeReason = disposeReason;
    }

    public String getSupplierPlan() {
        return supplierPlan;
    }

    public void setSupplierPlan(String supplierPlan) {
        this.supplierPlan = supplierPlan;
    }

    public List<Integer> getPlatformPlanType() {
        return platformPlanType;
    }

    public void setPlatformPlanType(List<Integer> platformPlanType) {
        this.platformPlanType = platformPlanType;
    }

    public String getPlatformPlan() {
        return platformPlan;
    }

    public void setPlatformPlan(String platformPlan) {
        this.platformPlan = platformPlan;
    }

    public List<AttachmentModel> getFileInfo() {
        return fileInfo;
    }

    public void setFileInfo(List<AttachmentModel> fileInfo) {
        this.fileInfo = fileInfo;
    }
}
