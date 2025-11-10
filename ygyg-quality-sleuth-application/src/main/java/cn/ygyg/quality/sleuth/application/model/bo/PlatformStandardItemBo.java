package cn.ygyg.quality.sleuth.application.model.bo;

import io.swagger.annotations.ApiModelProperty;

import javax.persistence.Column;
import java.io.Serializable;
import java.util.List;

/**
 * 质量标准项
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/12 14:27
 * @menu 质量标准项
 */
public class PlatformStandardItemBo implements Serializable {
    /**
     * 文件控制标准项主键
     */
    private Long platformStandardItemId;
    /**
     * 文件控制标准项主键
     */
    private Long fileStandardItemId;
    /**
     * 依据文件主键
     */
    private Long checkFileId;
    /**
     * 文件编号
     */
    private String fileNo;
    /**
     * 依据文件名称
     */
    private String fileName;
    /**
     * 项名称
     */
    private String itemName;
    /**
     * 项分组
     */
    private String itemGroup;
    /**
     * 标准分类：0：技术质量标准 1检测环境标准
     */
    private Integer standardClassify;
    /**
     * 指标对象
     */
    private Integer targetObjectType;
    /**
     * 检测内容
     */
    private Integer checkContentType;
    /**
     * 质检标准信息
     */
    private PlatformStandardSettingBo standardSetting;
    /**
     * 标准值依据
     */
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

    public PlatformStandardSettingBo getStandardSetting() {
        return standardSetting;
    }

    public void setStandardSetting(PlatformStandardSettingBo standardSetting) {
        this.standardSetting = standardSetting;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
    }
}
