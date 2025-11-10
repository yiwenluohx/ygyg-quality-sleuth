package cn.ygyg.quality.sleuth.common.enums;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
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
public enum TemplateNodeLevelEnum {

    LEVEL_0(0, "场景"),
    LEVEL_1(1, "模块");

    private int level;

    private String desc;

    TemplateNodeLevelEnum(int level, String desc) {
        this.level = level;
        this.desc = desc;
    }

    /**
     * Gets the value of level. *
     *
     * @return the value of level
     */
    public int getLevel() {
        return level;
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
     * 所有值
     */
    public static Supplier<List<Integer>> allLevel = () -> Arrays.stream(TemplateNodeLevelEnum.values()).map(e -> e.getLevel()).collect(Collectors.toList());

}
