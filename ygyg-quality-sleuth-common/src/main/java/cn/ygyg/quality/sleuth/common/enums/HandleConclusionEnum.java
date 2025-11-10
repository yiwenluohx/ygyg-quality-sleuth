package cn.ygyg.quality.sleuth.common.enums;

/**
 * 质量异常协同信息-处理结论
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 11:19
 * @menu 质量异常协同信息-处理结论
 */
public enum HandleConclusionEnum {
    QUALITY_PROBLEM(0,"质量问题"),
    NOT_QUALITY_PROBLEM(1,"非质量问题");
    private Integer code;
    private String desc;

    HandleConclusionEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static String parseDesc(Integer code){
        for (HandleConclusionEnum h:HandleConclusionEnum.values()) {
            if(code.equals(h.getCode())){
                return h.getDesc();
            }
        }
        return "";
    }

}
