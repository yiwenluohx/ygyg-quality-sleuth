package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/16 11:17 AM
 * @menu
 */
public enum ClassTypeEnum {

    gb(0, "工商业报警器"),
    jb(1, "家用可燃气体报警器"),
    pe(2, "PE燃气管"),
    none(-1,"未知");


    private int type;
    private String desc;

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    ClassTypeEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }


    public static ClassTypeEnum parse(int type) {
        return Arrays.stream(values()).filter(x -> x.getType() == type).findAny().orElse(null);
    }
}
