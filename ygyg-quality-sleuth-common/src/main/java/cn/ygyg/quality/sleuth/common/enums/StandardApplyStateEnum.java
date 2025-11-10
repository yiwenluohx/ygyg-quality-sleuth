package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * 企业标准申请状态
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 18:18
 * @menu 企业标准申请状态
 */
public enum StandardApplyStateEnum {


    SUBMIT(1, "已提交"),
    ACCEPT(2, "已受理"),
    FEEDBACK(3, "已反馈");

    private int state;

    private String desc;

    StandardApplyStateEnum(int state, String desc) {
        this.state = state;
        this.desc = desc;
    }


    public static Map<Integer, String> STANDAARDSOURCE_MAP = Maps.newHashMap();

    static {
        for (StandardApplyStateEnum em : StandardApplyStateEnum.values()) {
            STANDAARDSOURCE_MAP.put(em.getState(), em.getDesc());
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
