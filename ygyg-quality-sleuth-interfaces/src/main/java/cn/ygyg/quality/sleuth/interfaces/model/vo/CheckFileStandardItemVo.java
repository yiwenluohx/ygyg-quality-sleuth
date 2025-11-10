package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.application.model.bo.StandardSettingBo;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;

import java.io.Serializable;
import java.util.List;

/**
 * 文件指标项 前端出参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 19:06
 * @menu 文件指标项 前端出参
 */
public class CheckFileStandardItemVo implements Serializable {
    /**
     * 项数量
     */
    @ApiModelProperty(value = "项数量")
    private Integer itemCount;
    /**
     * 文件控制标准项主键
     */
    @ApiModelProperty(value = "文件控制标准项主键")
    private Long fileStandardItemId;
    /**
     * 依据文件主键
     */
    @ApiModelProperty(value = "依据文件主键")
    private Long checkFileId;
    /**
     * 项名称
     */
    @ApiModelProperty(value = "项名称")
    private String itemName;
    /**
     * 项分组
     */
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
    private StandardSettingVo standardSetting;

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

    public StandardSettingVo getStandardSetting() {
        return standardSetting;
    }

    public void setStandardSetting(StandardSettingVo standardSetting) {
        this.standardSetting = standardSetting;
    }
}
