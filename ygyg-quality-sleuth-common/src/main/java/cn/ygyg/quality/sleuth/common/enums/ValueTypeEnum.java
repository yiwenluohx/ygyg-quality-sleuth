package cn.ygyg.quality.sleuth.common.enums;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/3/17 下午3:21
 * @menu
 */
public enum  ValueTypeEnum {

    SN(0),
    RAW(1);

    private  int code;

    ValueTypeEnum(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}


