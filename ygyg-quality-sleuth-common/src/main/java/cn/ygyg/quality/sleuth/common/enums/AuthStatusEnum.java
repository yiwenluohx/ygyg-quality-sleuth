package cn.ygyg.quality.sleuth.common.enums;

/**
 * 企业授权状态（全链实例授权）
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/4/6 10:21
 * @menu 企业授权状态（全链实例授权）
 */
public enum AuthStatusEnum {

    APPLYING(0,"申请中"),
    AUTHORIZE(1,"已授权")
    ;
    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    AuthStatusEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}
