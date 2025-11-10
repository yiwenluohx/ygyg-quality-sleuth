package cn.ygyg.quality.sleuth.application.model.bo;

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
public class CategoryAttrBo implements Serializable {

    /**
     * 属性项id
     */
    private Long attrId;

    /**
     * 属性名称
     */
    private String attrName;

    /**
     * 属性类型 1主 2附
     */
    private Integer attrType;

    /**
     * 类目属性值列表
     */
    private List<CategoryAttrValueBo> attrValueList;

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
     * Gets the value of attrType. *
     *
     * @return the value of attrType
     */
    public Integer getAttrType() {
        return attrType;
    }

    /**
     * Sets the attrType.
     *
     * <p>You can use getAttrType() to get the value of attrType</p >
     *
     * @param attrType attrType
     */
    public void setAttrType(Integer attrType) {
        this.attrType = attrType;
    }

    /**
     * Gets the value of attrValueList. *
     *
     * @return the value of attrValueList
     */
    public List<CategoryAttrValueBo> getAttrValueList() {
        return attrValueList;
    }

    /**
     * Sets the attrValueList.
     *
     * <p>You can use getAttrValueList() to get the value of attrValueList</p >
     *
     * @param attrValueList attrValueList
     */
    public void setAttrValueList(List<CategoryAttrValueBo> attrValueList) {
        this.attrValueList = attrValueList;
    }
}
