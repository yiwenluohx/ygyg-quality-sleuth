package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 通过生产批次id集合查询出关联的实例id和名称
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/12 上午8:49
 * @menu 通过生产批次id集合查询出关联的实例id和名称
 */
public class BrainProjectProductionBatchBo implements Serializable {

    /**
     * 实例id
     */
    private Long projectId;

    /**
     * 实例名称
     */
    private String projectName;

    /**
     * 批次id
     */
    private Long productionBatchId;

    /**
     * Gets the value of projectId.
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId. *
     * <p>You can use getProjectId() to get the value of projectId</p>
     * * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of projectName.
     *
     * @return the value of projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * Sets the projectName. *
     * <p>You can use getProjectName() to get the value of projectName</p>
     * * @param projectName projectName
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * Gets the value of productionBatchId.
     *
     * @return the value of productionBatchId
     */
    public Long getProductionBatchId() {
        return productionBatchId;
    }

    /**
     * Sets the productionBatchId. *
     * <p>You can use getProductionBatchId() to get the value of productionBatchId</p>
     * * @param productionBatchId productionBatchId
     */
    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }
}
