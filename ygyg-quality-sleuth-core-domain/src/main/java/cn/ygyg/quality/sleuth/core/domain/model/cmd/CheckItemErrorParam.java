package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 质控项检测
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 14:00
 */
public class CheckItemErrorParam extends CheckItemErrorBaseCmd implements Serializable {
    /**
     * 选择的质控项名称
     */
    private List<String> itemNames;

    public List<String> getItemNames() {
        return itemNames;
    }

    public void setItemNames(List<String> itemNames) {
        this.itemNames = itemNames;
    }
}
