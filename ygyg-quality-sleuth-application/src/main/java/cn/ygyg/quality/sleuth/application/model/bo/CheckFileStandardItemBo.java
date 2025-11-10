package cn.ygyg.quality.sleuth.application.model.bo;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;

import java.io.Serializable;

/**
 * 文件指标项
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 13:54
 * @menu 文件指标项
 */
public class CheckFileStandardItemBo implements Serializable {
    /**
     * 项数量
     */
    private Integer itemCount;
    /**
     * 文件控制标准项主键
     */
    private Long fileStandardItemId;
    /**
     * 依据文件主键
     */
    private Long checkFileId;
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
    private StandardSettingBo standardSetting;

    public Integer getItemCount() {
        return itemCount;
    }

    public void setItemCount(Integer itemCount) {
        this.itemCount = itemCount;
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

    public StandardSettingBo getStandardSetting() {
        return standardSetting;
    }

    public void setStandardSetting(StandardSettingBo standardSetting) {
        this.standardSetting = standardSetting;
    }
}
