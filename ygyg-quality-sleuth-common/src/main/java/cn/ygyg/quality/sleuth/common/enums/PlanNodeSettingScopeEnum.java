package cn.ygyg.quality.sleuth.common.enums;

/**
 * 影响范围
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:46
 * @menu
 */
public enum PlanNodeSettingScopeEnum {

    NON(-1, "质检项没继承的时候或者场景"),
    ENN_CODE(0, "单品"),
    BATCH(1, "批次"),
    HALF(2, "半成品"),
    OPERATE(3, "运营"),
    ;
    private int code;
    private String desc;

    PlanNodeSettingScopeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }




}
