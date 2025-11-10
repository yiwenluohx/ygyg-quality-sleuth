package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;

import java.util.List;
import java.util.Map;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/11 下午2:20
 * @menu
 */
public class PlatformStandardInfo {

    private SleuthPlatformStandard sleuthPlatformStandard;

    /**
     * key 就是标准项Id
     */
    private Map<Long, SleuthPlatformStandardItem> itemDic;

    /**
     * key 就是标准项Id
     */
    private Map<Long, SleuthPlatformStandardItemSetting> itemSettings;


    public Map<Long, SleuthPlatformStandardItem> getItemDic() {
        return itemDic;
    }

    public void setItemDic(Map<Long, SleuthPlatformStandardItem> itemDic) {
        this.itemDic = itemDic;
    }

    public Map<Long, SleuthPlatformStandardItemSetting> getItemSettings() {
        return itemSettings;
    }

    public void setItemSettings(Map<Long, SleuthPlatformStandardItemSetting> itemSettings) {
        this.itemSettings = itemSettings;
    }

    public SleuthPlatformStandard getSleuthPlatformStandard() {
        return sleuthPlatformStandard;
    }

    public void setSleuthPlatformStandard(SleuthPlatformStandard sleuthPlatformStandard) {
        this.sleuthPlatformStandard = sleuthPlatformStandard;
    }
}
