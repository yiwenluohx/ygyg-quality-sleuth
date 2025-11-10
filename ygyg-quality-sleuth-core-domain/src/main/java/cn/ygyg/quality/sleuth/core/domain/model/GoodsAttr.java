package cn.ygyg.quality.sleuth.core.domain.model;



import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * ClassName: CategoryAttr
 * Description: 商品属性值组合
 * Author: songdi
 * Date: 2021/12/20 下午2:12
 * History:
 * <author>          <time>          <version>          <desc>
 * songdi            2021/12/20          1.0              商品属性值组合
 */
public class GoodsAttr {

    private String goodsCode;
    private String goodsName;

    private List<CategoryAttr> attrs;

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

    public List<CategoryAttr> getAttrs() {
        return attrs;
    }

    public void setAttrs(List<CategoryAttr> attrs) {
        this.attrs = attrs;
    }
}
