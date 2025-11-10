package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:53
 * @menu
 */
public enum PlanNodeItemRuleConditionEnum {

    SCvsBZ("实测对比标准", "PROD_IOT"),
    JHvsBZ("计划对比标准", "PROD_PLAN"),
    SCvsJH("实测对比计划", "PROD_IOT"),
    ;

    private String desc;

    private String detectSourceType;

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    PlanNodeItemRuleConditionEnum(String desc, String detectSourceType) {
        this.desc = desc;
        this.detectSourceType = detectSourceType;
    }

    public String getDetectSourceType() {
        return detectSourceType;
    }

    public static List<String> scCondition = Lists.newArrayList(SCvsBZ.name(), SCvsJH.name());
    public static List<String> notScCondition = Lists.newArrayList(JHvsBZ.name());


    public static PlanNodeItemRuleConditionEnum parse(String code) {
        return Arrays.stream(values()).filter(x -> Objects.equals(x.name(), code)).findFirst().orElse(null);
    }


}
