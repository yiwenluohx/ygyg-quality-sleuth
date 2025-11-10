package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * 模板状态
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 13:58
 * @menu 模板状态
 */
public enum TemplateNodeTypeEnum {

    REAL_TIME(0, "实时监控"),
    LABORATORY(1, "实验监控");

    private int type;

    private String desc;


    TemplateNodeTypeEnum(int type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    /**
     * Gets the value of type. *
     *
     * @return the value of type
     */
    public int getType() {
        return type;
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
     * 所有type
     */
    public static Supplier<List<Integer>> allType = () -> Arrays.stream(TemplateNodeTypeEnum.values()).map(e -> e.getType()).collect(Collectors.toList());
}
