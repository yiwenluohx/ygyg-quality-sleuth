package cn.ygyg.quality.sleuth.common.enums;

/**
 * 设备类型枚举
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/25 14:27
 * @menu 设备类型枚举
 */
public enum EquipmentTypeEnum {

    PLATFORM(0, "平台"), ENTERPEISE(1, "企业");

    private Integer code;
    private String desc;

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    EquipmentTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static String getByType(String code) {
        for (EquipmentTypeEnum typeEnum : values()) {
            if (typeEnum.getCode().equals(code)) {
                return typeEnum.desc;
            }
        }
        return null;
    }
}
