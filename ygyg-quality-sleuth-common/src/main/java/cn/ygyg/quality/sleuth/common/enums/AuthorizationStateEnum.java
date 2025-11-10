package cn.ygyg.quality.sleuth.common.enums;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/4/6 10:43
 * @menu
 */
public enum AuthorizationStateEnum {
    Under_AUTHORIZED(0, "授权中"),
    BE_AUTHORIZED(1, "已授权");

    private int type;

    private String desc;


    AuthorizationStateEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    /**
     * Gets the value of type. *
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
