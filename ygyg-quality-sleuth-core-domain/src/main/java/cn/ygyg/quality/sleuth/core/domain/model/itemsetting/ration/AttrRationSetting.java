package cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.Setting;
import org.apache.commons.lang3.StringUtils;

import java.io.Serializable;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午1:50
 * @menu
 */
public class AttrRationSetting implements Serializable, Setting {

    /**
     * 组合名称
     */
    private String attrSetName;

    /**
     * uuid
     */
    private String attrSetUUID;

    /**
     * 属性组合标准
     */
    private RationRuleSetting setting;

    public String getAttrSetName() {
        return attrSetName;
    }

    public void setAttrSetName(String attrSetName) {
        this.attrSetName = attrSetName;
    }

    public String getAttrSetUUID() {
        return attrSetUUID;
    }

    public void setAttrSetUUID(String attrSetUUID) {
        this.attrSetUUID = attrSetUUID;
    }

    public RationRuleSetting getSetting() {
        return setting;
    }

    public void setSetting(RationRuleSetting setting) {
        this.setting = setting;
    }


    public void check(){
        if(StringUtils.isBlank(attrSetUUID)||StringUtils.isBlank(attrSetName)){
            throw new ServiceException("属性值组合id或名称不能为空");
        }
        setting.check();
    }
}
