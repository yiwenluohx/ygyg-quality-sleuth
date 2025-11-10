package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 质量标准 质量标准项（平台运营）
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/12 13:54
 * @menu 质量标准 质量标准项（平台运营）
 */
public class PlatformStandardItemVo implements Serializable {
    /**
     * 文件控制标准项主键
     */
    @ApiModelProperty(value = "文件控制标准项主键")
    private Long platformStandardItemId;
    /**
     * 文件标准项ID
     */
    @ApiModelProperty(value = "文件标准项ID")
    private Long fileStandardItemId;
    /**
     * 依据文件主键
     */
    @ApiModelProperty(value = "依据文件主键")
    private Long checkFileId;
    /**
     * 文件编号
     */
    @ApiModelProperty(value = "文件编号")
    private String fileNo;
    /**
     * 依据文件名称
     */
    @ApiModelProperty(value = "依据文件名称")
    private String fileName;
    /**
     * 项名称
     */
    @ApiModelProperty(value = "项名称")
    private String itemName;
    /**
     * 项分组
     */
    @ApiModelProperty(value = "项分组")
    private String itemGroup;
    /**
     * 标准分类：0：技术质量标准 1检测环境标准
     */
    @ApiModelProperty(value = "标准分类：0技术质量标准 1检测环境标准")
    private Integer standardClassify;
    /**
     * 指标对象
     */
    @ApiModelProperty(value = "指标对象：0原材 1成品 2工艺 3包装 4其他")
    private Integer targetObjectType;
    /**
     * 检测内容
     */
    @ApiModelProperty(value = "检测内容：0外观检测 1尺寸检测 2性能检测")
    private Integer checkContentType;
    /**
     * 质检标准信息
     */
    @ApiModelProperty(value = "质检标准项信息")
    private PlatformStandardSettingVo standardSetting;
    /**
     * 标准值依据
     */
    @ApiModelProperty(value = "标准值依据：0引用 2参考 3自定义")
    private Integer valueSourceType;

    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }

    public Long getFileStandardItemId() {
        return fileStandardItemId;
    }

    public void setFileStandardItemId(Long fileStandardItemId) {
        this.fileStandardItemId = fileStandardItemId;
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

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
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

    public Integer getCheckContentType() {
        return checkContentType;
    }

    public void setCheckContentType(Integer checkContentType) {
        this.checkContentType = checkContentType;
    }

    public PlatformStandardSettingVo getStandardSetting() {
        return standardSetting;
    }

    public void setStandardSetting(PlatformStandardSettingVo standardSetting) {
        this.standardSetting = standardSetting;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
    }
}
