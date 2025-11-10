package cn.ygyg.quality.sleuth.core.domain.model.itemsetting;

import java.io.Serializable;

/**
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/21 下午2:40
 * @menu
 */
public class CheckAttrUUID implements Serializable {

    /**
     * 组合名称
     */
    private String attrSetName;


    /**
     * uuid
     */
    private String attrSetUUID;

    public String getAttrSetName() {
        return attrSetName;
    }

    public void setAttrSetName(String attrSetName) {
        this.attrSetName = attrSetName;
    }

    public String getAttrSetUUID() {
        return attrSetUUID;
    }

    public void setAttrSetUUID(String attrSetUUID) {
        this.attrSetUUID = attrSetUUID;
    }
}
