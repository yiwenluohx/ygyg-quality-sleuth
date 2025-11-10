package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import cn.ygyg.quality.sleuth.application.model.QualityExceptionInfoModel;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;
import java.util.List;

/**
 * 已处理异常列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 14:40
 * @menu 已处理异常列表
 */
public class AbnormalHandlingBo implements Serializable {
    /**
     * 业务主键
     */
    private Long disposeInfoId;
    /**
     * 处理日期
     */
    private String processingDate;
    /**
     * 处理结论
     */
    private String conclusion;
    /**
     * 处理人
     */
    private HandlerInfo userInfo;
    /**
     * 原因分析
     */
    private String disposeReason;
    /**
     * 供应商优化措施
     */
    private String supplierPlan;
    /**
     * 质控方案优化措施
     */
    private String platformPlan;
    /**
     * 附件
     */
    private List<AttachmentModel> fileInfo;

    /**
     * 改异常信息中的异常影响范围及异常概述
     */
    private QualityExceptionInfoModel qualityExceptionInfoModel;


    /**
     * 平台优化方案枚举
     */
    private String platformPlanType;


    /**
     * 0质量问题 1非质量问题
     */
    private Integer disposeResult;
    /**
     * 处理结果枚举
     */
    private Integer disposeResultType;

    /**
     * 修改记录条数
     */
    private Integer updateLogCount;


    public Long getDisposeInfoId() {
        return disposeInfoId;
    }

    public void setDisposeInfoId(Long disposeInfoId) {
        this.disposeInfoId = disposeInfoId;
    }

    public List<AttachmentModel> getFileInfo() {
        return fileInfo;
    }

    public void setFileInfo(List<AttachmentModel> fileInfo) {
        this.fileInfo = fileInfo;
    }

    public String getProcessingDate() {
        return processingDate;
    }

    public void setProcessingDate(String processingDate) {
        this.processingDate = processingDate;
    }

    public String getConclusion() {
        if (StringUtils.isNotEmpty(conclusion)) {
            if (conclusion.contains("-质量-")) {
                return conclusion.replaceAll("-质量-", "-");
            }
            if (conclusion.contains("-非质量-")) {
                return conclusion.replaceAll("-非质量-", "-");
            }
        }
        return conclusion;
    }

    public void setConclusion(String conclusion) {
        this.conclusion = conclusion;
    }

    public HandlerInfo getUserInfo() {
        return userInfo;
    }

    public void setUserInfo(HandlerInfo userInfo) {
        this.userInfo = userInfo;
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

    public String getPlatformPlan() {
        return platformPlan;
    }

    public void setPlatformPlan(String platformPlan) {
        this.platformPlan = platformPlan;
    }

    public QualityExceptionInfoModel getQualityExceptionInfoModel() {
        return qualityExceptionInfoModel;
    }

    public void setQualityExceptionInfoModel(QualityExceptionInfoModel qualityExceptionInfoModel) {
        this.qualityExceptionInfoModel = qualityExceptionInfoModel;
    }

    public List<Integer> getPlatformPlanType() {
        return JsonUtil.toList(platformPlanType, Integer.class);
    }

    public void setPlatformPlanType(String platformPlanType) {
        this.platformPlanType = platformPlanType;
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

    public Integer getUpdateLogCount() {
        return updateLogCount;
    }

    public void setUpdateLogCount(Integer updateLogCount) {
        this.updateLogCount = updateLogCount;
    }

    /**
     * 人员信息
     */
    public static class HandlerInfo{
        private String name;
        private String eName;
        private String phone;

        /**
         * 头像
         */
        private String logoUrl;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String geteName() {
            return eName;
        }

        public void seteName(String eName) {
            this.eName = eName;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getLogoUrl() {
            return logoUrl;
        }

        public void setLogoUrl(String logoUrl) {
            this.logoUrl = logoUrl;
        }
    }
}
