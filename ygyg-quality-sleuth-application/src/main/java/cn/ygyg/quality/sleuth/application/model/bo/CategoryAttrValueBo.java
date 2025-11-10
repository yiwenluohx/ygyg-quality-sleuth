package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 类目属性值信息
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/7/19 17:56
 * @menu 类目属性值信息
 */
public class CategoryAttrValueBo implements Serializable {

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
