package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 数字文件指标项导出参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/1/3 18:12
 */
public class FileItemExportCmd implements Serializable {

    @NotNull(message = "文件id必传")
    @ApiModelProperty("文件id")
    private Long checkFileId;
    @ApiModelProperty("指标项名称")
    private String itemName;
    @ApiModelProperty("指标项分组")
    private String itemGroup;
    @ApiModelProperty("指标对象")
    private String targetObjectType;
    @ApiModelProperty("标准分类")
    private String standardClassify;
    @ApiModelProperty("检测内容")
    private String checkContentType;

    public String getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(String standardClassify) {
        this.standardClassify = standardClassify;
    }

    public String getCheckContentType() {
        return checkContentType;
    }

    public void setCheckContentType(String checkContentType) {
        this.checkContentType = checkContentType;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public String getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(String targetObjectType) {
        this.targetObjectType = targetObjectType;
    }
}
