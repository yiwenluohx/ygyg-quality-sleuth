package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import java.io.Serializable;

/**
 * 产线下拉列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/25 17:38
 * @menu 产线下拉列表入参
 */
public class BatchDeviatePullDownParam implements Serializable {
    /**
     * 类目CODE
     */
    private String categoryUniqueCode;
    /**
     * 公司ID
     */
    private Long enterpriseId;
    /**
     * 商品名称
     */
    private String goodsCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }
}
