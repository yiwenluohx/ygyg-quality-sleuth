package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 13:56
 * @menu
 */
public class SingleDetailParam extends PagerModel {
    /**
     * ennCode
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 商品编码
     */
    private String goodsCode;

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }
}
