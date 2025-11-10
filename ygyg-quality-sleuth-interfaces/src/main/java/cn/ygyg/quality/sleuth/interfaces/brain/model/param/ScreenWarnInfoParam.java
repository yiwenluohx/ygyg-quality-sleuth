package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotNull;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/11 5:27 PM
 * @menu
 */
public class ScreenWarnInfoParam {

    /**
     * 企业ID
     */
    @NotNull(message = "enterpriseId is null")
    private Long enterpriseId;

    /**
     * 项名称
     */
    @NotNull(message = "itemName is null")
    private String itemName;

    /**
     * 批次
     */
    @NotNull(message = "batchNo is null")
    private String batchNo;


    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
