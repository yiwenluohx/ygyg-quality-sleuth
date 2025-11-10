package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;
import java.util.List;

/**
 * 类目详细信息（包含属性项和属性值）
 *
 * @author G.X
 * @version 1.0.0
 * @date: 2022/7/19 17:56
 * @menu 类目详细信息（包含属性项和属性值）
 */
public class CategoryDetailBo extends CategoryBaseBo implements Serializable {

    /**
     * 类目属性项列表
     */
    private List<CategoryAttrBo> attrList;

    /**
     * Gets the value of attrList. *
     *
     * @return the value of attrList
     */
    public List<CategoryAttrBo> getAttrList() {
        return attrList;
    }

    /**
     * Sets the attrList.
     *
     * <p>You can use getAttrList() to get the value of attrList</p >
     *
     * @param attrList attrList
     */
    public void setAttrList(List<CategoryAttrBo> attrList) {
        this.attrList = attrList;
    }
}
