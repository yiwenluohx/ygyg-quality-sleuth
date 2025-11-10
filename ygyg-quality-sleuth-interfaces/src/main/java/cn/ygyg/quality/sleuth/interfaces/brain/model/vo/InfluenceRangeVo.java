package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/18 14:52
 * @menu
 */
public class InfluenceRangeVo implements Serializable {
    /**
     * 影响批次数量
     */
    private Long batchNumber;
    /**
     * 影响商品数量
     */
    private Long goodsNumber;
    /**
     * 采购收货数量
     */
    private BigDecimal purchaseNumber;
    /**
     * 收货方
     */
    private String receivingParty;


    public Long getBatchNumber() {
        return batchNumber;
    }

    public void setBatchNumber(Long batchNumber) {
        this.batchNumber = batchNumber;
    }

    public Long getGoodsNumber() {
        return goodsNumber;
    }

    public void setGoodsNumber(Long goodsNumber) {
        this.goodsNumber = goodsNumber;
    }

    public BigDecimal getPurchaseNumber() {
        return purchaseNumber;
    }

    public void setPurchaseNumber(BigDecimal purchaseNumber) {
        this.purchaseNumber = purchaseNumber;
    }

    public String getReceivingParty() {
        return receivingParty;
    }

    public void setReceivingParty(String receivingParty) {
        this.receivingParty = receivingParty;
    }

}
