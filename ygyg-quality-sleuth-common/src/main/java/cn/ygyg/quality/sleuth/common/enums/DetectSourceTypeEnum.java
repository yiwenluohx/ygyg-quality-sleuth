package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Lists;

import java.util.Arrays;
import java.util.List;

/**
 * 检测数据来源  枚举
 */
public enum DetectSourceTypeEnum {
    PROD_IOT(
            Lists.newArrayList(PlanNodeItemRuleConditionEnum.SCvsBZ.name(),PlanNodeItemRuleConditionEnum.SCvsJH.name()),
            "生产端物联数据"),
    PROD_PLAN(Lists.newArrayList(PlanNodeItemRuleConditionEnum.JHvsBZ.name()),
            "供应商生产计划"),
    OPERATION_IOT(Lists.newArrayList(),"运营端物联数据")

    ;

    private List<String> codes;

    private String desc;

    DetectSourceTypeEnum(List<String> codes, String desc){
        this.codes = codes;
        this.desc = desc;
    }

    public List<String> getCodes() {
        return codes;
    }

    public String getDesc() {
        return desc;
    }

    public static String parseCode(String code){
        DetectSourceTypeEnum sourceTypeEnum = Arrays.stream(values()).filter(x->x.getCodes().contains(code)).findAny().orElse(null);
        return sourceTypeEnum == null ? "" : sourceTypeEnum.getDesc();
    }

    public static DetectSourceTypeEnum parse(String name){
        return Arrays.stream(values()).filter(x->x.name().equals(name)).findAny().orElse(null);
    }

    public static String parseName(String name){
        DetectSourceTypeEnum stateEnum = parse(name);
        return stateEnum == null ? "" : stateEnum.getDesc();
    }

}
