package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationSetting;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/21 下午2:00
 * @menu
 */
public class AttrSetRationSettingBo extends RationSetting {

    /**
     * 类目属性
     */
    private List<String> attrItem;

    private String categoryName;
    private String itemName;
    //private String computeWayName;

    /**
     * 属性组合与配置
     */
    private List<AttrRationSetting> rationRuleSetting;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public List<String> getAttrItem() {
        return attrItem;
    }

    public void setAttrItem(List<String> attrItem) {
        this.attrItem = attrItem;
    }

    public List<AttrRationSetting> getRationRuleSetting() {
        return rationRuleSetting;
    }

    public void setRationRuleSetting(List<AttrRationSetting> rationRuleSetting) {
        this.rationRuleSetting = rationRuleSetting;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
