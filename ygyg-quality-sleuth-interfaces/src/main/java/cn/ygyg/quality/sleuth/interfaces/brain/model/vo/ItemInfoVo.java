package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;



/** 质控详情列表中质检项详情列表
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/12 13:46
 * @menu
 */
public class ItemInfoVo {
    /**
     * 项规则条件名称
     * Code generator automatic generation
     */
    private String itemRuleName;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long itemTaskDetailId;
    /**
     * 规则ID
     * Code generator automatic generation
     */
    private Long projectItemRuleId;
    /**
     * 实测值
     * Code generator automatic generation
     */
    private String actualValue;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;
    /**
     * 标准来源
     */
    private String standardSourceType;
    /**
     * 项名称
     * Code generator automatic generation
     */
    private String itemName;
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
     * 实测值
     */
    private String szValueName;
    /**
     * 计划值
     */
    private String planValue;
    /**
     * ProductionPlanOptEnums.class
     * 计划值
     */
    private String jhValueName;
    /**
     * 条件code
     */
    private String ruleConditionCode;
    /**
     * 条件名称
     */
    private String ruleConditionName;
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
    /**
     * 预警信息
     */
    private String warning;

    public String getStandardSourceType() {
        return standardSourceType;
    }

    public void setStandardSourceType(String standardSourceType) {
        this.standardSourceType = standardSourceType;
    }

    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }

    public String getJhValueName() {
        return jhValueName;
    }

    public void setJhValueName(String jhValueName) {
        this.jhValueName = jhValueName;
    }

    public String getPlanValue() {
        return planValue;
    }

    public void setPlanValue(String planValue) {
        this.planValue = planValue;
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

    public String getSzValueName() {
        return szValueName;
    }

    public void setSzValueName(String szValueName) {
        this.szValueName = szValueName;
    }

    public String getItemRuleName() {
        return itemRuleName;
    }

    public void setItemRuleName(String itemRuleName) {
        this.itemRuleName = itemRuleName;
    }

    public Long getItemTaskDetailId() {
        return itemTaskDetailId;
    }

    public void setItemTaskDetailId(Long itemTaskDetailId) {
        this.itemTaskDetailId = itemTaskDetailId;
    }

    public Long getProjectItemRuleId() {
        return projectItemRuleId;
    }

    public void setProjectItemRuleId(Long projectItemRuleId) {
        this.projectItemRuleId = projectItemRuleId;
    }

    public String getActualValue() {
        return actualValue;
    }

    public void setActualValue(String actualValue) {
        this.actualValue = actualValue;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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
}
