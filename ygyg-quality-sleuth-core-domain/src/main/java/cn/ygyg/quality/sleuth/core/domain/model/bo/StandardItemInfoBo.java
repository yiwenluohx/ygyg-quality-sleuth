package cn.ygyg.quality.sleuth.core.domain.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/29 18:53
 * @menu
 */
public class StandardItemInfoBo {
    /**
     * 平台质量控制标准项主键
     */
    private Long platformStandardItemId;
    /**
     * 项唯一code
     */
    private String itemUniqueCode;
    /**
     * 标准项name
     */
    private String standardItemName;
    /**
     * 项分组name
     */
    private String itemGroup;

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }

    public String getItemUniqueCode() {
        return itemUniqueCode;
    }

    public void setItemUniqueCode(String itemUniqueCode) {
        this.itemUniqueCode = itemUniqueCode;
    }

    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }
}
