package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 异常质控项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/17 15:46
 */
public class ErrorItemInfoBo implements Serializable {

    /**
     * 质控项
     */
    private String itemName;
    /**
     * 场景
     */
    private Integer sceneType;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getSceneType() {
        return sceneType;
    }

    public void setSceneType(Integer sceneType) {
        this.sceneType = sceneType;
    }
}
