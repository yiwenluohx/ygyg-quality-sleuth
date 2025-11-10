package cn.ygyg.quality.sleuth.interfaces.model.vo;

import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrRationSetting;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/7/22 下午5:32
 * @menu
 */
public class AttrRationSettingVo {

    /**
     * 配置
     */
    private AttrRationSetting attrRationSetting;

    /**
     * 属性值与项
     */
    private List<CategoryAttr> attrs;


    public AttrRationSetting getAttrRationSetting() {
        return attrRationSetting;
    }

    public void setAttrRationSetting(AttrRationSetting attrRationSetting) {
        this.attrRationSetting = attrRationSetting;
    }

    public List<CategoryAttr> getAttrs() {
        return attrs;
    }

    public void setAttrs(List<CategoryAttr> attrs) {
        this.attrs = attrs;
    }
}
