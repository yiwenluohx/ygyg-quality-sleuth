package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * 模板状态
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 13:58
 * @menu 模板状态
 */
public enum TemplateStateEnum {

    NOT_PUSH(0, "待发布"),
    PUSH(1, "已发布");

    private int state;

    private String desc;


    TemplateStateEnum(int state, String desc) {
        this.state = state;
        this.desc = desc;
    }

    public static Map<Integer, String> TEMPLATESTATE_MAP = Maps.newHashMap();

    static {
        for (TemplateStateEnum em : TemplateStateEnum.values()) {
            TEMPLATESTATE_MAP.put(em.getState(), em.getDesc());
        }
    }

    /**
     * Gets the value of state. *
     *
     * @return the value of state
     */
    public int getState() {
        return state;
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
