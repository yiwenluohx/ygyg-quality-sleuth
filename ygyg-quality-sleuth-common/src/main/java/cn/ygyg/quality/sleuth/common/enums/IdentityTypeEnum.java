package cn.ygyg.quality.sleuth.common.enums;

/**
 * 操作人员身份枚举
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/29 18:03
 * @menu 操作人员身份枚举
 */
public enum IdentityTypeEnum {
    SUPPLIERS(1,"供应商"),
    PLATFORM(64,"平台")
    ;
    private Integer code;
    private String desc;

    IdentityTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
