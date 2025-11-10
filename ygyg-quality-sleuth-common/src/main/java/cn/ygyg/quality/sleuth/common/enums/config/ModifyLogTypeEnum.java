package cn.ygyg.quality.sleuth.common.enums.config;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 下午3:31
 * @menu
 */
public enum ModifyLogTypeEnum {

    INSERT(0, "新增"),
    DELETE(1, "删除"),
    MODIFY(2, "修改"),

    ;

    private int code;

    private String desc;

    ModifyLogTypeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }
}
