package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;
import java.util.List;

/**
 * 商品信息
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/7/18 13:41
 * @menu 商品信息
 */
public class GoodsDetailDto implements Serializable {

    /**
     * 商品id
     */
    private Long goodsId;
    /**
     * 商品名称
     */
    private String goodsName;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 商品类型
     */
    private Integer goodsType;
    /**
     * 是否临时商品
     */
    private Boolean temGoodsFlag;
    /**
     * 类目id
     */
    private Long categoryId;
    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;
    /**
     * 类目code
     */
    private String categoryCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 状态
     */
    private Integer state;
    /**
     * 属性值信息
     */
    private List<AttrInfo> dictAttrDtoList;

    /**
     * Gets the value of goodsId. *
     *
     * @return the value of goodsId
     */
    public Long getGoodsId() {
        return goodsId;
    }

    /**
     * Sets the goodsId.
     *
     * <p>You can use getGoodsId() to get the value of goodsId</p>
     *
     * @param goodsId goodsId
     */
    public void setGoodsId(Long goodsId) {
        this.goodsId = goodsId;
    }

    /**
     * Gets the value of goodsName. *
     *
     * @return the value of goodsName
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * Sets the goodsName.
     *
     * <p>You can use getGoodsName() to get the value of goodsName</p>
     *
     * @param goodsName goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    /**
     * Gets the value of goodsCode. *
     *
     * @return the value of goodsCode
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the goodsCode.
     *
     * <p>You can use getGoodsCode() to get the value of goodsCode</p>
     *
     * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    /**
     * Gets the value of goodsType. *
     *
     * @return the value of goodsType
     */
    public Integer getGoodsType() {
        return goodsType;
    }

    /**
     * Sets the goodsType.
     *
     * <p>You can use getGoodsType() to get the value of goodsType</p>
     *
     * @param goodsType goodsType
     */
    public void setGoodsType(Integer goodsType) {
        this.goodsType = goodsType;
    }

    /**
     * Gets the value of temGoodsFlag. *
     *
     * @return the value of temGoodsFlag
     */
    public Boolean getTemGoodsFlag() {
        return temGoodsFlag;
    }

    /**
     * Sets the temGoodsFlag.
     *
     * <p>You can use getTemGoodsFlag() to get the value of temGoodsFlag</p>
     *
     * @param temGoodsFlag temGoodsFlag
     */
    public void setTemGoodsFlag(Boolean temGoodsFlag) {
        this.temGoodsFlag = temGoodsFlag;
    }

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
     * <p>You can use getCategoryId() to get the value of categoryId</p>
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
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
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
     * <p>You can use getCategoryCode() to get the value of categoryCode</p>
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
     * <p>You can use getCategoryName() to get the value of categoryName</p>
     *
     * @param categoryName categoryName
     */
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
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
     * <p>You can use getState() to get the value of state</p>
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }

    /**
     * Gets the value of dictAttrDtoList. *
     *
     * @return the value of dictAttrDtoList
     */
    public List<AttrInfo> getDictAttrDtoList() {
        return dictAttrDtoList;
    }

    /**
     * Sets the dictAttrDtoList.
     *
     * <p>You can use getDictAttrDtoList() to get the value of dictAttrDtoList</p>
     *
     * @param dictAttrDtoList dictAttrDtoList
     */
    public void setDictAttrDtoList(List<AttrInfo> dictAttrDtoList) {
        this.dictAttrDtoList = dictAttrDtoList;
    }

    public static class AttrInfo implements Serializable{
        /**
         * 属性id
         */
        private Long attrId;
        /**
         * 属性名称
         */
        private String attrName;
        /**
         * 属性类型
         */
        private String attrType;


        private List<AttrValueInfo> dictAttrValueDtoList;

        /**
         * Gets the value of attrId. *
         *
         * @return the value of attrId
         */
        public Long getAttrId() {
            return attrId;
        }

        /**
         * Sets the attrId.
         *
         * <p>You can use getAttrId() to get the value of attrId</p>
         *
         * @param attrId attrId
         */
        public void setAttrId(Long attrId) {
            this.attrId = attrId;
        }

        /**
         * Gets the value of attrName. *
         *
         * @return the value of attrName
         */
        public String getAttrName() {
            return attrName;
        }

        /**
         * Sets the attrName.
         *
         * <p>You can use getAttrName() to get the value of attrName</p>
         *
         * @param attrName attrName
         */
        public void setAttrName(String attrName) {
            this.attrName = attrName;
        }

        /**
         * Gets the value of attrType. *
         *
         * @return the value of attrType
         */
        public String getAttrType() {
            return attrType;
        }

        /**
         * Sets the attrType.
         *
         * <p>You can use getAttrType() to get the value of attrType</p>
         *
         * @param attrType attrType
         */
        public void setAttrType(String attrType) {
            this.attrType = attrType;
        }

        /**
         * Gets the value of dictAttrValueDtoList. *
         *
         * @return the value of dictAttrValueDtoList
         */
        public List<AttrValueInfo> getDictAttrValueDtoList() {
            return dictAttrValueDtoList;
        }

        /**
         * Sets the dictAttrValueDtoList.
         *
         * <p>You can use getDictAttrValueDtoList() to get the value of dictAttrValueDtoList</p>
         *
         * @param dictAttrValueDtoList dictAttrValueDtoList
         */
        public void setDictAttrValueDtoList(List<AttrValueInfo> dictAttrValueDtoList) {
            this.dictAttrValueDtoList = dictAttrValueDtoList;
        }
    }


    public static class AttrValueInfo implements Serializable{
        /**
         * 属性值id
         */
        private Long attrValueId;
        /**
         * 属性值名称
         */
        private String attrValueName;

        /**
         * Gets the value of attrValueId. *
         *
         * @return the value of attrValueId
         */
        public Long getAttrValueId() {
            return attrValueId;
        }

        /**
         * Sets the attrValueId.
         *
         * <p>You can use getAttrValueId() to get the value of attrValueId</p>
         *
         * @param attrValueId attrValueId
         */
        public void setAttrValueId(Long attrValueId) {
            this.attrValueId = attrValueId;
        }

        /**
         * Gets the value of attrValueName. *
         *
         * @return the value of attrValueName
         */
        public String getAttrValueName() {
            return attrValueName;
        }

        /**
         * Sets the attrValueName.
         *
         * <p>You can use getAttrValueName() to get the value of attrValueName</p>
         *
         * @param attrValueName attrValueName
         */
        public void setAttrValueName(String attrValueName) {
            this.attrValueName = attrValueName;
        }
    }
}
