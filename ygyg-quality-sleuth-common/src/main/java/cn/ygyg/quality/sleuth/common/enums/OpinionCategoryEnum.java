package cn.ygyg.quality.sleuth.common.enums;

/**
 * 质量异常协同信息-意见类别
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 11:13
 * @menu 质量异常协同信息-意见类别
 */
public enum OpinionCategoryEnum {

    CONCLUSION(0,"处理结论"),
    DISCUSS(1,"讨论意见");
    private Integer code;
    private String desc;

    OpinionCategoryEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

}
