package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 15:53
 * @menu
 */
public class CheckFileItemVo implements Serializable {
    /**
     * 文件控制标准项主键
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件控制标准项主键")
    private Long fileStandardItemId;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "项名称")
    private String itemName;
    /**
     * 项分组
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "项名称")
    private String itemGroup;
    /**
     * 标准分类：0：技术质量标准 1检测环境标准
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "标准分类：0：技术质量标准 1检测环境标准")
    private Integer standardClassify;
    /**
     * 指标对象
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "指标对象")
    private Integer targetObjectType;
    /**
     * 检测内容
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "检测内容")
    private Integer checkContentType;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "唯一类目编码")
    private String categoryUniqueCode;
    private String categoryPathName;
    /**
     * 质量文件控制标准项配置主键
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "质量文件控制标准项配置主键")
    private Long fileStandardItemSettingId;
    /**
     * 值域类型 0未知 1通用标准 2属性
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "值域类型 0未知 1通用标准 2属性")
    private Integer computeType;
    /**
     * 标准值类型:0定量,1定性,2枚举,3判断
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "标准值类型:0定量,1定性,2枚举,3判断")
    private Integer standardType;
    /**
     * 定量标准详情
     */
    @ApiModelProperty(value = "定量标准详情")
    private StandardRationSetting standardRationSetting;
    /**
     * 定量非标准详情
     */
    @ApiModelProperty(value = "定量非标准详情")
    private AttrSetRationSetting attrSetRationSetting;
    /**
     * 定性
     */
    @ApiModelProperty(value = "定性")
    private QualitativeSetting qualitativeSetting;

    /**
     * 枚举
     */
    @ApiModelProperty(value = "枚举")
    private EnumsSetting enumsSetting;


    /**
     * 结果判定
     */
    @ApiModelProperty(value = "结果判定")
    private JudgeSetting judgeSetting;

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = itemGroup;
    }

    public Long getFileStandardItemId() {
        return fileStandardItemId;
    }

    public void setFileStandardItemId(Long fileStandardItemId) {
        this.fileStandardItemId = fileStandardItemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryPathName() {
        return categoryPathName;
    }

    public void setCategoryPathName(String categoryPathName) {
        this.categoryPathName = categoryPathName;
    }

    public Long getFileStandardItemSettingId() {
        return fileStandardItemSettingId;
    }

    public void setFileStandardItemSettingId(Long fileStandardItemSettingId) {
        this.fileStandardItemSettingId = fileStandardItemSettingId;
    }

    public Integer getComputeType() {
        return computeType;
    }

    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }

    public Integer getStandardType() {
        return standardType;
    }

    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    public StandardRationSetting getStandardRationSetting() {
        return standardRationSetting;
    }

    public void setStandardRationSetting(StandardRationSetting standardRationSetting) {
        this.standardRationSetting = standardRationSetting;
    }

    public AttrSetRationSetting getAttrSetRationSetting() {
        return attrSetRationSetting;
    }

    public void setAttrSetRationSetting(AttrSetRationSetting attrSetRationSetting) {
        this.attrSetRationSetting = attrSetRationSetting;
    }

    public QualitativeSetting getQualitativeSetting() {
        return qualitativeSetting;
    }

    public void setQualitativeSetting(QualitativeSetting qualitativeSetting) {
        this.qualitativeSetting = qualitativeSetting;
    }

    public EnumsSetting getEnumsSetting() {
        return enumsSetting;
    }

    public void setEnumsSetting(EnumsSetting enumsSetting) {
        this.enumsSetting = enumsSetting;
    }

    public JudgeSetting getJudgeSetting() {
        return judgeSetting;
    }

    public void setJudgeSetting(JudgeSetting judgeSetting) {
        this.judgeSetting = judgeSetting;
    }
}
