package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/18 20:08
 */
public enum BlockChainStatusEnum {

    CHAIN_NOT_LINKED(0,"未上链"),
    CHAIN_TRADING(1,"交易中"),
    CHAIN_LINKED(2,"已上链")
    ;
    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    BlockChainStatusEnum(int code, String desc){
        this.code = code;
        this.desc = desc;
    }


    public static BlockChainStatusEnum parse(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }
}
