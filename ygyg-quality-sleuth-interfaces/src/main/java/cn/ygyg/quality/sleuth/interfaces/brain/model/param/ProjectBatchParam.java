package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import java.io.Serializable;

/**
 * 质控中心实例详情 批次列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/11 16:21
 * @menu 质控中心实例详情 批次列表入参
 */
public class ProjectBatchParam implements Serializable {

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
