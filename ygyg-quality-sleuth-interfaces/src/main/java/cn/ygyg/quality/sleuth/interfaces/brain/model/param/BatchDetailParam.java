package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

import javax.persistence.Column;
import javax.validation.constraints.NotNull;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 10:47
 * @menu 批次详情入参
 */
public class BatchDetailParam extends PagerModel {
    /**
     * 质检要项事件主键
     */
    @NotNull(message = "质检要项事件主键为空")
    private Long projectNodeSettingId;
    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    @NotNull(message = "排产计划主键ID为空")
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
