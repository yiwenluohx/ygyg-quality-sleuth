package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/8/2 15:53
 * @menu
 */
public enum MeasureItemTypeEnum {
    WALL_THICKNESS(0, "壁厚"),
    MEAN_OUTSIDE_DIAMETER(1, "平均外径");

    MeasureItemTypeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    private int code;

    private String desc;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public static MeasureItemTypeEnum parse(int code) {
        return Arrays.stream(values()).filter(x -> x.getCode() == code).findAny().orElse(null);
    }

    public static String parseCode(int code) {
        MeasureItemTypeEnum codeEnum = parse(code);
        return codeEnum == null ? "" : codeEnum.getDesc();
    }
}
