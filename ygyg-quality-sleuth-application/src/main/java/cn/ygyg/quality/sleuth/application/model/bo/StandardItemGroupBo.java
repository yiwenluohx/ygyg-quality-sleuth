package cn.ygyg.quality.sleuth.application.model.bo;

import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/8 11:26
 * @menu
 */
public class StandardItemGroupBo {
    @ApiModelProperty(value = "项分组")
    private String itemGroup;
    @ApiModelProperty(value = "标准项集合")
    private List<StandardItemBo> standardItemVoList;

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public List<StandardItemBo> getStandardItemVoList() {
        return standardItemVoList;
    }

    public void setStandardItemVoList(List<StandardItemBo> standardItemVoList) {
        this.standardItemVoList = standardItemVoList;
    }
}
