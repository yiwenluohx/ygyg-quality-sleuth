package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;
import java.util.Objects;

/**
 * 获取生产计划业务数据操作枚举
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/8/31 15:05
 * @menu 获取生产计划业务数据操作枚举
 */
public enum ProductionPlanOptEnums {

    //原料厂商、原料牌号、原料批次、原料规格、原料类型
    OPT01("OPT01", "原料厂商"),
    OPT02("OPT02", "原料牌号"),
    OPT03("OPT03", "原料批次"),
    OPT04("OPT04", "原料规格"),
    OPT05("OPT05", "原料类型"),
    OPT06("OPT06", "原料品牌");

    private String opt;

    private String desc;

    ProductionPlanOptEnums(String opt, String desc) {
        this.opt = opt;
        this.desc = desc;
    }

    /**
     * Gets the value of opt. *
     *
     * @return the value of opt
     */
    public String getOpt() {
        return opt;
    }

    /**
     * Sets the opt.
     *
     * <p>You can use getOpt() to get the value of opt</p>
     *
     * @param opt opt
     */
    public void setOpt(String opt) {
        this.opt = opt;
    }

    /**
     * Gets the value of desc. *
     *
     * @return the value of desc
     */
    public String getDesc() {
        return desc;
    }

    /**
     * Sets the desc.
     *
     * <p>You can use getDesc() to get the value of desc</p>
     *
     * @param desc desc
     */
    public void setDesc(String desc) {
        this.desc = desc;
    }


    public static ProductionPlanOptEnums parse(String code) {
        return Arrays.stream(ProductionPlanOptEnums.values()).filter(item -> Objects.equals(code, item.getOpt()))
                .findAny().orElse(null);
    }


    public static Boolean codeVerify(String code) {
        return Objects.nonNull(parse(code));
    }

    public static String getByOpt(String opt) {
        for (ProductionPlanOptEnums typeEnum : values()) {
            if (typeEnum.getOpt().equals(opt)) {
                return typeEnum.getDesc();
            }
        }
        return null;
    }
}
