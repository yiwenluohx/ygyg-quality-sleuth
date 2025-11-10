package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 批次已检单品数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/3 15:21
 */
public class EntBatchProducedCountBo implements Serializable {
    /**
     * 批次ID
     */
    private Long productionBatchId;
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 类目code
     */
    private String categoryUniqueCode;
    /**
     * 单品数量
     */
    private Long codeNum;

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getCodeNum() {
        return codeNum;
    }

    public void setCodeNum(Long codeNum) {
        this.codeNum = codeNum;
    }
}
