package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotNull;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/11 5:27 PM
 * @menu
 */
public class QueryProductionDdateParam {

    /**
     * 企业ID
     */
    @NotNull(message = "enterpriseId is null")
    private Long enterpriseId;

    /**
     * 批次号
     */
    @NotNull(message = "batchNo is null")
    private String batchNo;

    /**
     * 商品
     */
    @NotNull(message = "goodsCode is null")
    private String goodsCode;

    @NotNull(message = "batchId is null")
    private Long batchId;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }
}
