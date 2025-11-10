package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午1:55
 * @menu
 */
public class ItemRuleConfig {

    /**
     * 名称
     */
    @NotNull(message = "name不能为null")
    private String name;
    /**
     * PlanNodeItemRuleConditionEnum.class
     * 条件code
     */
    private String ruleConditionCode;
    /**
     * 条件名称
     */
    private String ruleConditionName;

    /**
     * 标准值ID
     * ***弃用
     */
    @Deprecated
    private Long standardItemId;
    /**
     * 标准值名称
     * ***弃用
     */
    @Deprecated
    private String standardItemName;

    /**
     * 标准项Code
     */
    private String standardItemUniqueCode;

    /**
     * 项分组
     */
    private List<String> itemGroup;

    /**
     * 实测值
     */
    private String szValueName;
    /**
     * 实测值Code
     */
    private String szValueCode;

    /**
     * ProductionPlanOptEnums.class
     * 计划值
     */
    private String jhValueName;

    /**
     * ProductionPlanOptEnums.class
     * 计划值Code
     */
    private String jhValueCode;

    /**
     * OperatorEnum.class 操作符  等于 集合
     */
    private String operator;


    /**
     * 预警信息
     */
    private String warning = "";


    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }

    public List<String> getItemGroup() {
        return itemGroup;
    }

    public void setItemGroup(List<String> itemGroup) {
        this.itemGroup = itemGroup;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getSzValueName() {
        return szValueName;
    }

    public void setSzValueName(String szValueName) {
        this.szValueName = szValueName;
    }

    public String getSzValueCode() {
        return szValueCode;
    }

    public void setSzValueCode(String szValueCode) {
        this.szValueCode = szValueCode;
    }

    public String getJhValueName() {
        return jhValueName;
    }

    public void setJhValueName(String jhValueName) {
        this.jhValueName = jhValueName;
    }

    public String getJhValueCode() {
        return jhValueCode;
    }

    public void setJhValueCode(String jhValueCode) {
        this.jhValueCode = jhValueCode;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getStandardItemUniqueCode() {
        return standardItemUniqueCode;
    }

    public void setStandardItemUniqueCode(String standardItemUniqueCode) {
        this.standardItemUniqueCode = standardItemUniqueCode;
    }
    public String getWarning() {
        return warning;
    }

    public void setWarning(String warning) {
        this.warning = warning;
    }

    public Long getStandardItemId() {
        return standardItemId;
    }

    public void setStandardItemId(Long standardItemId) {
        this.standardItemId = standardItemId;
    }
}
