package cn.ygyg.quality.sleuth.core.domain.model;


import javax.validation.constraints.NotNull;

/**
 * ClassName: CategoryAttr
 * Description: 商品属性值组合
 * Author: songdi
 * Date: 2021/12/20 下午2:12
 * History:
 * <author>          <time>          <version>          <desc>
 * songdi            2021/12/20          1.0              商品属性值组合
 */
public class CategoryAttr {

    /**
     * 项
     */
    @NotNull
    private String attrItem;


    /**
     * 值
     */
    @NotNull
    private String attrItemValue;

    public String getAttrItem() {
        return attrItem;
    }

    public void setAttrItem(String attrItem) {
        this.attrItem = attrItem;
    }

    public String getAttrItemValue() {
        return attrItemValue;
    }

    public void setAttrItemValue(String attrItemValue) {
        this.attrItemValue = attrItemValue;
    }

    public CategoryAttr(String attrItem, String attrItemValue) {
        this.attrItem = attrItem;
        this.attrItemValue = attrItemValue;
    }

    public CategoryAttr() {
    }
}
