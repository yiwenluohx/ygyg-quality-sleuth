package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import cn.ygyg.quality.sleuth.application.model.QualityExceptionInfoModel;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.GetScopeOfInfluenceCmd;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 质量异常协同意见提交入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 10:41
 * @menu 质量异常协同意见提交入参
 */
public class AbnormalHandlingCmd implements Serializable {

    /**
     * 处理类别 0 处理结论 1讨论意见
     * Code generator automatic generation
     */

    private Integer disposeType;
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String itemName;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品
     * Code generator automatic generation
     */
    private Integer sceneType;
    /**
     * 影响范围
     */
    private Integer scopeType;
    /**
     * 0质量问题 1非质量问题
     * Code generator automatic generation
     */

    private Integer disposeResult;
    /**
     * 处理结果枚举
     * Code generator automatic generation
     */

    private Integer disposeResultType;
    /**
     * 处理原因
     * Code generator automatic generation
     */

    private String disposeReason;
    /**
     * 供应商优化
     * Code generator automatic generation
     */

    private String supplierPlan;
    /**
     * 枚举
     * Code generator automatic generation
     */

    private String platformPlanType;
    /**
     * 平台优化方案
     * Code generator automatic generation
     */

    private String platformPlan;
    /**
     * 扩展信息
     * Code generator automatic generation
     */

    private QualityExceptionInfoModel extInfo;
    /**
     * 附件
     * Code generator automatic generation
     */

    private List<AttachmentModel> fileInfo;

    /**
     * 批次号
     */

    private List<String> batchNoList;

    /**
     * 截至时间
     */
    private Date statisticsTime;

    /**
     * 品类 0工业报警器 1家用报警器 2pe管
     * Code generator automatic generation
     */
    private Integer classType;

    /**
     * 类目批次信息
     */
    private List<GetScopeOfInfluenceCmd> moduleCategoryVoList;

    public Integer getDisposeType() {
        return disposeType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    public void setDisposeType(Integer disposeType) {
        this.disposeType = disposeType;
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

    public String getPlatformPlanType() {
        return platformPlanType;
    }

    public void setPlatformPlanType(String platformPlanType) {
        this.platformPlanType = platformPlanType;
    }

    public String getPlatformPlan() {
        return platformPlan;
    }

    public void setPlatformPlan(String platformPlan) {
        this.platformPlan = platformPlan;
    }

    public QualityExceptionInfoModel getExtInfo() {
        return extInfo;
    }

    public void setExtInfo(QualityExceptionInfoModel extInfo) {
        this.extInfo = extInfo;
    }

    public List<AttachmentModel> getFileInfo() {
        return fileInfo;
    }

    public void setFileInfo(List<AttachmentModel> fileInfo) {
        this.fileInfo = fileInfo;
    }

    public List<String> getBatchNoList() {
        return batchNoList;
    }

    public void setBatchNoList(List<String> batchNoList) {
        this.batchNoList = batchNoList;
    }

    public Date getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(Date statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public List<GetScopeOfInfluenceCmd> getModuleCategoryVoList() {
        return moduleCategoryVoList;
    }

    public void setModuleCategoryVoList(List<GetScopeOfInfluenceCmd> moduleCategoryVoList) {
        this.moduleCategoryVoList = moduleCategoryVoList;
    }
}
