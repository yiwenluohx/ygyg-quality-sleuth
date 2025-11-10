package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/16 11:17 AM
 * @menu
 */
public enum ItemGroupEnum {

    wb("误报率"),
    lb("漏报率"),
    dx("掉线率"),

    yl("原料合格率"),
    jyy("静液压合格率"),
    zxc("中心仓质检合格率"),

    other("其他");


    public String desc;

    public String getDesc() {
        return desc;
    }

    ItemGroupEnum(String desc) {
        this.desc = desc;
    }
    public static ItemGroupEnum parse(String desc){
        return Arrays.stream(values()).filter(x->x.getDesc()==desc).findAny().orElse(null);
    }
}
