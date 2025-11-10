package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 *
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/11 16:44
 */
public class TaskItemQueryCmd extends PagerModel implements Serializable {

    /**
     * 批次id
     */
    private Long productionBatchId;

    /**
     * 企业id
     */
    private Long enterpriseId;

    /**
     * 类目编码
     */
    private String categoryUniqueCode;

    /**
     * 检测结果
     */
    private List<Integer> resultCodes;

    public List<Integer> getResultCodes() {
        return resultCodes;
    }

    public void setResultCodes(List<Integer> resultCodes) {
        this.resultCodes = resultCodes;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }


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
}
