package cn.ygyg.quality.sleuth.interfaces.model.vo;

import java.io.Serializable;
import java.util.List;

/**
 * 类目属性项信息
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/7/19 17:55
 * @menu 类目属性项信息
 */
public class CategoryAttrVo implements Serializable {

    /**
     * 属性项id
     */
    private Long attrId;

    /**
     * 属性名称
     */
    private String attrName;
    /**
     * 类目属性值列表
     */
    private List<CategoryAttrValueVo> attrValueList;

    /**
     * 类目属性值
     */
    public static class CategoryAttrValueVo {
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
         * <p>You can use getAttrValueId() to get the value of attrValueId</p >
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
         * <p>You can use getAttrValueName() to get the value of attrValueName</p >
         *
         * @param attrValueName attrValueName
         */
        public void setAttrValueName(String attrValueName) {
            this.attrValueName = attrValueName;
        }
    }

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
     * <p>You can use getAttrId() to get the value of attrId</p >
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
     * <p>You can use getAttrName() to get the value of attrName</p >
     *
     * @param attrName attrName
     */
    public void setAttrName(String attrName) {
        this.attrName = attrName;
    }

    /**
     * Gets the value of attrValueList. *
     *
     * @return the value of attrValueList
     */
    public List<CategoryAttrValueVo> getAttrValueList() {
        return attrValueList;
    }

    /**
     * Sets the attrValueList.
     *
     * <p>You can use getAttrValueList() to get the value of attrValueList</p >
     *
     * @param attrValueList attrValueList
     */
    public void setAttrValueList(List<CategoryAttrValueVo> attrValueList) {
        this.attrValueList = attrValueList;
    }
}
