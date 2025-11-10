package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProcessedListCmd;

import java.io.Serializable;

/**
 * 数据明细入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/18 11:11
 * @menu 数据明细入参
 */
public class DataDetailCmd extends ProcessedListCmd implements Serializable {
    /**
     * 处理状态
     */
    private Integer disposeState;

    public Integer getDisposeState() {
        return disposeState;
    }

    public void setDisposeState(Integer disposeState) {
        this.disposeState = disposeState;
    }
}
