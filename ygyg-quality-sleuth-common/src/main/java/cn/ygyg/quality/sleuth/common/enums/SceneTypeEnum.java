package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 16:38
 * @menu
 */
public enum SceneTypeEnum {

    UNKNOWN(-1,"未知"),
    FINISHED_PRODUCT (0,"成品"),
    SEMI_MANUFACTURED_PRODUCT(1,"半成品"),
    OPERATION(2,"运营"),
    WAREHOUSING_INSPECTION(3,"入库检测样品"),
    ;

    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    SceneTypeEnum(int code, String desc){
        this.code = code;
        this.desc = desc;
    }

    public static SceneTypeEnum parse(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }

}
