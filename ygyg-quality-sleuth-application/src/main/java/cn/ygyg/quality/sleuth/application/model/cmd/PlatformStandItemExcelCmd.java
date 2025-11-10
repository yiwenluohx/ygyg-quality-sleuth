package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.common.enums.CheckNumRuleEnum;
import cn.ygyg.quality.sleuth.common.enums.EnumCheckNumRuleEnum;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import org.springframework.util.StringUtils;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 *
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/14 15:15
 */
public class PlatformStandItemExcelCmd implements Serializable {

    @ExcelProperty(index = 0,value = "指标项名称")
    private String itemName;

    @ExcelProperty(index = 1,value = "指标项分组")
    private String itemGroup;
    /**
     * 标准分类：0：技术质量标准，1：环境检测标准
     */
    @ExcelProperty(index = 2,value = "指标类型")
    private String standardClassify;
    /**
     * 质检项分类 ：YJ("原材", 0),("成品", 1),GY("工艺", 2),BZ("包装", 3),QT("其他", 4),
     */
    @ExcelProperty(index = 3,value = "指标对象")
    private String targetObjectType;

    /**
     * 检测内容：WG (0, "外观检测"),CC(1, "尺寸检测"),XN(2, "性能检测"),
     */
    @ExcelProperty(index = 4,value = "检测内容")
    private String checkContentType;

    @ExcelProperty(index = 5,value = "标准值依据")
    private String valueSourceType;

    /**
     * 标准类型:RATION(0, "定量/区间"),PROPERTY(1, "定性"),ENUMS(2,"枚举"),YES_NO(3,"判断")
     */
    @ExcelProperty(index = 6,value = "标准数据类型")
    private String standardType;

    @ExcelProperty(index = 7,value = "是否区分商品规格")
    private String computeType;

    @ExcelProperty(index = 8,value = "数据单位")
    private String dataUnitName;

    @ExcelProperty(index = 9,value = "最大值")
    private String max;

    @ExcelProperty(index = 10,value = "是否包含最大值")
    private String maxBorder;

    @ExcelProperty(index = 11,value = "最小值")
    private String min;

    @ExcelProperty(index = 12,value = "是否包含最小值")
    private String minBorder;

    @ExcelProperty(index = 13,value = "枚举值")
    private String enumValue;

    @ExcelProperty(index = 14,value = "判定")
    private String judgeValue;

    @ExcelProperty(index = 15,value = "定性描述")
    private String qualitativeValue;

    /**
     * 单位
     */
    @ExcelIgnore
    private String dataUnit;

    public String getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(String itemGroup) {
        this.itemGroup = StringUtils.isEmpty(itemGroup)?itemGroup:itemGroup.trim();
    }

    public String getDataUnit() {
        return dataUnit;
    }

    public void setDataUnit(String dataUnit) {
        this.dataUnit = dataUnit;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = StringUtils.isEmpty(itemName)?itemName:itemName.trim();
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

    public String getCheckContentType() {
        return checkContentType;
    }

    public void setCheckContentType(String checkContentType) {
        this.checkContentType = checkContentType;
    }

    public String getValueSourceType() {
        return valueSourceType;
    }

    public void setValueSourceType(String valueSourceType) {
        this.valueSourceType = valueSourceType;
    }

    public String getStandardType() {
        return standardType;
    }

    public void setStandardType(String standardType) {
        this.standardType = standardType;
    }

    public String getComputeType() {
        return computeType;
    }

    public void setComputeType(String computeType) {
        this.computeType = computeType;
    }

    public String getDataUnitName() {
        return dataUnitName;
    }

    public void setDataUnitName(String dataUnitName) {
        this.dataUnitName = dataUnitName;
    }

    public String getMax() {
        return max;
    }

    public void setMax(String max) {
        this.max = max;
    }

    public String getMaxBorder() {
        return maxBorder;
    }

    public void setMaxBorder(String maxBorder) {
        this.maxBorder = maxBorder;
    }

    public String getMin() {
        return min;
    }

    public void setMin(String min) {
        this.min = min;
    }

    public String getMinBorder() {
        return minBorder;
    }

    public void setMinBorder(String minBorder) {
        this.minBorder = minBorder;
    }

    public String getEnumValue() {
        return enumValue;
    }

    public void setEnumValue(String enumValue) {
        this.enumValue = enumValue;
    }

    public String getJudgeValue() {
        return judgeValue;
    }

    public void setJudgeValue(String judgeValue) {
        this.judgeValue = judgeValue;
    }

    public String getQualitativeValue() {
        return qualitativeValue;
    }

    public void setQualitativeValue(String qualitativeValue) {
        this.qualitativeValue = qualitativeValue;
    }


    public Setting getSetting(){
        if(Objects.equals(standardType, String.valueOf(StandardTypeEnum.RATION.getType()))){
            StandardRationSetting standardRationSetting = new StandardRationSetting();
            standardRationSetting.setDataUnit(dataUnit);
            standardRationSetting.setDataUnitName(dataUnitName);
            //添加规则范围默认值
            standardRationSetting.setCheckNumRule(CheckNumRuleEnum.ANY_ITEM.getCode());
            RationRuleSetting rationRuleSetting = new RationRuleSetting();
            if(!StringUtils.isEmpty(max)){
                rationRuleSetting.setMax(new BigDecimal(max));
                rationRuleSetting.setMaxBorder(Objects.equals(maxBorder,"是")?1:0);
            }
            if(!StringUtils.isEmpty(min)){
                rationRuleSetting.setMin(new BigDecimal(min));
                rationRuleSetting.setMinBorder(Objects.equals(minBorder,"是")?1:0);
            }
            standardRationSetting.setSetting(rationRuleSetting);
            return standardRationSetting;
        }else if(Objects.equals(standardType,String.valueOf(StandardTypeEnum.PROPERTY.getType()))){
            QualitativeSetting qualitativeSetting = new QualitativeSetting();
            qualitativeSetting.setDesc(qualitativeValue);
            return qualitativeSetting;
        }else if(Objects.equals(standardType,String.valueOf(StandardTypeEnum.YES_NO.getType()))){
            JudgeSetting judgeSetting = new JudgeSetting();
            judgeSetting.setJudgeValue(Integer.valueOf(judgeValue));
            return judgeSetting;
        }else if(Objects.equals(standardType,String.valueOf(StandardTypeEnum.ENUMS.getType()))){
            EnumsSetting enumsSetting = new EnumsSetting();
            //添加规则范围默认值
            enumsSetting.setCheckNumRule(EnumCheckNumRuleEnum.ANY_ITEM.getCode());
            enumsSetting.setEnums(Arrays.stream(enumValue.split(",|，")).collect(Collectors.toList()));
            return enumsSetting;
        }
        return null;

    }

}
