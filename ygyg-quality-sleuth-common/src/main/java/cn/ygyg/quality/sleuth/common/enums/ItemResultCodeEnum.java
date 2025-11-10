package cn.ygyg.quality.sleuth.common.enums;

import com.google.common.collect.Lists;

import java.util.Arrays;
import java.util.List;

public enum ItemResultCodeEnum {
    NOT_CHECK(0, "未检测", 0),
    QUALIFIED(1, "合格", 0),
    UNQUALIFIED(2, "不合格", 1),
    INVALID(3, "无效", 1 << 1),
    ;

    private int code;

    private String desc;

    private long computeCode;

    ItemResultCodeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public int getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static ItemResultCodeEnum parse(int code) {
        return Arrays.stream(values()).filter(x -> x.getCode() == code).findAny().orElse(null);
    }


    public static String parseCode(int code) {
        ItemResultCodeEnum codeEnum = parse(code);
        return codeEnum == null ? "" : codeEnum.getDesc();
    }

    public static ItemResultCodeEnum parse(Boolean bln) {
        return bln ? ItemResultCodeEnum.QUALIFIED : ItemResultCodeEnum.UNQUALIFIED;
    }

    ItemResultCodeEnum(int code, String desc, long computeCode) {
        this.code = code;
        this.desc = desc;
        this.computeCode = computeCode;
    }

    public long getComputeCode() {
        return computeCode;
    }

    /**
     * 检测项状态算出 质检项的状态
     *
     * @param itemDetailsStatus
     * @return
     */
    public static ItemResultCodeEnum compute(List<ItemResultCodeEnum> itemDetailsStatus) {
        Long computeValue = itemDetailsStatus.stream().map(it -> it.getComputeCode()).reduce((i, h) -> i | h).get();
        // 合格 0 0
        //不合格0 1
        //无效  1 0
        //第一位 是1 就是不合格
        if ((computeValue & 1) == 1) {
            return ItemResultCodeEnum.UNQUALIFIED;
        }
        //第二位 是1肯定是无效
        if ((computeValue & (1 << 1)) == (1 << 1)) {
            return ItemResultCodeEnum.INVALID;
        }

        return ItemResultCodeEnum.QUALIFIED;
    }

    public static void main(String[] args) {
        List<ItemResultCodeEnum> itemDetailsStatus = Lists.newArrayList();
        itemDetailsStatus.add(ItemResultCodeEnum.INVALID);
        itemDetailsStatus.add(ItemResultCodeEnum.INVALID);
        itemDetailsStatus.add(ItemResultCodeEnum.INVALID);
        itemDetailsStatus.add(ItemResultCodeEnum.UNQUALIFIED);
        ItemResultCodeEnum compute = ItemResultCodeEnum.compute(itemDetailsStatus);
        System.out.println(compute.desc);
    }
}
