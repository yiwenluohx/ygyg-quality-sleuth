package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/14 下午2:17
 * @menu
 */
public enum ProjectAchievePartyEnum {


    YGS(0, "供应商"),
    CGS(1,"采购商")
            ;
    private int code;
    private String desc;

    ProjectAchievePartyEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }


    public static String parseCode(int code){
        ProjectAchievePartyEnum partyEnum = Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
        return partyEnum == null ? "" : partyEnum.getDesc();
    }

    public static ProjectAchievePartyEnum parse(int code){
        ProjectAchievePartyEnum partyEnum = Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
        return partyEnum;
    }

}
