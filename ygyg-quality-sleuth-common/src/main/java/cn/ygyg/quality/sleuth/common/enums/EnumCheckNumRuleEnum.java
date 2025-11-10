package cn.ygyg.quality.sleuth.common.enums;

/**
 * 枚举值合格判定规则
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/28 14:40
 * @menu 枚举值合格判定规则
 */
public enum EnumCheckNumRuleEnum {
    ANY_ITEM(0,"任一项在区间范围内"),
    ALL_ITEM(1,"所有项在区间范围内"),
    NOT_ALL(2,"所有项不在枚举范围内");
    ;
    /**
     * 检测次数规则 0任一  1全部  2都不
     */
    private Integer code;
    private String desc;

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    EnumCheckNumRuleEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
