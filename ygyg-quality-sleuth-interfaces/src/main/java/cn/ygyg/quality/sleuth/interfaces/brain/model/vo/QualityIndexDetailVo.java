package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 16:09
 * @menu 质控指标详情出参
 */
public class QualityIndexDetailVo implements Serializable {
    /**
     * 原材料合格率
     */
    private String rawPassRate;
    /**
     * 生产质控达成率
     */
    private String productionQualityRate;
    /**
     * 中心仓质检合格率
     */
    private String qualityPassRate;
    /**
     * 安装合格率
     */
    private String InstallationPassRate;
    /**
     * 运营质控合格率
     */
    private Integer operationRater;
    /**
     * pe管 焊接合格率
     */
    private String weldPassRate;
    /**
     *pe管  质控偏差失真率
     */
    private String distortionRate;

    public String getDistortionRate() {
        return distortionRate;
    }

    public void setDistortionRate(String distortionRate) {
        this.distortionRate = distortionRate;
    }

    public String getRawPassRate() {
        return rawPassRate;
    }

    public void setRawPassRate(String rawPassRate) {
        this.rawPassRate = rawPassRate;
    }

    public String getProductionQualityRate() {
        return productionQualityRate;
    }

    public void setProductionQualityRate(String productionQualityRate) {
        this.productionQualityRate = productionQualityRate;
    }

    public String getQualityPassRate() {
        return qualityPassRate;
    }

    public void setQualityPassRate(String qualityPassRate) {
        this.qualityPassRate = qualityPassRate;
    }

    public String getInstallationPassRate() {
        return InstallationPassRate;
    }

    public void setInstallationPassRate(String installationPassRate) {
        InstallationPassRate = installationPassRate;
    }

    public Integer getOperationRater() {
        return operationRater;
    }

    public void setOperationRater(Integer operationRater) {
        this.operationRater = operationRater;
    }

    public String getWeldPassRate() {
        return weldPassRate;
    }

    public void setWeldPassRate(String weldPassRate) {
        this.weldPassRate = weldPassRate;
    }
}
