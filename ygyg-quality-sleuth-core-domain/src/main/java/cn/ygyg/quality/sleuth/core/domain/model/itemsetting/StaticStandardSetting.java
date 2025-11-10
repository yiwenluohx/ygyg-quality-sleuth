package cn.ygyg.quality.sleuth.core.domain.model.itemsetting;



import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import com.google.common.collect.Lists;

import java.io.Serializable;
import java.util.List;

/**
 * 静态标准
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/8/31 19:56
 * @menu
 */
public class StaticStandardSetting implements Serializable {


    private Long standardItemSettingId;

    /**
     * 类目code
     */
    private String categoryUniqueCode;

    /**
     * RATION(0, "定量"),PROPERTY(1, "定性"),ENUMS(2,"枚举"),YES_NO(3,"判断")
     */
    private Integer standardType;
    /**
     * 值域类型 0未知 1通用标准 2属性
     */
    private Integer computeType = 0 ;


    /**
     * 定量标准详情
     */
    private StandardRationSetting standardRationSetting;


    /**
     * 定量非标准详情
     */
    private AttrSetRationSetting attrSetRationSetting;


    /**
     * 定性
     */
    private QualitativeSetting qualitativeSetting;

    /**
     * 枚举
     */
    private EnumsSetting enumsSetting;

    /**
     * 结果判定
     */
    private JudgeSetting judgeSetting;

    /**
     * Gets the value of standardItemSettingId. *
     *
     * @return the value of standardItemSettingId
     */
    public Long getStandardItemSettingId() {
        return standardItemSettingId;
    }

    /**
     * Sets the standardItemSettingId.
     *
     * <p>You can use getStandardItemSettingId() to get the value of standardItemSettingId</p>
     *
     * @param standardItemSettingId standardItemSettingId
     */
    public void setStandardItemSettingId(Long standardItemSettingId) {
        this.standardItemSettingId = standardItemSettingId;
    }

    /**
     * Gets the value of standardType. *
     *
     * @return the value of standardType
     */
    public Integer getStandardType() {
        return standardType;
    }

    /**
     * Sets the standardType.
     *
     * <p>You can use getStandardType() to get the value of standardType</p>
     *
     * @param standardType standardType
     */
    public void setStandardType(Integer standardType) {
        this.standardType = standardType;
    }

    /**
     * Gets the value of computeType. *
     *
     * @return the value of computeType
     */
    public Integer getComputeType() {
        return computeType;
    }

    /**
     * Sets the computeType.
     *
     * <p>You can use getComputeType() to get the value of computeType</p>
     *
     * @param computeType computeType
     */
    public void setComputeType(Integer computeType) {
        this.computeType = computeType;
    }


    public StandardRationSetting getStandardRationSetting() {
        return standardRationSetting;
    }

    public void setStandardRationSetting(StandardRationSetting standardRationSetting) {
        this.standardRationSetting = standardRationSetting;
    }

    public AttrSetRationSetting getAttrSetRationSetting() {
        return attrSetRationSetting;
    }

    public void setAttrSetRationSetting(AttrSetRationSetting attrSetRationSetting) {
        this.attrSetRationSetting = attrSetRationSetting;
    }

    public QualitativeSetting getQualitativeSetting() {
        return qualitativeSetting;
    }

    public void setQualitativeSetting(QualitativeSetting qualitativeSetting) {
        this.qualitativeSetting = qualitativeSetting;
    }

    public EnumsSetting getEnumsSetting() {
        return enumsSetting;
    }

    public void setEnumsSetting(EnumsSetting enumsSetting) {
        this.enumsSetting = enumsSetting;
    }

    public JudgeSetting getJudgeSetting() {
        return judgeSetting;
    }

    public void setJudgeSetting(JudgeSetting judgeSetting) {
        this.judgeSetting = judgeSetting;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }


    public List<Setting> getSetting(Integer standardType){
        Setting setting = setting(standardType);
        return setting ==null ? Lists.newArrayList() : Lists.newArrayList(setting(standardType));
    }

    private Setting setting(Integer standardType){
        StandardTypeEnum typeEnum = StandardTypeEnum.parse(standardType);
        switch (typeEnum){
            case RATION:
                return computeType == ComputeTypeEnum.STANDARD.getCode() ? standardRationSetting : attrSetRationSetting;
            case PROPERTY:
                return qualitativeSetting;
            case YES_NO:
                return judgeSetting;
            case ENUMS:
                return enumsSetting;
            default:
                return null;
        }
    }
}
