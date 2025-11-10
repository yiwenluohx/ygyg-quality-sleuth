package cn.ygyg.quality.sleuth.common.enums;

/**
 * 收发货类型枚举
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2023/6/20 下午6:07
 * @menu 收发货类型枚举
 */
public enum ReceiptSendTypeEnum {

    SEND(1, "发货"),
    RECEIVE(2, "收货");


    private int type;
    private String desc;

    public int getType() {
        return type;
    }

    public String getDesc() {
        return desc;
    }

    ReceiptSendTypeEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }
}
