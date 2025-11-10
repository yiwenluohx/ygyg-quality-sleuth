package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 批次项检测统计结果
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/7 14:33
 */
public class EntBatchResultCountBo implements Serializable {
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 批次id
     */
    private Long productionBatchId;
    /**
     * 不合格数
     */
    private Integer unqualifiedNum;
    /**
     * 无效数
     */
    private Integer invalidNum;
    /**
     * 不达标数
     */
    private Integer notComplianceNum;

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

    public Integer getUnqualifiedNum() {
        return unqualifiedNum;
    }

    public void setUnqualifiedNum(Integer unqualifiedNum) {
        this.unqualifiedNum = unqualifiedNum;
    }

    public Integer getInvalidNum() {
        return invalidNum;
    }

    public void setInvalidNum(Integer invalidNum) {
        this.invalidNum = invalidNum;
    }

    public Integer getNotComplianceNum() {
        return notComplianceNum;
    }

    public void setNotComplianceNum(Integer notComplianceNum) {
        this.notComplianceNum = notComplianceNum;
    }
}
