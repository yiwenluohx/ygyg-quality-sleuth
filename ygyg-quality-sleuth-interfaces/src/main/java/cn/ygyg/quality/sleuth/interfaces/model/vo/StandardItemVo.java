package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/29 18:53
 * @menu
 */
public class StandardItemVo {
    @ApiModelProperty(value = "平台质量控制标准项主键")
    private Long platformStandardItemId;
    @ApiModelProperty(value = "项唯一code")
    private String itemUniqueCode;
    @ApiModelProperty(value = "标准项name")
    private String standardItemName;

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
