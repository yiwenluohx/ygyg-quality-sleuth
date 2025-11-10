package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午3:50
 * @menu
 */
public enum ValueSourceEnum {


    COPY (0, "引用数字标准"),
    REFERENCE(1, "参考数字标准"),
    DEFINED(2, "企业自定义"),
    ;

    private int type;

    private String desc;

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    ValueSourceEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }
    public static String getByType(Integer type) {
        for (ValueSourceEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum.desc;
            }
        }
        return null;
    }

    public static ValueSourceEnum getByDesc(String desc){
        return Arrays.stream(values()).filter(x-> Objects.equals(desc,x.getDesc())).findAny().orElse(null);
    }
}
