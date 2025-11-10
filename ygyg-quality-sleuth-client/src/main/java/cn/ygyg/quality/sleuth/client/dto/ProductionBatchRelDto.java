package cn.ygyg.quality.sleuth.client.dto;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/2/8 10:03
 * @menu
 */
public class ProductionBatchRelDto implements Serializable {
    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    private Long productionBatchId;
    /**
     * 0 未关联，1已关联
     */
    private Integer status;

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
