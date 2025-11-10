
package cn.ygyg.quality.sleuth.common.enums.config;


import java.util.Arrays;
import java.util.Optional;

/**
 * ClassName: ComputeTypeEnum
 * Description: 值域类型
 * Author: suqingbo
 * Date: 2021/12/13 15:15
 * History:
 * <author>          <time>          <version>          <desc>
 * suqingbo          修改时间            1.0              TODO
 */
public enum ComputeTypeEnum {

    NON(0, "未知"),
    STANDARD(1, "通用标准"),
    ATTR(2, "属性");


    private int code;

    private String desc;

    ComputeTypeEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    /**
     * Gets the value of code. *
     *
     * @return the value of code
     */
    public int getCode() {
        return code;
    }


    /**
     * Gets the value of desc. *
     *
     * @return the value of desc
     */
    public String getDesc() {
        return desc;
    }


    /**
     * 转换
     *
     * @param code
     * @return
     */
    public static ComputeTypeEnum parse(int code) {
        Optional<ComputeTypeEnum> typeEnum = Arrays.stream(ComputeTypeEnum.values())
                .filter(item -> item.getCode() == code)
                .findAny();
        return typeEnum.isPresent() ? typeEnum.get() : null;
    }


    /**
     * 功能描述: 转换
     *
     * @param:
     * @return:
     * @auther: songdi
     * @date: 2022/1/12 下午1:45
     */
    public static String parseCode(int code) {
        ComputeTypeEnum typeEnum = parse(code);
        return typeEnum == null ? "" : typeEnum.getDesc();
    }

    /**
     * 是否定量
     * @param code
     * @return
     */
    public static boolean isRation(int code) {
        ComputeTypeEnum parse = parse(code);
        if (parse != null && (parse == ComputeTypeEnum.STANDARD || parse == ComputeTypeEnum.ATTR)) {
            return true;
        }
        return false;
    }
}
