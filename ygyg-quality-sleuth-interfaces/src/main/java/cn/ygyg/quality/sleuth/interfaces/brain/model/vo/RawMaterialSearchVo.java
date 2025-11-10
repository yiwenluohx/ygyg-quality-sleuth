package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;


import javax.persistence.Column;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 13:59
 * @menu
 */
public class RawMaterialSearchVo {


    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    private Long productionBatchId;

    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 单间编号
     * Code generator automatic generation
     */
    private String snCode;

    /**
     * 最后检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;
    /**
     * 检测样本合格数
     */
    private Integer qualifiedCount;
    /**
     * 检测样本不合格数
     */
    private Integer disqualificationCount;
    /**
     * 检测样本失效数
     */
    private Integer loseEfficacyCount;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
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

    public String getSnCode() {
        return snCode;
    }

    public void setSnCode(String snCode) {
        this.snCode = snCode;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
    }

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Integer getQualifiedCount() {
        return qualifiedCount;
    }

    public void setQualifiedCount(Integer qualifiedCount) {
        this.qualifiedCount = qualifiedCount;
    }

    public Integer getDisqualificationCount() {
        return disqualificationCount;
    }

    public void setDisqualificationCount(Integer disqualificationCount) {
        this.disqualificationCount = disqualificationCount;
    }

    public Integer getLoseEfficacyCount() {
        return loseEfficacyCount;
    }

    public void setLoseEfficacyCount(Integer loseEfficacyCount) {
        this.loseEfficacyCount = loseEfficacyCount;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }
}
