package cn.ygyg.quality.sleuth.core.domain.model.cmd;

/**
 * 质控检测按天统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/18 19:34
 */
public class DayItemStatisticsCmd extends CheckItemErrorBaseCmd {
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
