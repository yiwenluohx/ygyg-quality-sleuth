package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;


/**标准项详情出参
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/14 13:46
 * @menu
 */
public class StandardItemDetailVo implements Serializable {
    /**
     * 平台质量控制标准项主键
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "平台质量控制标准项主键")
    private Long platformStandardItemId;
    @ApiModelProperty(value = "唯一类目编码")
    private String categoryUniqueCode;
    /**
     * 类目名称路径
     */
    private String categoryNamePath;
    /**
     * 项名称
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "项名称")
    private String itemName;
    /**
     * 项唯一code
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "项唯一code")
    private String itemUniqueCode;
    /**
     * 质量依据文件主键
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "质量依据文件主键")
    private Long checkFileId;
    /**
     * 文件编号
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件编号")
    private String fileNo;
    /**
     * 文件名称
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "文件名称")
    private String fileName;

    /**
     * 指标类型：0：技术质量标准 1检测环境标准
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "指标类型：0：技术质量标准 1检测环境标准")
    private Integer standardClassify;
    /**
     * 值依据类型 0引用 1参考 2自定义
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "值依据类型 0引用 1参考 2自定义")
    private Integer valueSourceType;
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
     * 平台质量控制标准项配置主见
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "平台质量控制标准项配置主见")
    private Long platformStandardItemSettingId;
    /**
     * 标准值类型:0定量,1定性,2枚举,3判断
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "标准值类型:0定量,1定性,2枚举,3判断")
    private Integer standardType;
    private String standardTypeName;
    /**
     * 值域类型 0未知 1通用标准 2属性
     * Code generator automatic generation
     */
    @ApiModelProperty(value = "值域类型 0未知 1通用标准 2属性")
    private Integer computeType;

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

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public Long getPlatformStandardItemId() {
        return platformStandardItemId;
    }

    public void setPlatformStandardItemId(Long platformStandardItemId) {
        this.platformStandardItemId = platformStandardItemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemUniqueCode() {
        return itemUniqueCode;
    }

    public void setItemUniqueCode(String itemUniqueCode) {
        this.itemUniqueCode = itemUniqueCode;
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

    public Integer getStandardClassify() {
        return standardClassify;
    }

    public void setStandardClassify(Integer standardClassify) {
        this.standardClassify = standardClassify;
    }

    public Integer getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(Integer valueSourceType) {
        this.valueSourceType = valueSourceType;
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

    public Long getPlatformStandardItemSettingId() {
        return platformStandardItemSettingId;
    }

    public void setPlatformStandardItemSettingId(Long platformStandardItemSettingId) {
        this.platformStandardItemSettingId = platformStandardItemSettingId;
    }

    public Integer getStandardType() {
        return standardType;
    }

    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    public String getStandardTypeName() {
        return standardTypeName;
    }

    public void setStandardTypeName(String standardTypeName) {
        this.standardTypeName = standardTypeName;
    }

    public Integer getComputeType() {
        return computeType;
    }

    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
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
