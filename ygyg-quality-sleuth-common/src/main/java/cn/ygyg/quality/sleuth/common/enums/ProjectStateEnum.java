package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Lists;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;

/**
 * 方案状态枚举
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/29 15:20
 */
public enum ProjectStateEnum {

    PRE_VALID(0,"待生效"),
    VALID(1,"已生效"),
    INVALID(2,"已失效")
    ;

    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    ProjectStateEnum(int code, String desc){
        this.code = code;
        this.desc = desc;
    }

    public static ProjectStateEnum parse(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }
    /** 有效列表 */
    public static Supplier<List<Integer>> validList = ()-> Lists.newArrayList(PRE_VALID.code, VALID.code);

}
