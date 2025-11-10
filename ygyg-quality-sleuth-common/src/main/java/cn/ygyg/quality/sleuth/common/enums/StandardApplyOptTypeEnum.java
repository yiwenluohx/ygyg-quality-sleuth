package cn.ygyg.quality.sleuth.common.enums;

/**
 * 企业标准申请状态
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 18:18
 * @menu 企业标准申请状态
 */
public enum StandardApplyOptTypeEnum {


    SUBMIT(1, "已提交"),
    ACCEPT(2, "已受理"),
    FEEDBACK(3, "已反馈");

    private int type;

    private String desc;

    StandardApplyOptTypeEnum(int type, String desc) {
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
