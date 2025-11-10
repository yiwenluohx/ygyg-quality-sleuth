package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;

/**
 * 判决枚举
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 11:07
 */
public enum JudgeTypeEnum {
    YES(1,"是"),
    NO(0,"否"),
    NOT_NULL(2,"不为空"),
    NULL(3,"为空")



            ;

    private int code;

    private String desc;

    JudgeTypeEnum(int code,String desc){
        this.code = code;
        this.desc = desc;
    }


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

    public static JudgeTypeEnum parse(int code){
        return Arrays.stream(values()).filter(item->item.getCode() == code).findAny().orElse(null);
    }

    public static String parseCode(int code){
        JudgeTypeEnum judgeTypeEnum = parse(code);
        return Objects.isNull(judgeTypeEnum) ? "" : judgeTypeEnum.getDesc();
    }

    public static JudgeTypeEnum parseByDesc(String desc){
        return Arrays.stream(values()).filter(x-> Objects.equals(x.getDesc(),desc)).findAny().orElse(null);
    }
}
