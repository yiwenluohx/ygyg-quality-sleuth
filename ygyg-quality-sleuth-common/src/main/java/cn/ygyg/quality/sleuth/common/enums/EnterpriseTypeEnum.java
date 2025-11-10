package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/11/11 13:41
 * @menu 企业类型枚举
 */
public enum EnterpriseTypeEnum {
    SUPPLIER(1, "供应商"),
    BUYER(2, "采购商");
    private Integer code;

    private String desc;

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    EnterpriseTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static Map<Integer, String> ENTERPRISETYPE_MAP = Maps.newHashMap();

    static {
        for (EnterpriseTypeEnum em : EnterpriseTypeEnum.values()) {
            ENTERPRISETYPE_MAP.put(em.getCode(), em.getDesc());
        }
    }

    public static String getDescByCode(Integer key) {
        return ENTERPRISETYPE_MAP.get(key);
    }
}
