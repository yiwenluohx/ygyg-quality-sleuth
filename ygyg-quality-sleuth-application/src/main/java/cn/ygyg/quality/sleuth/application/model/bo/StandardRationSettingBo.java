package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午2:01
 * @menu
 */
public class StandardRationSettingBo extends RationSettingBo {


    private RationRuleSetting setting;


    public RationRuleSetting getSetting() {
        return setting;
    }

    public void setSetting(RationRuleSetting setting) {
        this.setting = setting;
    }
}
