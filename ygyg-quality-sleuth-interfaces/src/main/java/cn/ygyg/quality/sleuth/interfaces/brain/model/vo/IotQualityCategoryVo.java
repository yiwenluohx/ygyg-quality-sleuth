package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/19 16:32
 * @menu
 */
public class IotQualityCategoryVo {
    private String categoryUniqueCode;
    private String categoryName;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
