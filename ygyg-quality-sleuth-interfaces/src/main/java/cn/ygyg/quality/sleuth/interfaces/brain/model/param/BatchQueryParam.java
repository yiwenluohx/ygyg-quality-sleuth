package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotBlank;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 16:28
 * @menu
 */
public class BatchQueryParam {
    /**
     * 商品code
     */
    @NotBlank(message = "商品code不能为空")
    private String goodsCode;
    /**
     * 企业id
     */
    private Long enterpriseId;

    /**
     * 质检：CHECK,全链：SLEUTH,两者都有：ALL
     * 检测数据明细：ALL,各仓数据对比：CHECK
     */
    private String sourceType;

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
