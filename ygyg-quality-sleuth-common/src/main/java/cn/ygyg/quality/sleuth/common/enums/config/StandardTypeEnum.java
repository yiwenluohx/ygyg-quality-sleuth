package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

/**
 * ClassName: StandardTypeEnum
 * Description: 标准类型
 * Author: songdi
 * Date: 2021/12/17 上午10:53
 * History:
 * <author>          <time>          <version>          <desc>
 * songdi            2021/12/17          1.0              标准类型
 */
public enum StandardTypeEnum {


    RATION(0, "区间"),
    PROPERTY(1, "定性"),
    ENUMS(2,"枚举"),
    YES_NO(3,"判定")

    ;


    private int type;

    private String desc;

    StandardTypeEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public String getDesc() {
        return desc;
    }

    public int getType() {
        return type;
    }

    public static StandardTypeEnum parse(int type) {
        Optional<StandardTypeEnum> standardTypeEnum = Arrays.stream(StandardTypeEnum.values()).filter(item -> item.getType() == type).findAny();
        return standardTypeEnum.isPresent() ? standardTypeEnum.get() : null;
    }
    public static String getByType(Integer type) {
        for (StandardTypeEnum typeEnum : values()) {
            if (typeEnum.getType() == type) {
                return typeEnum.desc;
            }
        }
        return null;
    }

    public static StandardTypeEnum getByDesc(String desc){
        return Arrays.stream(values()).filter(x-> Objects.equals(x.desc,desc)).findAny().orElse(null);
    }
}

