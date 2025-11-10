package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 存在数值类型的检测值和该项下存在的商品
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/21 15:29
 * @menu 存在数值类型的检测值和该项下存在的商品
 */
public class CheckItemGoodsNameBo implements Serializable {

    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 商品Code
     */
    private String goodsCode;

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

}
