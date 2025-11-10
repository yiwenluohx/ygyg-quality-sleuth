package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/12 11:47
 */
public enum DisposeStateEnum {
    DEFAULT(0,"无需处理"),
    HANDLED(1,"已处理"),
    NOT_HANDLE(2,"未处理")
    ;

    private int code;

    private String desc;


    public int getCode() {
        return code;
    }


    public String getDesc() {
        return desc;
    }



    DisposeStateEnum(int code, String desc){
        this.code = code;
        this.desc = desc;
    }


    public static DisposeStateEnum parse(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }

   public static String parseCode(int code){
        DisposeStateEnum stateEnum = parse(code);
        return stateEnum == null ? "" : stateEnum.getDesc();
   }
}
