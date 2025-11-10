package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;

/**
 * 影响范围
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/9/6 11:21
 */
public enum StandardScopeEnum {

    NOT_SETTING(-1,"未设置"),
    PLATFORM(0,"全平台"),
    ENTERPRISE(1,"企业"),
    ENTERPRISE_GROUP(2,"企业组")
    ;


    private int code;

    private String desc;


    StandardScopeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * Gets the value of code. *
     *
     * @return the value of code
     */
    public int getCode() {
        return code;
    }

    /**
     * Sets the code.
     *
     * <p>You can use getCode() to get the value of code</p>
     *
     * @param code code
     */
    public void setCode(int code) {
        this.code = code;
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

    public static StandardScopeEnum parse(int code) {
        return Arrays.stream(values()).filter(item -> item.getCode() == code).findAny().orElse(null);
    }

    public static String parseCode(int code) {
        StandardScopeEnum scopeTypeEnum = parse(code);
        return scopeTypeEnum == null ? "" : scopeTypeEnum.getDesc();
    }
}
