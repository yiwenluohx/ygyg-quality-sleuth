package cn.ygyg.quality.sleuth.core.domain.model.blockchain;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/17 下午2:08
 * @menu
 */
public class BlockChainContent {


    /**
     * 唯一ID
     */
    private Long taskId;

    /**
     * 方案名称
     */
    private String planName;

    /**
     * 方案ID
     */
    private String planId;


    /**
     * 实例名称
     */
    private String projectName;

    /**
     * 实例ID
     */
    private String projectId;


    /**
     * 实例场景名称
     */
    private String sceneName;



    /**
     * 实例模块名称
     */
    private String modelName;


    /**
     *  项名称
     */
    private String itemName;

    /**
     * 实例项Id
     */
    private String itemId;

    /**
     * 供应商企业ID
     */
    private Long enterpriseId;


    /**
     * 企业名称
     */
    private String enterpriseName;


    /**
     * 商品code
     */
    private String goodsCode;


    /**
     * 商品名称
     */
    private String goodsName;


    /**
     * 类目Code
     */
    private String categoryUniqueCode;


    /**
     * 类目名称
     */
    private String categoryName;


    /**
     * 生产批次号
     */
    private String batchNo;

    /**
     * 生产计划ID
     */
    private Long productionBatchId;

    /**
     *  结果文案 合格 异常
     */
    private String result;

    /**
     * 详情hash
     */
    private String taskDetailHash;

    public Long getTaskId() {
        return taskId;
    }

    public void setTaskId(Long taskId) {
        this.taskId = taskId;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }


    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getSceneName() {
        return sceneName;
    }

    public void setSceneName(String sceneName) {
        this.sceneName = sceneName;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }


    public String getPlanId() {
        return planId;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }


    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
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

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getTaskDetailHash() {
        return taskDetailHash;
    }

    public void setTaskDetailHash(String taskDetailHash) {
        this.taskDetailHash = taskDetailHash;
    }
}
