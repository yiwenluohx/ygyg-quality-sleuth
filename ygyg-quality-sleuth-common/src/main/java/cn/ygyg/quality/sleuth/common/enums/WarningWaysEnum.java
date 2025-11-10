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
public enum WarningWaysEnum {
    sms("0", "短信"),
    email("1", "邮箱"),
    ;
    private String way;
    private String desc;

    WarningWaysEnum(String level, String desc) {
        this.way = level;
        this.desc = desc;
    }

    public String getWay() {
        return way;
    }

    public String getDesc() {
        return desc;
    }

    public static Map<String, String> WARNINGLEVEL_MAP = Maps.newHashMap();

    static {
        for (WarningWaysEnum wl : WarningWaysEnum.values()) {
            WARNINGLEVEL_MAP.put(wl.getWay(), wl.getDesc());
        }
    }
}
