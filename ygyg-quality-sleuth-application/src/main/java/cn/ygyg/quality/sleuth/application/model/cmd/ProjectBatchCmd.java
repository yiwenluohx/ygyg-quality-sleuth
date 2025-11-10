package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;

/**
 * 批次参数
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/11 16:17
 * @menu 批次参数
 */
public class ProjectBatchCmd implements Serializable {
    private Long eid;

    private String batchNo;

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
