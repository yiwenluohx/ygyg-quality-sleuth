package cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage;

import java.io.Serializable;
import java.util.List;

/**
 * 质控项检测参数（质检）
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/17 10:09
 */
public class ItemCountCmd extends ItemErrorCountCmd implements Serializable {
    /**
     * 质控项名称
     */
    private List<String> itemNameList;

    public List<String> getItemNameList() {
        return itemNameList;
    }

    public void setItemNameList(List<String> itemNameList) {
        this.itemNameList = itemNameList;
    }
}
