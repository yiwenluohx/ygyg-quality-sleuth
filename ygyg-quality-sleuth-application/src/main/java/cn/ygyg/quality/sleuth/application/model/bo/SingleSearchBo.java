package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 12:56
 * @menu 单品列表出参
 */
public class SingleSearchBo {
    /**
     * 实例主键
     * Code generator automatic generation
     */
    private Long projectId;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 检测质控项数
     * Code generator automatic generation
     */
    private Integer checkItemCount;
    /**
     * 不合格质控项数
     */
    private Integer failItemCount;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private String iotCheckTime;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private String createTime;
    /**
     * 商品Code
     * Code generator automatic generation
     */
    private String goodsCode;
    /**
     * 商品名称
     * Code generator automatic generation
     */
    private String goodsName;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     *类目名称
     * Code generator automatic generation
     */
    private String categoryNamePath;

    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    private Long productionBatchId;
    /**
     * 检测状态：0：未完成，1：已完成
     * Code generator automatic generation
     */
    private Integer checkStatus;
    /**
     * 检测结果：1:合格，2：不合格
     * Code generator automatic generation
     */
    private Integer resultStatus;
    /**
     * 单品已检项总数
     * Code generator automatic generation
     */
    private Integer singleItemCheckedNum;
    /**
     * 批次已检项总数
     * Code generator automatic generation
     */
    private Integer batchItemCheckedNum;
    /**
     * 单品要检测项总数
     * Code generator automatic generation
     */
    private Integer singleItemTotalNum;

    public Integer getCheckStatus() {
        return checkStatus;
    }

    public void setCheckStatus(Integer checkStatus) {
        this.checkStatus = checkStatus;
    }

    public Integer getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(Integer resultStatus) {
        this.resultStatus = resultStatus;
    }

    public Integer getSingleItemCheckedNum() {
        return singleItemCheckedNum;
    }

    public void setSingleItemCheckedNum(Integer singleItemCheckedNum) {
        this.singleItemCheckedNum = singleItemCheckedNum;
    }

    public Integer getBatchItemCheckedNum() {
        return batchItemCheckedNum;
    }

    public void setBatchItemCheckedNum(Integer batchItemCheckedNum) {
        this.batchItemCheckedNum = batchItemCheckedNum;
    }

    public Integer getSingleItemTotalNum() {
        return singleItemTotalNum;
    }

    public void setSingleItemTotalNum(Integer singleItemTotalNum) {
        this.singleItemTotalNum = singleItemTotalNum;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public Integer getCheckItemCount() {
        return checkItemCount;
    }

    public void setCheckItemCount(Integer checkItemCount) {
        this.checkItemCount = checkItemCount;
    }

    public Integer getFailItemCount() {
        return failItemCount;
    }

    public void setFailItemCount(Integer failItemCount) {
        this.failItemCount = failItemCount;
    }

    public String getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(String iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }
}
