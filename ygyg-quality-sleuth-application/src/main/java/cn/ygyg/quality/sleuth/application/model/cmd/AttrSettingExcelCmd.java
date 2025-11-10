package cn.ygyg.quality.sleuth.application.model.cmd;

import com.google.common.collect.Maps;

import java.util.Map;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/22 下午3:17
 * @menu
 */
public class AttrSettingExcelCmd {
    //"最大值", "是否包含最大值", "最小值", "是否包含最小值"

    /******* 属性 集合 ***/
    private Map<String,String> attrSet = Maps.newHashMap();;

    private String max;

    private String min;

    private String maxInclude;

    private String minInclude;

    /**
     * code
     */
    private String  attrSetCode;

    public Map<String, String> getAttrSet() {
        return attrSet;
    }

    public void setAttrSet(Map<String, String> attrSet) {
        this.attrSet = attrSet;
    }

    public String getMax() {
        return max;
    }

    public void setMax(String max) {
        this.max = max;
    }

    public String getMin() {
        return min;
    }

    public void setMin(String min) {
        this.min = min;
    }

    public String getMaxInclude() {
        return maxInclude;
    }

    public void setMaxInclude(String maxInclude) {
        this.maxInclude = maxInclude;
    }

    public String getMinInclude() {
        return minInclude;
    }

    public void setMinInclude(String minInclude) {
        this.minInclude = minInclude;
    }

    public String getAttrSetCode() {
        return attrSetCode;
    }

    public void setAttrSetCode(String attrSetCode) {
        this.attrSetCode = attrSetCode;
    }
}
