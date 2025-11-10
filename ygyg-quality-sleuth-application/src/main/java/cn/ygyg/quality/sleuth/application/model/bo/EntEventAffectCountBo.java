package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 受影响的批次和商品数量
 *
 * @author G.X
 * @version 1.0.0
 * @date 2023/05/18
 */
public class EntEventAffectCountBo implements Serializable {

    /**
     * 批次数量
     */
    private Integer batchCount;
    /**
     * 商品数量
     */
    private Integer goodsCount;

    public Integer getBatchCount() {
        return batchCount;
    }

    public void setBatchCount(Integer batchCount) {
        this.batchCount = batchCount;
    }

    public Integer getGoodsCount() {
        return goodsCount;
    }

    public void setGoodsCount(Integer goodsCount) {
        this.goodsCount = goodsCount;
    }

}
