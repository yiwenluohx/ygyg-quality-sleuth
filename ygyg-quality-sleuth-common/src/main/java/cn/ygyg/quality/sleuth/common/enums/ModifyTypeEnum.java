package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/2 18:07
 * @menu
 */
public enum ModifyTypeEnum {
    CREATE(0, "新增"),
    DELETE(1, "删除"),
    UPDATE(2, "修改");

    ModifyTypeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public static ModifyTypeEnum parse(int code) {
        return Arrays.stream(values()).filter(x -> x.getCode() == code).findAny().orElse(null);
    }

    public static String parseCode(int code) {
        ModifyTypeEnum codeEnum = parse(code);
        return codeEnum == null ? "" : codeEnum.getDesc();
    }
}
