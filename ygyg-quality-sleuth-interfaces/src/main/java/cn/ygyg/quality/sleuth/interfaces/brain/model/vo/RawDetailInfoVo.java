package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import javax.persistence.Column;
import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/17 13:57
 * @menu
 */
public class RawDetailInfoVo implements Serializable {
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    private String enterpriseName;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 唯一类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 传感器等编码
     * Code generator automatic generation
     */
    private String snCode;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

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
}
