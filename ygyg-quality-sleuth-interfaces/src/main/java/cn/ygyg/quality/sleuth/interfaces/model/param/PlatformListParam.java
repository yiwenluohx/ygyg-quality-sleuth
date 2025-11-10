package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 平台标准项列表 入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/13 14:16
 * @menu 平台标准项列表 入参
 */
public class PlatformListParam extends PagerModel implements Serializable {

    /**
     * 平台标准唯一code
     */
    @ApiModelProperty(value = "平台标准唯一code")
    private String platformStandardUniqueCode;
    /**
     * 平台质量控制标准ID
     */
    @ApiModelProperty(value = "平台质量控制标准ID")
    private Long platformStandardId;
    /**
     * 版本号
     */
    @ApiModelProperty(value = "版本号")
    private Integer dateVersion;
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
    private Integer standardClassify;

    /**
     * 指标对象
     */
    @ApiModelProperty(value = "指标对象")
    private Integer targetObjectType;

    /**
     * 值依据类型 0引用 1参考 2自定义
     */
    @ApiModelProperty(value = "标准值依据")
    private Integer valueSourceType;

    /**
     * 依据文件主键ID
     */
    @ApiModelProperty(value = "依据文件主键ID")
    private Long checkFileId;
    /**
     * 文件编号
     */
    @ApiModelProperty(value="文件编号")
    private String fileNo;

    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }

    public Long getPlatformStandardId() {
        return platformStandardId;
    }

    public void setPlatformStandardId(Long platformStandardId) {
        this.platformStandardId = platformStandardId;
    }

    public Integer getDateVersion() {
        return dateVersion;
    }

    public void setDateVersion(Integer dateVersion) {
        this.dateVersion = dateVersion;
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

    public Integer getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }

    public Integer getTargetObjectType() {
        return targetObjectType;
    }

    public void setTargetObjectType(Integer targetObjectType) {
        this.targetObjectType = targetObjectType;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
    }

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public String getFileNo() {
        return fileNo;
    }

    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
    }
}
