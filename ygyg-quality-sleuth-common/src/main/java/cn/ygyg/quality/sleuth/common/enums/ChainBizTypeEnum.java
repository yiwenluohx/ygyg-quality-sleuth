package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

public enum ChainBizTypeEnum {
    ENNCODE(1,"质控项（追溯码）"),
    BATCHNO(2,"质控项（批次号）"),
    ENNCODE_CHAIN(3,"追溯码上链")
        ;

    private int code;

    private String desc;


    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    ChainBizTypeEnum(int code, String desc){
        this.code = code;
        this.desc = desc;
    }

    public static ChainBizTypeEnum parse(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }
}
