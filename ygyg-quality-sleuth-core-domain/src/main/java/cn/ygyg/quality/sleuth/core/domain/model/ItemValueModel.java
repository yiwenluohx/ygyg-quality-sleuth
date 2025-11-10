package cn.ygyg.quality.sleuth.core.domain.model;

import cn.ygyg.quality.sleuth.common.enums.PlanNodeItemRuleConditionEnum;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;

import java.io.Serializable;
import java.util.Objects;

import static cn.ygyg.quality.sleuth.common.enums.PlanNodeItemRuleConditionEnum.*;

/**
 * 质检项检实测信息
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/12 10:33
 */
public class ItemValueModel implements Serializable {
    /**
     * 检测任务项id
     */
    private Long itemTaskId;
    /**
     * 任务详情id
     */
    private Long itemTaskDetailId;
    /**
     * 实测值
     */
    private String actualValue;
    /**
     * 计划值
     */
    private String planValue;
    /**
     * 检测结果 1：合格；2：异常
     */
    private Integer resultCode;

    /**
     * 标准值类型:0定量,1定性,2枚举,3判断
     * Code generator automatic generation
     */
    private Integer standardType;
    /**
     * 值域类型 0未知 1通用标准 2属性
     * Code generator automatic generation
     */
    private Integer computeType;
    /**
     * 条件code
     */
    private String ruleConditionCode;
    /**
     * 条件名称
     */
    private String ruleConditionName;
    /**
     * 检测项
     */
    private String itemName;
    /**
     * 检测数据来源
     */
    private String sourceType;

    /**
     * 标准来源
     */
    private String standardSourceType;

    /**
     * 结论
     */
    private String resultCodeDesc;

    /**
     * 预警信息
     */
    private String warning;

    /**区间
     * 通用标准
     */
    private StandardRationSetting setting;
    /**区间
     * 属性
     */
    private AttrSetRationSetting attrSetRationSetting;
    /**
     * 定性
     */
    private QualitativeSetting qualitativeSetting;
    /**
     * 判定
     */
    private JudgeSetting judgeSetting;
    /**
     * 枚举
     */
    private EnumsSetting enumsSetting;

    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }

    public String getResultCodeDesc() {
        return resultCodeDesc;
    }

    public void setResultCodeDesc(String resultCodeDesc) {
        this.resultCodeDesc = resultCodeDesc;
    }

    public String getStandardSourceType() {
        return standardSourceType;
    }

    public void setStandardSourceType(String standardSourceType) {
        this.standardSourceType = standardSourceType;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getSourceType() {
        return sourceType;
    }

    public void setSourceType(String sourceType) {
        this.sourceType = sourceType;
    }

    public String getRuleConditionCode() {
        return ruleConditionCode;
    }

    public void setRuleConditionCode(String ruleConditionCode) {
        this.ruleConditionCode = ruleConditionCode;
    }

    public String getRuleConditionName() {
        return ruleConditionName;
    }

    public void setRuleConditionName(String ruleConditionName) {
        this.ruleConditionName = ruleConditionName;
    }

    public Long getItemTaskId() {
        return itemTaskId;
    }

    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    public Long getItemTaskDetailId() {
        return itemTaskDetailId;
    }

    public void setItemTaskDetailId(Long itemTaskDetailId) {
        this.itemTaskDetailId = itemTaskDetailId;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public String getPlanValue() {
        return planValue;
    }

    public void setPlanValue(String planValue) {
        this.planValue = planValue;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public Integer getStandardType() {
        return standardType;
    }

    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    public Integer getComputeType() {
        return computeType;
    }

    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }

    public StandardRationSetting getSetting() {
        return setting;
    }

    public void setSetting(StandardRationSetting setting) {
        this.setting = setting;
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

    public JudgeSetting getJudgeSetting() {
        return judgeSetting;
    }

    public void setJudgeSetting(JudgeSetting judgeSetting) {
        this.judgeSetting = judgeSetting;
    }

    public EnumsSetting getEnumsSetting() {
        return enumsSetting;
    }

    public void setEnumsSetting(EnumsSetting enumsSetting) {
        this.enumsSetting = enumsSetting;
    }


    private Pair<String, Object> valueAndConfig() {
        Setting configSetting = getSetting(this.standardType);
        PlanNodeItemRuleConditionEnum conditionEnum = PlanNodeItemRuleConditionEnum.parse(this.ruleConditionCode);
        switch (conditionEnum) {
            case SCvsBZ:
                return Pair.of(actualValue, configSetting);
            case JHvsBZ:
                return Pair.of(planValue, configSetting);
            case SCvsJH:
                return Pair.of(actualValue, planValue);
            default:
                return Pair.of(null, null);
        }
    }


    public String resultCodeDesc() {
        if (resultCode == 1) {
            return "合格";
        } else if (resultCode == 2) {
            Pair<String, Object> pariConfig = valueAndConfig();
            if (Objects.equals(this.ruleConditionCode, SCvsBZ.name()) || Objects.equals(this.ruleConditionCode, JHvsBZ.name())) {
                return StringUtils.isBlank(pariConfig.getKey()) ? "无效" : "不合格";
            }
            if (Objects.equals(this.ruleConditionCode, SCvsJH.name())) {
                return StringUtils.isNoneBlank(pariConfig.getKey()) && Objects.nonNull(pariConfig.getRight()) ? "不合格" : "无效";
            }
        }
        return "";
    }


    private Setting getSetting(Integer standardType) {
        StandardTypeEnum typeEnum = StandardTypeEnum.parse(standardType);
        switch (typeEnum) {
            case RATION:
                return computeType == ComputeTypeEnum.STANDARD.getCode() ? setting : attrSetRationSetting;
            case PROPERTY:
                return qualitativeSetting;
            case YES_NO:
                return judgeSetting;
            case ENUMS:
                return enumsSetting;
            default:
                return null;
        }
    }
}
