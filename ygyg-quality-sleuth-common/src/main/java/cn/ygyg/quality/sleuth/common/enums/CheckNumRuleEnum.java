package cn.ygyg.quality.sleuth.common.enums;

/**
 * 合格判定规则
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/28 14:16
 * @menu 合格判定规则
 */
public enum CheckNumRuleEnum {
    ANY_ITEM(0,"任一项在区间范围内"),
    ALL_ITEM(1,"所有项在区间范围内")
    ;
    private Integer code;
    private String desc;

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    CheckNumRuleEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
