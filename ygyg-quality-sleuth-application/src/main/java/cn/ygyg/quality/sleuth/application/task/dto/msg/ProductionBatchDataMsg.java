package cn.ygyg.quality.sleuth.application.task.dto.msg;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/2/8 上午10:25
 * @menu
 */
public class ProductionBatchDataMsg extends IotCheckDataMsg {
    private List<String> goodsCodes;

    private Long productionBatchId;

    public List<String> getGoodsCodes() {
        return goodsCodes;
    }

    public void setGoodsCodes(List<String> goodsCodes) {
        this.goodsCodes = goodsCodes;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }
}
