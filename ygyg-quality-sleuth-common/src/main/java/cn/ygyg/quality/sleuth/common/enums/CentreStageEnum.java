package cn.ygyg.quality.sleuth.common.enums;

/**
 * 质控中心阶段
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/27 14:49
 * @menu 质控中心阶段
 */
public enum CentreStageEnum {
    BEFORE_PRODUCTION(1,"产前阶段"),
    PRODUCTION(2,"生产阶段"),
    MOVE(3,"运营阶段");
    private Integer code;
    private String desc;

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    CentreStageEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
