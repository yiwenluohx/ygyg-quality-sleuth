package cn.ygyg.quality.sleuth.core.domain.model.bo.excel;

import cn.ygyg.quality.sleuth.common.enums.config.JudgeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import com.alibaba.excel.annotation.ExcelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 文件指标项导出对象
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/1/4 10:17
 */
public class FileItemExportBo extends StandardItemListBo implements Serializable {

    @ExcelProperty(index = 7,value = "数据单位")
    private String dataUnitName;

    @ExcelProperty(index = 8,value = "最大值")
    private String max;

    @ExcelProperty(index = 9,value = "是否包含最大值")
    private String maxBorder;

    @ExcelProperty(index = 10,value = "最小值")
    private String min;

    @ExcelProperty(index = 11,value = "是否包含最小值")
    private String minBorder;

    @ExcelProperty(index = 12,value = "枚举值")
    private String enumValue;

    @ExcelProperty(index = 13,value = "判定")
    private String judgeValue;

    @ExcelProperty(index = 14,value = "定性描述")
    private String qualitativeValue;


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
