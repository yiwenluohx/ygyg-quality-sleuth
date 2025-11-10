package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 *
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/11 16:44
 */
public class TaskItemQueryParam implements Serializable {

    /**
     * 批次id
     */
    @NotNull(message = "排产计划id不能为空")
    private Long productionBatchId;

    /**
     * 企业id
     */
    @NotNull(message = "企业id必传")
    private Long enterpriseId;
    /**
     * 类目编码
     */
    @NotNull(message = "类目必传")
    private String categoryUniqueCode;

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
