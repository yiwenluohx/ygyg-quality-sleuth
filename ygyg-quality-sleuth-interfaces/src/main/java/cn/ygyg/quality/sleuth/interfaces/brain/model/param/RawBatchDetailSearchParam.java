package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.quality.framework.core.pager.PagerModel;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 13:50
 * @menu
 */
public class RawBatchDetailSearchParam extends PagerModel {
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 单件编号
     * Code generator automatic generation
     */
    private String snCode;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }
}
