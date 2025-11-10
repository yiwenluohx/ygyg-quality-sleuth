package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午1:15
 * @menu
 */
public enum  SampleNumTypeRuleEnum {

    GDS(0,"固定数"),
    BL(1,"比例"),
    JT(2,"阶梯"),

    ;

    private int type;

    private String desc;


    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    SampleNumTypeRuleEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }


    public static Boolean typeValid(int type){
        return Arrays.stream(values()).anyMatch(x->x.type==type);
    }
}
