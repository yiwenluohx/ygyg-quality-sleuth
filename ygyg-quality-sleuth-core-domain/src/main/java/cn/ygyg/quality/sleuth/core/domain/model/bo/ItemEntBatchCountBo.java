package cn.ygyg.quality.sleuth.core.domain.model.bo;

/**
 * 按照质检项统计不合格的数量
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/2/23 15:52
 */
public class ItemEntBatchCountBo extends EntBatchCountBo{
    /**
     * 质检项
     */
    private String itemName;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
}
