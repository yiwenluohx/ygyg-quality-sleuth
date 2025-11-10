package cn.ygyg.quality.sleuth.common.enums;

/**
 * 质量异常协同信息-平台质量运营优化下拉框
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 11:34
 * @menu 质量异常协同信息-平台质量运营优化下拉框
 */
public enum PlatformQualityOptimizationEnum {

    ITEM_ADJUST(0,"质控项调整"),
    ADD_ITEM(1,"增加质控项"),
    DEL_ITEM(2,"减少质控项"),
    OTHER(3,"其他");
    private Integer code;
    private String desc;

    PlatformQualityOptimizationEnum(Integer code, String desc) {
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
