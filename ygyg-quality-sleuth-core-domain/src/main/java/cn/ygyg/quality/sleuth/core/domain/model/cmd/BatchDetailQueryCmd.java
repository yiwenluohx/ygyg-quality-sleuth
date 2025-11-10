package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 10:47
 * @menu 批次详情入参
 */
public class BatchDetailQueryCmd extends PagerModel {
    /**
     * 质检要项事件主键
     */
    private Long projectNodeSettingId;
    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    private Long productionBatchId;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }
}
