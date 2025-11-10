package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.model.ModifyLogInfo;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/2 17:17
 * @menu
 */
public class StandardChangeHintBo extends ModifyLogInfo {
    /**
     * 修改类型
     */
    private String modifyTypeName;
    /**
     * 标准更新时间
     */
    private String updateTime;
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

    public String getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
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

    public String getModifyTypeName() {
        return modifyTypeName;
    }

    public void setModifyTypeName(String modifyTypeName) {
        this.modifyTypeName = modifyTypeName;
    }
}
