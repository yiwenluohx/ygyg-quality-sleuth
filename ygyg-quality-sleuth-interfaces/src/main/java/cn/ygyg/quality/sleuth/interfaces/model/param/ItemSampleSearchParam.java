package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 指控项对应的样品列表查询参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/12 10:16
 */
public class ItemSampleSearchParam extends PagerModel implements Serializable {
    /**
     * 实例id
     */
    @NotNull(message = "实例id必传")
    private Long projectId;
    /**
     * 指控项名称
     */
    @NotNull(message = "质控项名称")
    private String itemName;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 批次id
     */
    @NotNull(message = "批次必传")
    private Long productionBatchId;


    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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
}
