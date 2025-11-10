package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/18 9:28
 * @menu  质量异常信息出参
 */
public class QualityAbnormalVo implements Serializable {
    /**
     * 供应商id
     */
    private Long enterpriseId;
    /**
     * 供应商名称
     */
    private String enterpriseName;
    /**
     * 管理分类 0工业报警器 1家用报警器 2pe管
     */
    private Integer classType;
    /**
     * 待处理质控异常
     */
    private Long pendingNumber;
    /**
     * 全部质控异常
     */
    private Long allNumber;
    /**
     * 质控异常影响范围-生产批次
     */
    private Long qualityControlBatch;
    /**
     * 质控异常影响范围-商品数
     */
    private Long qualityControlGoods;
    /**
     * 质量问题影响范围-生产批次
     */
    private Integer checkEventBatch;
    /**
     * 质量问题影响范围-商品数
     */
    private Integer checkEventGoods;
    /**
     * 统计时间
     * @return
     */
    private String statisticsTime;

    public String getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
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

    public Integer getClassType() {
        return classType;
    }

    public void setClassType(Integer classType) {
        this.classType = classType;
    }

    public Long getPendingNumber() {
        return pendingNumber;
    }

    public void setPendingNumber(Long pendingNumber) {
        this.pendingNumber = pendingNumber;
    }

    public Long getAllNumber() {
        return allNumber;
    }

    public void setAllNumber(Long allNumber) {
        this.allNumber = allNumber;
    }

    public Long getQualityControlBatch() {
        return qualityControlBatch;
    }

    public void setQualityControlBatch(Long qualityControlBatch) {
        this.qualityControlBatch = qualityControlBatch;
    }

    public Long getQualityControlGoods() {
        return qualityControlGoods;
    }

    public void setQualityControlGoods(Long qualityControlGoods) {
        this.qualityControlGoods = qualityControlGoods;
    }

    public Integer getCheckEventBatch() {
        return checkEventBatch;
    }

    public void setCheckEventBatch(Integer checkEventBatch) {
        this.checkEventBatch = checkEventBatch;
    }

    public Integer getCheckEventGoods() {
        return checkEventGoods;
    }

    public void setCheckEventGoods(Integer checkEventGoods) {
        this.checkEventGoods = checkEventGoods;
    }
}
