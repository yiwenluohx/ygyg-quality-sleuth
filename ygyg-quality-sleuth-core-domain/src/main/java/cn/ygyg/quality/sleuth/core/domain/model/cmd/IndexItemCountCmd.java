package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 指标项 质控异常统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 10:11
 */
public class IndexItemCountCmd extends CheckItemErrorBaseCmd implements Serializable {

    /**
     * 异常处理状态
     */
    private Integer status;


    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
