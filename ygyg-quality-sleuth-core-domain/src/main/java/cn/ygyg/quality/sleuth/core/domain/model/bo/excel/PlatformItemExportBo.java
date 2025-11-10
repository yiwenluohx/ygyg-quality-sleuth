package cn.ygyg.quality.sleuth.core.domain.model.bo.excel;

import cn.ygyg.quality.sleuth.common.enums.config.JudgeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 平台指标项导出对象
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/1/4 14:05
 */
public class PlatformItemExportBo implements Serializable {

    @ExcelProperty(index = 0,value = "指标项名称")
    public String itemName;

    @ExcelProperty(index = 1,value = "指标项分组")
    public String itemGroup;

    @ExcelProperty(index = 2,value = "指标类型")
    public String standardClassify;

    @ExcelProperty(index = 3,value = "指标对象")
    public String targetObjectType;

    @ExcelProperty(index = 4,value = "检测内容")
    public String checkContentType;

    @ExcelProperty(index = 5,value = "标准值依据")
    public String valueSourceType;

    @ExcelProperty(index = 6,value = "标准数据类型")
    public String standardType;

    @ExcelProperty(index = 7,value = "是否区分商品规格")
    public String computeType;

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


    @ExcelIgnore
    public String standardItemDetail;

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

    public String getStandardItemDetail() {
        return standardItemDetail;
    }

    public void setStandardItemDetail(String standardItemDetail) {
        this.standardItemDetail = standardItemDetail;
    }

    public void initSetting(){
        String standardType = getStandardType();
        String jsonString = getStandardItemDetail();
        if (Objects.equals(standardType, String.valueOf(StandardTypeEnum.RATION.getType()))) {
            StandardRationSetting standardRationSetting = JsonUtil.toBean(jsonString, StandardRationSetting.class);
            this.dataUnitName = standardRationSetting.getDataUnitName();
            RationRuleSetting ruleSetting = standardRationSetting.getSetting();
            BigDecimal maxBigDecimal = ruleSetting.getMax();
            BigDecimal minBigDecimal = ruleSetting.getMin();
            if (Objects.nonNull(maxBigDecimal)) {
                this.max = maxBigDecimal.toString();
                this.maxBorder = ruleSetting.getMaxBorder() == 1 ? "是" : "否";
            }
            if (Objects.nonNull(minBigDecimal)) {
                this.min = minBigDecimal.toString();
                this.minBorder = ruleSetting.getMinBorder() == 1 ? "是" : "否";
            }
        } else if (Objects.equals(standardType, String.valueOf(StandardTypeEnum.PROPERTY.getType()))) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(jsonString, QualitativeSetting.class);
            this.qualitativeValue = qualitativeSetting.getDesc();
        } else if (Objects.equals(standardType, String.valueOf(StandardTypeEnum.YES_NO.getType()))) {
            JudgeSetting judgeSetting = JsonUtil.toBean(jsonString, JudgeSetting.class);
            this.judgeValue = JudgeTypeEnum.parseCode(judgeSetting.getJudgeValue());
        } else if (Objects.equals(standardType, String.valueOf(StandardTypeEnum.ENUMS.getType()))) {
            EnumsSetting enumsSetting = JsonUtil.toBean(jsonString, EnumsSetting.class);
            this.enumValue = enumsSetting.getEnums().stream().collect(Collectors.joining(","));
        }
    }
}
