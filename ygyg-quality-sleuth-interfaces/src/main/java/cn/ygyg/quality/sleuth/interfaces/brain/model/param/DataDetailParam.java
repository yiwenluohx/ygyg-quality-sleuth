package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 异常数据明细
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/18 11:18
 * @menu 异常数据明细
 */
public class DataDetailParam extends ProcessedListParam implements Serializable {
    @ApiModelProperty(value = "处理状态")
    private Integer disposeState;

    public Integer getDisposeState() {
        return disposeState;
    }

    public void setDisposeState(Integer disposeState) {
        this.disposeState = disposeState;
    }
}
