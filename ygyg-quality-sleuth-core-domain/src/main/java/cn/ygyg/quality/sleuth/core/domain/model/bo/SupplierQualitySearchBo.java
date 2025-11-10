package cn.ygyg.quality.sleuth.core.domain.model.bo;

import javax.persistence.Column;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 13:41
 * @menu 供应商
 */
public class SupplierQualitySearchBo {
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业name
     * Code generator automatic generation
     */
    private Long enterpriseName;
    /**
     * 原材料合格率
     */
    private String rawPassRate;
    /**
     * 原材料总数
     */
    private Long rawAllCount;
    /**
     * 原材料待处理数量
     */
    private Integer rawPendingNumber;
    /**
     * 检验总数
     */
    private Integer checkNumber;
    /**
     * 生产质控达成率
     */
    private String productionQualityRate;
    /**
     * 生产质控待处理数量
     */
    private Integer productionPendingNumber;
    /**
     * 生产质控待处理数量
     */
    private Integer productionAllNumber;
    /**
     * 生产质控总数
     */
    private Integer productionQualityNumber;
    /**
     * 中心仓质检合格率
     */
    private String qualityPassRate;
    /**
     * 质检待处理数量
     */
    private Integer qualityPendingNumber;
    /**
     * 质检总量
     */
    private Integer qualityCheckNumber;
    /**
     * 安装合格率
     */
    private String InstallationPassRate;
    /**
     * 误报率
     */
    private String falseAlarmRate;
    /**
     * 漏报率
     */
    private String missingReportRate;
    /**
     * 掉线率
     */
    private String dropOutRate;
    /**
     * 质量问题数
     */
    private Integer qualityProblemNumber;
    /**
     * 运营质控待处理数量
     */
    private Integer operationPendingNumber;
    /**
     * 运营质控总量
     */
    private Integer operationNumber;

    /**
     * pe管 焊接合格率
     */
    private String weldPassRate;
    /**
     * pe管 焊接待处理数
     */
    private Long weldPendingNumber;
    /**
     * pe管 焊接总数
     */
    private Long weldNumber;
    /**
     *pe管  静液压合格率
     */
    private String hydrostaticPassRate;

    /**
     * 总数量
     * Code generator automatic generation
     */
    private Long totalNum;
    /**
     * 合格数
     * Code generator automatic generation
     */
    private Long trueNum;
    /**
     * 不合格数
     * Code generator automatic generation
     */
    private Long falseNum;
    /**
     *场景类型 -1未知 0成品 1半成品 2运营 3入库检测样品 4第一次静夜压
     * Code generator automatic generation
     */
    private Integer sceneType;

    public Long getRawAllCount() {
        return rawAllCount;
    }

    public void setRawAllCount(Long rawAllCount) {
        this.rawAllCount = rawAllCount;
    }

    public Integer getProductionAllNumber() {
        return productionAllNumber;
    }

    public void setProductionAllNumber(Integer productionAllNumber) {
        this.productionAllNumber = productionAllNumber;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(Long enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Long getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Long totalNum) {
        this.totalNum = totalNum;
    }

    public Long getTrueNum() {
        return trueNum;
    }

    public void setTrueNum(Long trueNum) {
        this.trueNum = trueNum;
    }

    public Long getFalseNum() {
        return falseNum;
    }

    public void setFalseNum(Long falseNum) {
        this.falseNum = falseNum;
    }

    public String getRawPassRate() {
        return rawPassRate;
    }

    public void setRawPassRate(String rawPassRate) {
        this.rawPassRate = rawPassRate;
    }

    public Integer getRawPendingNumber() {
        return rawPendingNumber;
    }

    public void setRawPendingNumber(Integer rawPendingNumber) {
        this.rawPendingNumber = rawPendingNumber;
    }

    public Integer getCheckNumber() {
        return checkNumber;
    }

    public void setCheckNumber(Integer checkNumber) {
        this.checkNumber = checkNumber;
    }

    public String getProductionQualityRate() {
        return productionQualityRate;
    }

    public void setProductionQualityRate(String productionQualityRate) {
        this.productionQualityRate = productionQualityRate;
    }

    public Integer getProductionPendingNumber() {
        return productionPendingNumber;
    }

    public void setProductionPendingNumber(Integer productionPendingNumber) {
        this.productionPendingNumber = productionPendingNumber;
    }

    public Integer getProductionQualityNumber() {
        return productionQualityNumber;
    }

    public void setProductionQualityNumber(Integer productionQualityNumber) {
        this.productionQualityNumber = productionQualityNumber;
    }

    public String getQualityPassRate() {
        return qualityPassRate;
    }

    public void setQualityPassRate(String qualityPassRate) {
        this.qualityPassRate = qualityPassRate;
    }

    public Integer getQualityPendingNumber() {
        return qualityPendingNumber;
    }

    public void setQualityPendingNumber(Integer qualityPendingNumber) {
        this.qualityPendingNumber = qualityPendingNumber;
    }

    public Integer getQualityCheckNumber() {
        return qualityCheckNumber;
    }

    public void setQualityCheckNumber(Integer qualityCheckNumber) {
        this.qualityCheckNumber = qualityCheckNumber;
    }

    public String getInstallationPassRate() {
        return InstallationPassRate;
    }

    public void setInstallationPassRate(String installationPassRate) {
        InstallationPassRate = installationPassRate;
    }

    public String getFalseAlarmRate() {
        return falseAlarmRate;
    }

    public void setFalseAlarmRate(String falseAlarmRate) {
        this.falseAlarmRate = falseAlarmRate;
    }

    public String getMissingReportRate() {
        return missingReportRate;
    }

    public void setMissingReportRate(String missingReportRate) {
        this.missingReportRate = missingReportRate;
    }

    public String getDropOutRate() {
        return dropOutRate;
    }

    public void setDropOutRate(String dropOutRate) {
        this.dropOutRate = dropOutRate;
    }

    public Integer getQualityProblemNumber() {
        return qualityProblemNumber;
    }

    public void setQualityProblemNumber(Integer qualityProblemNumber) {
        this.qualityProblemNumber = qualityProblemNumber;
    }

    public Integer getOperationPendingNumber() {
        return operationPendingNumber;
    }

    public void setOperationPendingNumber(Integer operationPendingNumber) {
        this.operationPendingNumber = operationPendingNumber;
    }

    public Integer getOperationNumber() {
        return operationNumber;
    }

    public void setOperationNumber(Integer operationNumber) {
        this.operationNumber = operationNumber;
    }

    public String getWeldPassRate() {
        return weldPassRate;
    }

    public void setWeldPassRate(String weldPassRate) {
        this.weldPassRate = weldPassRate;
    }

    public Long getWeldPendingNumber() {
        return weldPendingNumber;
    }

    public void setWeldPendingNumber(Long weldPendingNumber) {
        this.weldPendingNumber = weldPendingNumber;
    }

    public Long getWeldNumber() {
        return weldNumber;
    }

    public void setWeldNumber(Long weldNumber) {
        this.weldNumber = weldNumber;
    }

    public String getHydrostaticPassRate() {
        return hydrostaticPassRate;
    }

    public void setHydrostaticPassRate(String hydrostaticPassRate) {
        this.hydrostaticPassRate = hydrostaticPassRate;
    }
}
