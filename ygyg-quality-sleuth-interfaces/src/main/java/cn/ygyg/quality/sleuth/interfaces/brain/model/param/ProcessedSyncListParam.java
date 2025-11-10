package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 协同意见列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 19:44
 * @menu 协同意见列表
 */
public class ProcessedSyncListParam extends ProcessedListParam implements Serializable {
    @ApiModelProperty(value = "分页信息")
    private PagerModel pagerModel;

    public PagerModel getPagerModel() {
        return pagerModel;
    }

    public void setPagerModel(PagerModel pagerModel) {
        this.pagerModel = pagerModel;
    }
}
