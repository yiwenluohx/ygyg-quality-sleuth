package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * 企业标准申请类型
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/14 下午5:28
 * @menu 企业标准申请类型
 */
public enum StandardApplyTypeEnum {
    FEEDBACK(1, "新增整套标准");

    private int type;

    private String desc;

    StandardApplyTypeEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }


    public static Map<Integer, String> STANDAARDSOURCE_MAP = Maps.newHashMap();

    static {
        for (StandardApplyTypeEnum em : StandardApplyTypeEnum.values()) {
            STANDAARDSOURCE_MAP.put(em.getType(), em.getDesc());
        }
    }

    /**
     * Gets the value of type.
     *
     * @return the value of type
     */
    public int getType() {
        return type;
    }

    /**
     * Gets the value of desc. *
     *
     * @return the value of desc
     */
    public String getDesc() {
        return desc;
    }
}
