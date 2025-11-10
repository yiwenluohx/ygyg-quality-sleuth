package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 质量标准项列表 传参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/12 14:46
 * @menu 平台质量标准项列表 传参
 */
public class StandardItemQueryCmd extends PagerModel implements Serializable {
    /**
     * 平台标准唯一code
     */
    private String platformStandardUniqueCode;
    /**
     * 平台质量控制标准ID
     */
    private Long platformStandardId;
    /**
     * 质检项名称
     */
    private String itemName;
    /**
     * 指控项组
     */
    private String itemGroup;
    /**
     * 版本号
     */
    private Integer dateVersion;
    /**
     * 标准分类
     */
    private Integer standardClassify;

    /**
     * 指标对象
     */
    private Integer targetObjectType;

    /**
     * 依据文件主键ID
     */
    private Long checkFileId;

    /**
     * 标准值依据
     */
    private Integer valueSourceType;
    /**
     * 文件编码
     */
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

    public Long getCheckFileId() {
        return checkFileId;
    }

    public void setCheckFileId(Long checkFileId) {
        this.checkFileId = checkFileId;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
    }

    public String getFileNo() {
        return fileNo;
    }

    public void setFileNo(String fileNo) {
        this.fileNo = fileNo;
    }
}
