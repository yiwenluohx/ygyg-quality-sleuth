package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 批次结果统计（未处理的）
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/13 14:34
 */
public class EntBatchCountBo implements Serializable {
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 批次id
     */
    private Long productionBatchId;
    /**
     * 检测项
     */
    private Integer resultCode;
    /**
     * 数量
     */
    private Integer num;

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }
}
