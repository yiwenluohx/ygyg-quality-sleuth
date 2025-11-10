package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;

import java.io.Serializable;

/**
 * 质量标准项 分页传参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/12 14:13
 * @menu 平台质量标准项 分页传参
 */
public class PlatformStandardItemCmd extends PagerModel implements Serializable {

    private SleuthPlatformStandardItem sleuthPlatformStandardItem;

    public SleuthPlatformStandardItem getSleuthPlatformStandardItem() {
        return sleuthPlatformStandardItem;
    }

    public void setSleuthPlatformStandardItem(SleuthPlatformStandardItem sleuthPlatformStandardItem) {
        this.sleuthPlatformStandardItem = sleuthPlatformStandardItem;
    }
}
