package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 物联数据监控统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/20 13:47
 */
public class SleuthIotCountBo implements Serializable {

    /**
     * 质控待处理数量
     */
    private Long pendingCount;
    /**
     * 报警数量
     */
    private Long msgCount;


    public Long getPendingCount() {
        return pendingCount;
    }

    public void setPendingCount(Long pendingCount) {
        this.pendingCount = pendingCount;
    }

    public Long getMsgCount() {
        return msgCount;
    }

    public void setMsgCount(Long msgCount) {
        this.msgCount = msgCount;
    }
}
