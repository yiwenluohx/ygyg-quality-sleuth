package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午3:50
 * @menu
 */
public enum TargetObjectEnum {


    YJ("原料", 0),
    CP("成品", 1),
    GY("工艺", 2),
    BZ("包装", 3),
    QT("其他", 4),
    ;

    private String desc;

    private int type;



    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    TargetObjectEnum(String desc, int type) {
        this.desc = desc;
        this.type = type;
    }

    public static String getByType(Integer type) {
        for (TargetObjectEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum.desc;
            }
        }
        return null;
    }

    public static TargetObjectEnum getByDesc(String desc){
        return Arrays.stream(values()).filter(x-> Objects.equals(x.getDesc(),desc)).findAny().orElse(null);
    }
}
