package cn.ygyg.quality.sleuth.interfaces.model.param;



import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 下午2:35
 * @menu
 */
public class CategoryAttrParam {


    /**
     * 属性
     */
    @Valid
    @NotNull
    List<CategoryAttr> categoryAttrs;


    public List<CategoryAttr> getCategoryAttrs() {
        return categoryAttrs;
    }

    public void setCategoryAttrs(List<CategoryAttr> categoryAttrs) {
        this.categoryAttrs = categoryAttrs;
    }
}
