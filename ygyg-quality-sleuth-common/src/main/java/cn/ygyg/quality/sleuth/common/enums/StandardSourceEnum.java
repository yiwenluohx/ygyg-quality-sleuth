package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * 企业标准来源枚举
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 下午4:50
 * @menu 企业标准来源枚举
 */
public enum StandardSourceEnum {
    PLATFORMSHARE(1, "平台分享"),
    POOLADD(2, "标准池添加");

    private int code;

    private String desc;

    StandardSourceEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Map<Integer, String> STANDAARDSOURCE_MAP = Maps.newHashMap();

    static {
        for (StandardSourceEnum em : StandardSourceEnum.values()) {
            STANDAARDSOURCE_MAP.put(em.getCode(), em.getDesc());
        }
    }

    /**
     * Gets the value of code.
     *
     * @return the value of code
     */
    public int getCode() {
        return code;
    }

    /**
     * Gets the value of desc.
     *
     * @return the value of desc
     */
    public String getDesc() {
        return desc;
    }
}
