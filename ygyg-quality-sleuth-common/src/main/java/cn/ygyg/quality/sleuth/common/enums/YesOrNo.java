package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;
import java.util.Optional;

/**
 * YesOrNo
 *
 * @author J·K
 * @version 1.0.0
 * @date: 2022/05/23 12:36
 * @menu YesOrNo
 */
public enum YesOrNo {
    _0(0, "否"),
    _1(1, "是"),
    ;

    private Integer code;
    private String desc;

    YesOrNo(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    /**
     * Gets the value of code. *
     *
     * @return the value of code
     */
    public Integer getCode() {
        return code;
    }

    public static YesOrNo parse(int codeParam) {
        Optional<YesOrNo> yesOrNo = Arrays.stream(YesOrNo.values()).filter(item -> item.getCode() == codeParam).findAny();
        return yesOrNo.isPresent() ? yesOrNo.get() : null;
    }





}