package cn.ygyg.quality.sleuth.common.enums;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 14:05
 * @menu
 */
public enum qualityIndexViewEnum {
    wb(0, "误报率"),
    lb(1,"漏报率"),
    dx(2,"掉线率"),
    other(3,"其他"),
    YL(4, "原料"),
    JY(5, "静液"),
    zxc(6, "中心仓质检"),
    QUALITY_PROBLEM(7, "中心仓质检");
    private int code;
    public String desc;


    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    qualityIndexViewEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
