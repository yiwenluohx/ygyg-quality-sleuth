package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 实例配置的生产计划bo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/16 下午2:27
 * @menu 实例配置的生产计划bo
 */
public class ProjectBatchBo implements Serializable {

    /**
     * 实例id
     */
    private Long projectId;

    /**
     * 批次id
     */
    private Long batchId;

    /**
     * 批次号
     */
    private String batchNo;

    public ProjectBatchBo() {
    }

    public ProjectBatchBo(Long projectId, Long batchId, String batchNo) {
        this.batchId = batchId;
        this.projectId = projectId;
        this.batchNo = batchNo;
    }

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
     * Gets the value of batchId.
     *
     * @return the value of batchId
     */
    public Long getBatchId() {
        return batchId;
    }

    /**
     * Sets the batchId. *
     * <p>You can use getBatchId() to get the value of batchId</p>
     * * @param batchId batchId
     */
    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }

    /**
     * Gets the value of batchNo.
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo. *
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     * * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
