package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/26 10:48
 * @menu
 */
public enum IotCategoryEnum {
    INDUSTRIAL_FLAMMABLE_GAS_ALARM_SET("20831", "工业用可燃气体报警器套装"),
    COMBUSTIBLE_GAS_ALARM_CONTROLLER("20827", "可燃气体报警控制器"),
    INTEGRATED_COMBUSTIBLE_GAS_ALARM("20829", "一体式可燃气体报警器"),
    COMBUSTIBLE_GAS_DETECTOR("20817", "工业及商业用途点型可燃气体探测器"),
    HOUSEHOLD_COMBUSTIBE_GAS_ALARM("20819", "家用可燃气体报警器"),
    PE_GAS_PIPE("21364", "PE燃气管");
    private String code;
    private String desc;

    IotCategoryEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static IotCategoryEnum parse(String code) {
        return Arrays.stream(values()).filter(x -> x.getCode().equals(code)).findAny().orElse(null);
    }
}
