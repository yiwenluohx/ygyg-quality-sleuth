package cn.ygyg.quality.sleuth.core.domain.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 13:41
 * @menu 供应商
 */
public class SupplierQualityStatisticBo {
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业name
     * Code generator automatic generation
     */
    private String enterpriseName;
    /**
     * 企业logo
     */
    private String enterpriseLogo;
    /**
     * 原材料合格率
     */
    private String rawPassRate;
    /**
     * 原材料合格数
     */
    private Long rawTrueNum;
    /**
     * 原材料待处理数量
     */
    private Long rawPendingNumber;
    /**
     * 检验总数
     */
    private Long checkNumber;
    /**
     * 检验总数
     */
    private Long rawAllNumber;
    /**
     * 生产质控达成率
     */
    private String productionQualityRate;
    /**
     * 生产质控待处理数量
     */
    private Long productionPendingNumber;
    /**
     * 生产质控总数
     */
    private Long productionQualityNumber;
    /**
     * 中心仓质检合格率
     */
    private String qualityPassRate;
    /**
     * 质检待处理数量
     */
    private Long qualityPendingNumber;
    /**
     * 质检总量
     */
    private Long qualityCheckNumber;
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
     *pe管  静液压合格数
     */
    private Long hydroTrueNum;
    /**
     *pe管  静液压总数
     */
    private Long hydroTotalNum;

    /**
     * 在线设备数
     */
    private Long onlineDeviceNum;
    /**
     * 掉线设备数
     */
    private Long offlineDeviceNum;
    /**
     * 停用设备数
     */
    private Long offStreamDeviceNum;
    /**
     * 误报数
     */
    private Long falseAlarmNum;
    /**
     * 漏报数
     */
    private Long leakageAlarmNum;

    /**
     * 统计时间
     * @return
     */
    private String statisticsTime;

    public Long getRawAllNumber() {
        return rawAllNumber;
    }

    public void setRawAllNumber(Long rawAllNumber) {
        this.rawAllNumber = rawAllNumber;
    }

    public Long getRawTrueNum() {
        return rawTrueNum;
    }

    public void setRawTrueNum(Long rawTrueNum) {
        this.rawTrueNum = rawTrueNum;
    }

    public Long getHydroTrueNum() {
        return hydroTrueNum;
    }

    public void setHydroTrueNum(Long hydroTrueNum) {
        this.hydroTrueNum = hydroTrueNum;
    }

    public Long getHydroTotalNum() {
        return hydroTotalNum;
    }

    public void setHydroTotalNum(Long hydroTotalNum) {
        this.hydroTotalNum = hydroTotalNum;
    }

    public String getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public Long getOnlineDeviceNum() {
        return onlineDeviceNum;
    }

    public void setOnlineDeviceNum(Long onlineDeviceNum) {
        this.onlineDeviceNum = onlineDeviceNum;
    }

    public Long getOfflineDeviceNum() {
        return offlineDeviceNum;
    }

    public void setOfflineDeviceNum(Long offlineDeviceNum) {
        this.offlineDeviceNum = offlineDeviceNum;
    }

    public Long getOffStreamDeviceNum() {
        return offStreamDeviceNum;
    }

    public void setOffStreamDeviceNum(Long offStreamDeviceNum) {
        this.offStreamDeviceNum = offStreamDeviceNum;
    }

    public Long getFalseAlarmNum() {
        return falseAlarmNum;
    }

    public void setFalseAlarmNum(Long falseAlarmNum) {
        this.falseAlarmNum = falseAlarmNum;
    }

    public Long getLeakageAlarmNum() {
        return leakageAlarmNum;
    }

    public void setLeakageAlarmNum(Long leakageAlarmNum) {
        this.leakageAlarmNum = leakageAlarmNum;
    }

    public String getEnterpriseLogo() {
        return enterpriseLogo;
    }

    public void setEnterpriseLogo(String enterpriseLogo) {
        this.enterpriseLogo = enterpriseLogo;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getRawPassRate() {
        return rawPassRate;
    }

    public void setRawPassRate(String rawPassRate) {
        this.rawPassRate = rawPassRate;
    }

    public Long getRawPendingNumber() {
        return rawPendingNumber;
    }

    public void setRawPendingNumber(Long rawPendingNumber) {
        this.rawPendingNumber = rawPendingNumber;
    }

    public Long getCheckNumber() {
        return checkNumber;
    }

    public void setCheckNumber(Long checkNumber) {
        this.checkNumber = checkNumber;
    }

    public String getProductionQualityRate() {
        return productionQualityRate;
    }

    public void setProductionQualityRate(String productionQualityRate) {
        this.productionQualityRate = productionQualityRate;
    }

    public Long getProductionPendingNumber() {
        return productionPendingNumber;
    }

    public void setProductionPendingNumber(Long productionPendingNumber) {
        this.productionPendingNumber = productionPendingNumber;
    }

    public Long getProductionQualityNumber() {
        return productionQualityNumber;
    }

    public void setProductionQualityNumber(Long productionQualityNumber) {
        this.productionQualityNumber = productionQualityNumber;
    }

    public String getQualityPassRate() {
        return qualityPassRate;
    }

    public void setQualityPassRate(String qualityPassRate) {
        this.qualityPassRate = qualityPassRate;
    }

    public Long getQualityPendingNumber() {
        return qualityPendingNumber;
    }

    public void setQualityPendingNumber(Long qualityPendingNumber) {
        this.qualityPendingNumber = qualityPendingNumber;
    }

    public Long getQualityCheckNumber() {
        return qualityCheckNumber;
    }

    public void setQualityCheckNumber(Long qualityCheckNumber) {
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
