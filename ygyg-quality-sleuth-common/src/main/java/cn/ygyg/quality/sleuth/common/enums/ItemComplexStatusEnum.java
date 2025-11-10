package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Lists;

import java.util.List;

/**
 * 质控项复合状态枚举
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/6 10:37
 */
public enum ItemComplexStatusEnum {
    QUALIFIED(1,"合格"),
    UNQUALIFIED(2,"异常"),
    INVALID(3,"无效"),
    HANDLE_QUALIFIED(4,"处理合格"),
    NOT_COMPLIANCE(5,"不达标")
    ;


    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    ItemComplexStatusEnum(int code,String desc){
        this.code = code;
        this.desc = desc;
    }

    public static List<Integer> QUALIFIEDSTATELIST = Lists.newArrayList(QUALIFIED.getCode(), HANDLE_QUALIFIED.getCode());

    public static List<Integer> UNQUALIFIEDSTATELIST = Lists.newArrayList(UNQUALIFIED.getCode(), INVALID.getCode(), NOT_COMPLIANCE.getCode());


    /**
     * 根据检测状态和异常原因 转化符合状态
     * @param itemCheckStatus 检测状态
     * @param disposeStatus 处理状态
     * @param disposeResultType 异常原因
     * @return
     */
    public static ItemComplexStatusEnum parse(int itemCheckStatus, int disposeStatus, int disposeResultType) {
        if (itemCheckStatus == ItemResultCodeEnum.QUALIFIED.getCode()) {
            return QUALIFIED;
        } else if (itemCheckStatus == ItemResultCodeEnum.UNQUALIFIED.getCode()) {
            return disposeStatus == DisposeStateEnum.NOT_HANDLE.getCode() ? UNQUALIFIED :
                    (QualityProblemEnum.parseCode(disposeResultType).getType() == ProblemType.NON_QUALITY_PROBLEM.getCode() ?
                            HANDLE_QUALIFIED : NOT_COMPLIANCE);
        } else if (itemCheckStatus == ItemResultCodeEnum.INVALID.getCode()) {
            return disposeStatus == DisposeStateEnum.NOT_HANDLE.getCode() ? INVALID :
                    (QualityProblemEnum.parseCode(disposeResultType).getType() == ProblemType.NON_QUALITY_PROBLEM.getCode() ?
                            HANDLE_QUALIFIED : NOT_COMPLIANCE);
        }
        return null;
    }

}
