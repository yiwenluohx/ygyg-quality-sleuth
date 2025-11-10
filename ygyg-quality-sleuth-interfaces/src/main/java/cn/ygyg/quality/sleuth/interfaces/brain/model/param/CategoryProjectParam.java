package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/12 16:39
 * @menu
 */
public class CategoryProjectParam extends PagerModel {
    /**
     * 类目code
     */
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}
