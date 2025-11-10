package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/23 11:29
 * @menu
 */
public class EquipmentImportBo implements Serializable {
    /**
     * 导入的总数
     */
    private Integer total;
    /**
     * 成功的数量
     */
    private Integer successCount;
    /**
     * 失败数量
     */
    private Integer failedCount;

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public Integer getSuccessCount() {
        return successCount;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public Integer getFailedCount() {
        return failedCount;
    }

    public void setFailedCount(Integer failedCount) {
        this.failedCount = failedCount;
    }
}
