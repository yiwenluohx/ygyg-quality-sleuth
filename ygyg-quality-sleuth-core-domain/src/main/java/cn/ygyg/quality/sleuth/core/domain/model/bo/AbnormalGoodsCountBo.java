package cn.ygyg.quality.sleuth.core.domain.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/6/8 14:37
 * @menu
 */
public class AbnormalGoodsCountBo {
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 商品数
     */
    private Long goodsCount;
    private String ennCode;

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getGoodsCount() {
        return goodsCount;
    }

    public void setGoodsCount(Long goodsCount) {
        this.goodsCount = goodsCount;
    }
}
