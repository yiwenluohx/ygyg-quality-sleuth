package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 15:08
 * @menu 质控商品统计出参
 */
public class CommodityStatisticsVo implements Serializable {
    /**
     * 赋码商品总量
     */
    private Long codedGoodsTotal;
    /**
     * 质控完检商品数量
     */
    private Long finishedQualityTotal;
    /**
     * 质控异常数量
     */
    private Long qualityAbnormalTotal;
    /**
     * 采购商收货数量
     */
    private BigDecimal purchasingAgentTotal;
    /**
     * 使用总量
     */
    private Long total;
    /**
     * 质量问题次数
     */
    private Integer checkEventTotal;

    /**
     * 质控检验偏差批次数量
     * @return
     */
   private Long deviationBatchNumber;

    public Long getDeviationBatchNumber() {
        return deviationBatchNumber;
    }

    public void setDeviationBatchNumber(Long deviationBatchNumber) {
        this.deviationBatchNumber = deviationBatchNumber;
    }

    public Long getCodedGoodsTotal() {
        return codedGoodsTotal;
    }

    public void setCodedGoodsTotal(Long codedGoodsTotal) {
        this.codedGoodsTotal = codedGoodsTotal;
    }

    public Long getFinishedQualityTotal() {
        return finishedQualityTotal;
    }

    public void setFinishedQualityTotal(Long finishedQualityTotal) {
        this.finishedQualityTotal = finishedQualityTotal;
    }

    public Long getQualityAbnormalTotal() {
        return qualityAbnormalTotal;
    }

    public void setQualityAbnormalTotal(Long qualityAbnormalTotal) {
        this.qualityAbnormalTotal = qualityAbnormalTotal;
    }

    public BigDecimal getPurchasingAgentTotal() {
        return purchasingAgentTotal;
    }

    public void setPurchasingAgentTotal(BigDecimal purchasingAgentTotal) {
        this.purchasingAgentTotal = purchasingAgentTotal;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public Integer getCheckEventTotal() {
        return checkEventTotal;
    }

    public void setCheckEventTotal(Integer checkEventTotal) {
        this.checkEventTotal = checkEventTotal;
    }
}
