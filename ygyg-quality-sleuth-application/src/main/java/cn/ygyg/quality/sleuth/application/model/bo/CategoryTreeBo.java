package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 类目树返回对象
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/7/20 09:45
 * @menu 类目树返回对象
 */
public class CategoryTreeBo implements Serializable {

    /**
     * 类目id
     */
    private Long categoryId;

    /**
     * 中台类目ID
     */
    private Long middlegroundCategoryId;

    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;

    /**
     * 类目编码
     */
    private String categoryCode;

    /**
     * 类目名称
     */
    private String categoryName;

    /**
     * 类目别名
     */
    private String categoryAliasName;

    /**
     * 排序号
     */
    private Integer sortNum;

    /**
     * 类目id路径
     */
    private String categoryIdPath;

    /**
     * 类目名称路径
     */
    private String categoryNamePath;

    /**
     * 类别级别
     */
    private Integer categoryLevel;

    /**
     * 是否是末级类目 1 - 是 2 - 否
     */
    private Integer leafFlag;

    /**
     * 父级类目ID
     */
    private Long parentCategoryId;

    /**
     * 状态
     */
    private Integer state;

    /**
     * 子类目数据
     */
    private List<CategoryTreeBo> children;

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
     * Gets the value of middlegroundCategoryId. *
     *
     * @return the value of middlegroundCategoryId
     */
    public Long getMiddlegroundCategoryId() {
        return middlegroundCategoryId;
    }

    /**
     * Sets the middlegroundCategoryId.
     *
     * <p>You can use getMiddlegroundCategoryId() to get the value of middlegroundCategoryId</p >
     *
     * @param middlegroundCategoryId middlegroundCategoryId
     */
    public void setMiddlegroundCategoryId(Long middlegroundCategoryId) {
        this.middlegroundCategoryId = middlegroundCategoryId;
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
     * Gets the value of categoryAliasName. *
     *
     * @return the value of categoryAliasName
     */
    public String getCategoryAliasName() {
        return categoryAliasName;
    }

    /**
     * Sets the categoryAliasName.
     *
     * <p>You can use getCategoryAliasName() to get the value of categoryAliasName</p >
     *
     * @param categoryAliasName categoryAliasName
     */
    public void setCategoryAliasName(String categoryAliasName) {
        this.categoryAliasName = categoryAliasName;
    }

    /**
     * Gets the value of sortNum. *
     *
     * @return the value of sortNum
     */
    public Integer getSortNum() {
        return sortNum;
    }

    /**
     * Sets the sortNum.
     *
     * <p>You can use getSortNum() to get the value of sortNum</p >
     *
     * @param sortNum sortNum
     */
    public void setSortNum(Integer sortNum) {
        this.sortNum = sortNum;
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
     * Gets the value of leafFlag. *
     *
     * @return the value of leafFlag
     */
    public Integer getLeafFlag() {
        return leafFlag;
    }

    /**
     * Sets the leafFlag.
     *
     * <p>You can use getLeafFlag() to get the value of leafFlag</p >
     *
     * @param leafFlag leafFlag
     */
    public void setLeafFlag(Integer leafFlag) {
        this.leafFlag = leafFlag;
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

    /**
     * Gets the value of state. *
     *
     * @return the value of state
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the state.
     *
     * <p>You can use getState() to get the value of state</p >
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }

    /**
     * Gets the value of children. *
     *
     * @return the value of children
     */
    public List<CategoryTreeBo> getChildren() {
        return children;
    }

    /**
     * Sets the children.
     *
     * <p>You can use getChildren() to get the value of children</p >
     *
     * @param children children
     */
    public void setChildren(List<CategoryTreeBo> children) {
        this.children = children;
    }
}
