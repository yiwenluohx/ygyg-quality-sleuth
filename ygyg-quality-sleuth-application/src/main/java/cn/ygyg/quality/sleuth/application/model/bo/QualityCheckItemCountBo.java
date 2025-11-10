package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 质检项统计结果
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/18 19:01
 */
public class QualityCheckItemCountBo implements Serializable {

    /**
     * 企业id
     */
    private String enterpriseId;
    /**
     * 收货单号
     */
    private String receiveNo;
    /**
     * 类目编码
     */
    private String categoryUniqueCode;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 任务编号
     */
    private String taskNo;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 质检项名称
     */
    private String itemName;
    /**
     * 检测数量
     */
    private String totalNum;
    /**
     * 合格数量
     */
    private Long trueNum;
    /**
     * 不合格数量
     */
    private Long falseNum;

    /**
     * 样品合格数
     */
    private Long sampleTrueNum;
    /**
     * 样品不合格数
     */
    private Long sampleFalseNum;


    private String checkTime;

    /**
     * 仓库名称
     */
    private String wareHouseName;


    public String getWareHouseName() {
        return wareHouseName;
    }

    public void setWareHouseName(String wareHouseName) {
        this.wareHouseName = wareHouseName;
    }

    public String getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(String checkTime) {
        this.checkTime = checkTime;
    }

    public Long getSampleTrueNum() {
        return sampleTrueNum;
    }

    public void setSampleTrueNum(Long sampleTrueNum) {
        this.sampleTrueNum = sampleTrueNum;
    }

    public Long getSampleFalseNum() {
        return sampleFalseNum;
    }

    public void setSampleFalseNum(Long sampleFalseNum) {
        this.sampleFalseNum = sampleFalseNum;
    }

    public String getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(String enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getReceiveNo() {
        return receiveNo;
    }

    public void setReceiveNo(String receiveNo) {
        this.receiveNo = receiveNo;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getTaskNo() {
        return taskNo;
    }

    public void setTaskNo(String taskNo) {
        this.taskNo = taskNo;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(String totalNum) {
        this.totalNum = totalNum;
    }

    public Long getTrueNum() {
        return trueNum;
    }

    public void setTrueNum(Long trueNum) {
        this.trueNum = trueNum;
    }

    public Long getFalseNum() {
        return falseNum;
    }

    public void setFalseNum(Long falseNum) {
        this.falseNum = falseNum;
    }
}
