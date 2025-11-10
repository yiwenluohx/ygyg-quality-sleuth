package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * 实施方
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:46
 * @menu
 */
public enum PlanNodeAchievePartyEnum {

    YGS(0,"生产商"),
    CGS(1,"采购商"),
     /* ZXC("中心仓"),
    SGF("施工方"),
    YYF("运营方"),*/;
    private String desc;

    private int code;

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    PlanNodeAchievePartyEnum(int code,String desc) {
        this.desc = desc;
        this.code = code;
    }

    public static String getDesc(String name) {
        for (PlanNodeAchievePartyEnum partyEnum : PlanNodeAchievePartyEnum.values()) {
            if (partyEnum.name().equals(name)) {
                return partyEnum.getDesc();
            }
        }
        return "";
    }


    public static PlanNodeAchievePartyEnum parse(String name){
        return Arrays.stream(values()).filter(x->x.name().equals(name)).findAny().orElse(null);
    }

    public static PlanNodeAchievePartyEnum parseCode(Integer code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }

    public static String descByCode(Integer code){
        PlanNodeAchievePartyEnum partyEnum =parseCode(code);
        return partyEnum == null ? "" :partyEnum.getDesc();
    }
}
