package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration;


import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import org.apache.commons.lang3.StringUtils;

import java.util.Objects;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午2:01
 * @menu
 */
public class StandardRationSetting extends RationSetting implements Setting {


    private RationRuleSetting setting;

    public RationRuleSetting getSetting() {
        return setting;
    }

    public void setSetting(RationRuleSetting setting) {
        this.setting = setting;
    }



    public void check(){
        if(StringUtils.isBlank(getDataUnit())||StringUtils.isBlank(getDataUnitName())){
            throw new ServiceException("定量标准配置单位必填");
        }
        if(Objects.isNull(setting)){
            throw new ServiceException("定量标准配置范围不能为空");
        }
        setting.check();
    }
}
