package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 批次列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/12/16 15:03
 * @menu 批次列表
 */
public class BatchInfoListParam implements Serializable {

    /**
     * 排产计划ID
     */
    @ApiModelProperty(value = "排产计划ID")
    @NotNull(message = "排产计划ID不能为空")
    private Long productionBatchId;

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }
}
