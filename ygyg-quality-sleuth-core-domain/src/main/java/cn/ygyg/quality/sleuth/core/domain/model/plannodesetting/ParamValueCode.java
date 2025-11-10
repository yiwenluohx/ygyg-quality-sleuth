package cn.ygyg.quality.sleuth.core.domain.model.plannodesetting;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/5 下午4:52
 * @menu
 */
public class ParamValueCode {

    /**
     * 标准值
     */
    private String standardItemName;
    private Long standardItemId;

    /**
     * 实测值
     */
    private String szValueName;
    private String szValueCode;

    /**
     * ProductionPlanOptEnums.class
     * 计划值
     */
    private String jhValueName;
    private String jhValueCode;



    public static ParamValueCode of(ItemRuleConfig itemRuleConfig){
       return BeanMapperUtils.copyProperties(itemRuleConfig,ParamValueCode.class);
    }

    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }

    public Long getStandardItemId() {
        return standardItemId;
    }

    public void setStandardItemId(Long standardItemId) {
        this.standardItemId = standardItemId;
    }

    public String getSzValueName() {
        return szValueName;
    }

    public void setSzValueName(String szValueName) {
        this.szValueName = szValueName;
    }

    public String getSzValueCode() {
        return szValueCode;
    }

    public void setSzValueCode(String szValueCode) {
        this.szValueCode = szValueCode;
    }

    public String getJhValueName() {
        return jhValueName;
    }

    public void setJhValueName(String jhValueName) {
        this.jhValueName = jhValueName;
    }

    public String getJhValueCode() {
        return jhValueCode;
    }

    public void setJhValueCode(String jhValueCode) {
        this.jhValueCode = jhValueCode;
    }
}
