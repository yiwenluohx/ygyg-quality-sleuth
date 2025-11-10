package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.util.List;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/12 11:41
 */
public class ItemSampleSearchCmd extends PagerModel {
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 指控项名称
     */
    private String itemName;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 批次id
     */
    private Long productionBatchId;
    /**
     * 检测结果
     */
    private List<Integer> resultCodes;
    /**
     * 处理状态
     */
    private Integer disposeCode;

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

    public List<Integer> getResultCodes() {
        return resultCodes;
    }

    public void setResultCodes(List<Integer> resultCodes) {
        this.resultCodes = resultCodes;
    }

    public Integer getDisposeCode() {
        return disposeCode;
    }

    public void setDisposeCode(Integer disposeCode) {
        this.disposeCode = disposeCode;
    }
}
