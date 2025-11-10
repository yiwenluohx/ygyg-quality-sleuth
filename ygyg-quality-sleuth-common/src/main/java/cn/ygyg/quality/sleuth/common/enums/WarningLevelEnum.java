package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * 预警等级
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/30 14:20
 * @menu 预警等级
 */
public enum WarningLevelEnum {
    ONE_LEVEL(1,"一级预警"),
    TWO_LEVEL(2,"一级预警"),
    THREE_LEVEL(3,"一级预警"),
    FOUR_LEVEL(4,"一级预警")
    ;
    private Integer level;
    private String desc;

    WarningLevelEnum(Integer level, String desc) {
        this.level = level;
        this.desc = desc;
    }

    public Integer getLevel() {
        return level;
    }

    public String getDesc() {
        return desc;
    }

    public static Map<Integer,String> WARNINGLEVEL_MAP = Maps.newHashMap();

    static {
        for (WarningLevelEnum wl:WarningLevelEnum.values()) {
            WARNINGLEVEL_MAP.put(wl.getLevel(), wl.getDesc());
        }
    }
}
