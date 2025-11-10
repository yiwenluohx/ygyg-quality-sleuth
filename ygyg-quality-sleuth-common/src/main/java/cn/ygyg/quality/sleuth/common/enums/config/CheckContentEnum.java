package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午3:50
 * @menu
 */
public enum CheckContentEnum {


    WG (0, "外观检测"),
    CC(1, "尺寸检测"),
    XN(2, "性能检测"),
    ;

    private int type;

    private String desc;

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    CheckContentEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }
    public static String getByType(Integer type) {
        for (CheckContentEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum.desc;
            }
        }
        return null;
    }

    public static CheckContentEnum getByDesc(String desc){
        return Arrays.stream(values()).filter(x-> Objects.equals(x.getDesc(),desc)).findAny().orElse(null);
    }
}
