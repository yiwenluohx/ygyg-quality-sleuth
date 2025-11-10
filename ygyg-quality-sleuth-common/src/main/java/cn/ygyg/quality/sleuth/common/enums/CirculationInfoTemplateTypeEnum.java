package cn.ygyg.quality.sleuth.common.enums;

/**
 * 流通信息模版类型枚举
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2023/6/20 下午5:57
 * @menu 流通信息模版类型枚举
 */
public enum CirculationInfoTemplateTypeEnum {

    UNKNOWN(0, "未知"),
    CONTAIN_WAREHOUSE(1, "包含仓"),
    NO_CONTAIN_WAREHOUSE(2, "不包含仓");


    private int type;
    private String desc;

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    CirculationInfoTemplateTypeEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }
}
