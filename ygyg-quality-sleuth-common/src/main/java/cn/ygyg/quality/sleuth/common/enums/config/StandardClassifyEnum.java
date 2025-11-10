package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午3:50
 * @menu
 */
public enum StandardClassifyEnum {


    QUALITY(0, "技术质量标准"),
    ENVIRONMENT(1, "检验检测标准");

    private int type;

    private String desc;

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    StandardClassifyEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }
    public static String getByType(Integer type) {
        for (StandardClassifyEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum.desc;
            }
        }
        return null;
    }

    public static StandardClassifyEnum getByDesc(String desc){
        return Arrays.stream(values()).filter(x-> Objects.equals(x.getDesc(),desc)).findAny().orElse(null);
    }
}
