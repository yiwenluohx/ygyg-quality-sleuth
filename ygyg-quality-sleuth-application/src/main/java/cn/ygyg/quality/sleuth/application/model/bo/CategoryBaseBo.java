package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 10:47
 * @menu 类目基本信息
 */
public class CategoryBaseBo implements Serializable {

    /**
     * 平台类目id
     */
    private Long categoryId;

    /**
     * 平台类目唯一编码
     */
    private String categoryUniqueCode;

    /**
     * 平台类目名称
     */
    private String categoryName;

    /**
     * 平台类目编码
     */
    private String categoryCode;

    /**
     * 类目id路径
     */
    private String categoryIdPath;

    /**
     * 类目名称路径
     */
    private String categoryNamePath;

    /**
     * 类目级别
     */
    private Integer categoryLevel;

    /**
     * 父级类目ID
     */
    private Long parentCategoryId;

    /**
     * Gets the value of categoryId. *
     *
     * @return the value of categoryId
     */
    public Long getCategoryId() {
        return categoryId;
    }

    /**
     * Sets the categoryId.
     *
     * <p>You can use getCategoryId() to get the value of categoryId</p >
     *
     * @param categoryId categoryId
     */
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    /**
     * Gets the value of categoryUniqueCode. *
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode.
     *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p >
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of categoryName. *
     *
     * @return the value of categoryName
     */
    public String getCategoryName() {
        return categoryName;
    }

    /**
     * Sets the categoryName.
     *
     * <p>You can use getCategoryName() to get the value of categoryName</p >
     *
     * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    /**
     * Gets the value of categoryCode. *
     *
     * @return the value of categoryCode
     */
    public String getCategoryCode() {
        return categoryCode;
    }

    /**
     * Sets the categoryCode.
     *
     * <p>You can use getCategoryCode() to get the value of categoryCode</p >
     *
     * @param categoryCode categoryCode
     */
    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    /**
     * Gets the value of categoryIdPath. *
     *
     * @return the value of categoryIdPath
     */
    public String getCategoryIdPath() {
        return categoryIdPath;
    }

    /**
     * Sets the categoryIdPath.
     *
     * <p>You can use getCategoryIdPath() to get the value of categoryIdPath</p >
     *
     * @param categoryIdPath categoryIdPath
     */
    public void setCategoryIdPath(String categoryIdPath) {
        this.categoryIdPath = categoryIdPath;
    }

    /**
     * Gets the value of categoryNamePath. *
     *
     * @return the value of categoryNamePath
     */
    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    /**
     * Sets the categoryNamePath.
     *
     * <p>You can use getCategoryNamePath() to get the value of categoryNamePath</p >
     *
     * @param categoryNamePath categoryNamePath
     */
    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    /**
     * Gets the value of categoryLevel. *
     *
     * @return the value of categoryLevel
     */
    public Integer getCategoryLevel() {
        return categoryLevel;
    }

    /**
     * Sets the categoryLevel.
     *
     * <p>You can use getCategoryLevel() to get the value of categoryLevel</p >
     *
     * @param categoryLevel categoryLevel
     */
    public void setCategoryLevel(Integer categoryLevel) {
        this.categoryLevel = categoryLevel;
    }

    /**
     * Gets the value of parentCategoryId. *
     *
     * @return the value of parentCategoryId
     */
    public Long getParentCategoryId() {
        return parentCategoryId;
    }

    /**
     * Sets the parentCategoryId.
     *
     * <p>You can use getParentCategoryId() to get the value of parentCategoryId</p >
     *
     * @param parentCategoryId parentCategoryId
     */
    public void setParentCategoryId(Long parentCategoryId) {
        this.parentCategoryId = parentCategoryId;
    }
}
