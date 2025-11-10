package cn.ygyg.quality.sleuth.application.model.cmd;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 批次列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/16 15:03
 * @menu 批次列表
 */
public class BatchInfoListCmd implements Serializable {
    /**
     * 排产计划
     */
    private Long productionBatchId;
    private Long eid;

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }
}
