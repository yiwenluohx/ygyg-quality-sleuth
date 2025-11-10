package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * 质量异常协同信息-处理结论-质量问题
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 11:23
 * @menu 质量异常协同信息-处理结论-质量问题
 */
public enum QualityProblemEnum {
    RAW_MATERIAL(0,"质量-原料问题",ProblemType.QUALITY_PROBLEM.getCode()),
    EQUIPMENT(1,"质量-生产设备问题",ProblemType.QUALITY_PROBLEM.getCode()),
    MANUAL_LABOR(2,"质量-人员问题",ProblemType.QUALITY_PROBLEM.getCode()),
    MONITORING_EQUIPMENT (3,"质量-监测设备问题",ProblemType.QUALITY_PROBLEM.getCode()),
    PRODUCTION_TECHNOLOGY(4,"质量-生产工艺问题",ProblemType.QUALITY_PROBLEM.getCode()),
    EXTERNAL_ENVIRONMENT(5,"质量-外部环境问题",ProblemType.QUALITY_PROBLEM.getCode()),
    QUALITY_OTHER(6,"质量-其他原因问题",ProblemType.QUALITY_PROBLEM.getCode()),


    NOT_MANUAL_PROBLEM(7,"非质量-人员原因",ProblemType.NON_QUALITY_PROBLEM.getCode()),
    NOT_EQUIPMENT(8,"非质量-生产设备原因",ProblemType.NON_QUALITY_PROBLEM.getCode()),
    NOT_MONITORING_EQUIPMENT(9,"非质量-检测设备原因",ProblemType.NON_QUALITY_PROBLEM.getCode()),
    NOT_RAW_MATERIAL(10,"非质量-原料原因",ProblemType.NON_QUALITY_PROBLEM.getCode()),
    NOT_EXTERNAL_ENVIRONMENT(11,"非质量-外部环境问题",ProblemType.NON_QUALITY_PROBLEM.getCode()),
    NOT_QUALITY_OTHER(12,"非质量-其他原因问题",ProblemType.NON_QUALITY_PROBLEM.getCode()),
    NOT_JOINT_TEST(13,"非质量-联调/测试原因",ProblemType.NON_QUALITY_PROBLEM.getCode());

    private Integer code;

    private String desc;

    private int type;

    QualityProblemEnum(Integer code, String desc,int type) {
        this.code = code;
        this.desc = desc;
        this.type = type;
    }

    public int getType() {
        return type;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static String parseDesc(Integer code){
        for (QualityProblemEnum q:QualityProblemEnum.values()) {
            if(code.equals(q.getCode())){
                return q.getDesc();
            }
        }
        return "";
    }


    public static QualityProblemEnum parseCode(int code){
        return Arrays.stream(values()).filter(x->x.getCode()==code).findAny().orElse(null);
    }
}
