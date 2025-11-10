package cn.ygyg.quality.sleuth.common.enums.config;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

/**
 * ClassName: StandardTypeEnum
 * Description: 标准类型
 * Author: songdi
 * Date: 2021/12/17 上午10:53
 * History:
 * <author>          <time>          <version>          <desc>
 * songdi            2021/12/17          1.0              标准类型
 */
public enum StandardTypeCodeEnum {


    RATION_COMMON("0.1", "通用区间"),
    RATION_ATTR("0.2", "属性区间"),
    PROPERTY("1", "定性"),
    ENUMS("2", "枚举"),
    YES_NO("3", "判定"),
    NO_STANDARD("4", "没有标准");


    private String code;

    private String desc;


    StandardTypeCodeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }


    public String getCode() {
        return code;
    }
}

