package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Optional;

/**
 * ClassName: StandardStateEnum
 * Description: 质检项有效状态
 * Author: suqingbo
 * Date: 2021/12/13 14:25
 * History:
 * <author>          <time>          <version>          <desc>
 * suqingbo         修改时间            1.0              TODO
 */
public enum StandardStateEnum {

    DRAFT(0, "待发布"),
    WAIT_VALID(1, "待生效"),
    VALID(2, "已生效"),
    NO_VALID(3, "已失效");

    private int code;

    private String desc;


    StandardStateEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public static StandardStateEnum parse(int code) {
        Optional<StandardStateEnum> stateEnumOptional = Arrays.stream(StandardStateEnum.values()).filter(item -> item.getCode() == code).findAny();
        return stateEnumOptional.isPresent() ? stateEnumOptional.get() : null;
    }


    public static String parseCodeDesc(int code) {
        StandardStateEnum stateEnum = parse(code);
        return stateEnum == null ? "" : stateEnum.getDesc();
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
     * Gets the value of desc. *
     *
     * @return the value of desc
     */
    public String getDesc() {
        return desc;
    }
}
