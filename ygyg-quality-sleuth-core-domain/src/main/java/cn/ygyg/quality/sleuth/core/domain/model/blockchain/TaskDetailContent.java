package cn.ygyg.quality.sleuth.core.domain.model.blockchain;

import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/17 下午2:08
 * @menu
 */
public class TaskDetailContent {

    List<Detail> details;

    public static class Detail {

        /**
         * 唯一ID
         */
        private Long itemTaskDetailId;

        /**
         * 检测名称
         */
        private String itemRuleName;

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
         * 标准名称
         */
        private String standardItemName;

        /**
         * 实测值名称
         */
        private String szValueName;

        /**
         * ProductionPlanOptEnums.class
         * 计划值名称
         */
        private String jhValueName;

        /**
         * 实测值
         */
        private String actualValue;

        /**
         * 计划值
         */
        private String planValue;

        /**
         * PlanNodeItemRuleConditionEnum.class
         * 条件code
         */
        private String ruleConditionCode;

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
         *  状态 @see ItemResultCodeEnum.class
         */
        private String result;

        /**
         *  创建时间
         */
        private Long createTime;

        /**
         * 物联检测时间
         */
        private Long iotCheckTime;

        /**
         * OperatorEnum.class 操作符  等于 集合
         */
        private String operator;

        public Long getItemTaskDetailId() {
            return itemTaskDetailId;
        }

        public void setItemTaskDetailId(Long itemTaskDetailId) {
            this.itemTaskDetailId = itemTaskDetailId;
        }

        public String getItemRuleName() {
            return itemRuleName;
        }

        public void setItemRuleName(String itemRuleName) {
            this.itemRuleName = itemRuleName;
        }

        public String getResult() {
            return result;
        }

        public void setResult(String result) {
            this.result = result;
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

        public String getStandardItemName() {
            return standardItemName;
        }

        public void setStandardItemName(String standardItemName) {
            this.standardItemName = standardItemName;
        }

        public String getSzValueName() {
            return szValueName;
        }

        public void setSzValueName(String szValueName) {
            this.szValueName = szValueName;
        }

        public String getJhValueName() {
            return jhValueName;
        }

        public void setJhValueName(String jhValueName) {
            this.jhValueName = jhValueName;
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

        public String getRuleConditionCode() {
            return ruleConditionCode;
        }

        public void setRuleConditionCode(String ruleConditionCode) {
            this.ruleConditionCode = ruleConditionCode;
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

        public Long getCreateTime() {
            return createTime;
        }

        public void setCreateTime(Long createTime) {
            this.createTime = createTime;
        }

        public Long getIotCheckTime() {
            return iotCheckTime;
        }

        public void setIotCheckTime(Long iotCheckTime) {
            this.iotCheckTime = iotCheckTime;
        }

        public String getOperator() {
            return operator;
        }

        public void setOperator(String operator) {
            this.operator = operator;
        }
    }




    public List<Detail> getDetails() {
        return details;
    }

    public void setDetails(List<Detail> details) {
        this.details = details;
    }
}
