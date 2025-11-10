package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.util.List;

/**
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/13 下午2:27
 * @menu
 */
public class SupplierGoodsResDto implements Serializable {

    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 商品编码
     */
    private String goodsCode;
    /**
     * 单位名称
     */
    private String unitName;
    /**
     * 主要属性
     */
    private List<AttrDTO> mainAttr;
    /**
     * 次要属性
     */
    private List<AttrDTO> secondaryAttr;
    /**
     * 图片地址
     */
    private String imagePath;

    /**
     * 类目id
     */
    private Long categoryId;

    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 类目编码
     */
    private String categoryCode;

    /**
     * 类目唯一code
     */
    private String categoryUniqueCode;

    public SupplierGoodsResDto() {
    }

    public SupplierGoodsResDto(String goodsName, String goodsCode, String unitName, List<AttrDTO> mainAttr, List<AttrDTO> secondaryAttr, String categoryUniqueCode, String categoryName, String categoryCode, Long categoryId) {
        this.goodsName = goodsName;
        this.goodsCode = goodsCode;
        this.unitName = unitName;
        this.mainAttr = mainAttr;
        this.secondaryAttr = secondaryAttr;
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
        this.categoryUniqueCode = categoryUniqueCode;
        this.categoryId = categoryId;
    }

    /**
     * get
     *
     * @return
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * set
     *
     * @param goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    /**
     * get
     *
     * @return
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * set
     *
     * @param goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    /**
     * get
     *
     * @return
     */
    public List<AttrDTO> getMainAttr() {
        return mainAttr;
    }

    /**
     * set
     *
     * @param mainAttr
     */
    public void setMainAttr(List<AttrDTO> mainAttr) {
        this.mainAttr = mainAttr;
    }

    /**
     * get
     *
     * @return
     */
    public List<AttrDTO> getSecondaryAttr() {
        return secondaryAttr;
    }

    /**
     * set
     *
     * @param secondaryAttr
     */
    public void setSecondaryAttr(List<AttrDTO> secondaryAttr) {
        this.secondaryAttr = secondaryAttr;
    }

    /**
     * get
     *
     * @return
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * set
     *
     * @param imagePath
     */
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    /**
     * get
     *
     * @return
     */
    public String getUnitName() {
        return unitName;
    }

    /**
     * set
     *
     * @param unitName
     */
    public void setUnitName(String unitName) {
        this.unitName = unitName;
    }

    /**
     * Gets the value of categoryId.
     *
     * @return the value of categoryId
     */
    public Long getCategoryId() {
        return categoryId;
    }

    /**
     * Sets the categoryId. *
     * <p>You can use getCategoryId() to get the value of categoryId</p>
     * * @param categoryId categoryId
     */
    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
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
     * <p>You can use getCategoryName() to get the value of categoryName</p>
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
     * <p>You can use getCategoryCode() to get the value of categoryCode</p>
     *
     * @param categoryCode categoryCode
     */
    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    /**
     * Gets the value of categoryUniqueCode.
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode. *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     * * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}