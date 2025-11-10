package cn.ygyg.quality.sleuth.core.domain.model.bo;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午5:14
 * @menu
 */
public class PlatformStandardItemBo {

    private SleuthPlatformStandard platformStandard;

    private SleuthPlatformStandardItem standardItem;

    private SleuthPlatformStandardItemSetting standardItemSetting;


    public SleuthPlatformStandardItem getStandardItem() {
        return standardItem;
    }

    public void setStandardItem(SleuthPlatformStandardItem standardItem) {
        this.standardItem = standardItem;
    }

    public SleuthPlatformStandardItemSetting getStandardItemSetting() {
        return standardItemSetting;
    }

    public void setStandardItemSetting(SleuthPlatformStandardItemSetting standardItemSetting) {
        this.standardItemSetting = standardItemSetting;
    }

    public SleuthPlatformStandard getPlatformStandard() {
        return platformStandard;
    }

    public void setPlatformStandard(SleuthPlatformStandard platformStandard) {
        this.platformStandard = platformStandard;
    }
}
