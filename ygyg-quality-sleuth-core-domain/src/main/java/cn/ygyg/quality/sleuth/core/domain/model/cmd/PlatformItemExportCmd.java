package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台标准导出参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/1/4 13:57
 */
public class PlatformItemExportCmd implements Serializable {
    /**
     * 平台质量控制标准ID
     */
    @ApiModelProperty(value = "平台质量控制标准ID")
    @NotNull(message = "平台标准id必传")
    private Long platformStandardId;
    /**
     * 质检项名称
     */
    @ApiModelProperty(value = "质标项名称")
    private String itemName;

    /**
     * 指控项组
     */
    @ApiModelProperty(value = "质控项组")
    private String itemGroup;

    /**
     * 标准分类
     */
    @ApiModelProperty(value = "标准分类")
    private String standardClassify;

    /**
     * 指标对象
     */
    @ApiModelProperty(value = "指标对象")
    private String targetObjectType;

    /**
     * 值依据类型 0引用 1参考 2自定义
     */
    @ApiModelProperty(value = "标准值依据")
    private String valueSourceType;

    @ApiModelProperty(value = "文件id")
    private String checkFileId;

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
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

    public String getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(String standardClassify) {
        this.standardClassify = standardClassify;
    }

    public String getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(String targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    public String getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(String valueSourceType) {
        this.valueSourceType = valueSourceType;
    }

    public String getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(String checkFileId) {
        this.checkFileId = checkFileId;
    }
}
