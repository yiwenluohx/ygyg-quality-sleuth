package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/8 11:26
 * @menu
 */
public class StandardItemGroupVo {
    @ApiModelProperty(value = "项分组")
    private String itemGroup;
    @ApiModelProperty(value = "标准项集合")
    private List<StandardItemVo> standardItemVoList;

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public List<StandardItemVo> getStandardItemVoList() {
        return standardItemVoList;
    }

    public void setStandardItemVoList(List<StandardItemVo> standardItemVoList) {
        this.standardItemVoList = standardItemVoList;
    }
}
