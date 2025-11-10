package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.ygyg.framework.core.bo.PageQueryBo;

import java.io.Serializable;
import java.util.Date;

/**
 * 批次维度 数据对比列表入参
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/25 19:00
 * @menu 批次维度 数据对比列表入参
 */
public class BatchDeviateCmd extends PageQueryBo implements Serializable {
    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 类目
     */
    private String categoryUniqueCode;
    /**
     * 商品Code
     */
    private String goodsCode;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 产线
     */
    private String productLine;
    /**
     * 排序规则
     */
    private Integer orderType;
    /**
     * 开始时间
     */
    private Date startTime;
    /**
     * 结束时间
     */
    private Date endTime;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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

    public String getProductLine() {
        return productLine;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public void setProductLine(String productLine) {
        this.productLine = productLine;
    }

    public Integer getOrderType() {
        return orderType;
    }

    public void setOrderType(Integer orderType) {
        this.orderType = orderType;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }
}
