package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 商品信息
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/21 17:00
 */
public class GoodsInfoBo implements Serializable {

    private String goodsCode;

    private String goodsName;

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }
}
