package cn.ygyg.quality.sleuth.common.enums;

/**
 * 问题类型
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/06/01 11:23
 *
 */
public enum ProblemType {
    UNKNOWN(-1,"未知"),
    QUALITY_PROBLEM(0,"质量问题"),
    NON_QUALITY_PROBLEM(1,"非质量问题")

    ;

    private int code;

    private String desc;


    ProblemType(int code,String desc){
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
