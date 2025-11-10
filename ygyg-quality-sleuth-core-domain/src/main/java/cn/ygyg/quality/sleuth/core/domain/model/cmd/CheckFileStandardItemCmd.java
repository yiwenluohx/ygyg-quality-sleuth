package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;

import java.io.Serializable;

/**
 * 文件控制标准项 分页传参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 18:42
 * @menu 文件控制标准项 分页传参
 */
public class CheckFileStandardItemCmd extends PagerModel implements Serializable {

    private SleuthCheckFileStandardItem sleuthCheckFileStandardItem;

    public SleuthCheckFileStandardItem getSleuthCheckFileStandardItem() {
        return sleuthCheckFileStandardItem;
    }

    public void setSleuthCheckFileStandardItem(SleuthCheckFileStandardItem sleuthCheckFileStandardItem) {
        this.sleuthCheckFileStandardItem = sleuthCheckFileStandardItem;
    }
}
