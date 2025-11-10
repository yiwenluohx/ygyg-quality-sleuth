package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/1/9 下午5:55
 * @menu
 */
public enum  SuccessFlagEnum {

    SUCCESS(1,"成功","成功"),
    FAIL_ERROR(2,"异常","数据接收失败"),
    FAIL_SETTING(3,"没有配置实例或者排查计划","没找到匹配信息"),
    FAIL_ITEM(4,"一个质检项没有生成成功","没有实测项"),
    FAIL_ENNCODE(5,"ENNCODE没有查询到批次信息","没找到匹配信息"),
    ;


    private int code;

    private String desc;


    private String aliasDesc;

    SuccessFlagEnum(int code, String dess,String aliasDesc) {
        this.code = code;
        this.desc = desc;
        this.aliasDesc = aliasDesc;
    }

    public int getCode() {
        return code;
    }


    public static SuccessFlagEnum parse(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }

    public static String parseDesc(int code){
        SuccessFlagEnum flagEnum = parse(code);
        return flagEnum == null ? "" : flagEnum.desc;
    }

    public static String parseAliasDesc(int code){
        SuccessFlagEnum flagEnum = parse(code);
        return flagEnum == null ? "" : flagEnum.aliasDesc;
    }

}
