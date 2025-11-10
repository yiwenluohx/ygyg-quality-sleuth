package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.quality.sleuth.core.domain.model.GoodsAttr;

import java.io.Serializable;
import java.util.Date;

/**
 * 追溯码内容信息类
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/9/5 14:42
 * @menu 追溯码内容信息类
 */
public class TraceCodeInfoBo implements Serializable {

    /**
     * 追溯码
     */
    private String traceCode;
    /**
     * 商品编码
     */
    private String goodsCode;
    /**
     * 生产批次号
     */
    private String batchNo;
    /**
     * 类目信息
     */
    private String categoryUniqueCode;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /** 生产日期 */
    private Date productionDate;


    /**
     * Gets the value of traceCode. *
     *
     * @return the value of traceCode
     */
    public String getTraceCode() {
        return traceCode;
    }

    /**
     * Sets the traceCode.
     *
     * <p>You can use getTraceCode() to get the value of traceCode</p>
     *
     * @param traceCode traceCode
     */
    public void setTraceCode(String traceCode) {
        this.traceCode = traceCode;
    }

    /**
     * Gets the value of goodsCode. *
     *
     * @return the value of goodsCode
     */
    public String getGoodsCode() {
        return goodsCode;
    }

    /**
     * Sets the goodsCode.
     *
     * <p>You can use getGoodsCode() to get the value of goodsCode</p>
     *
     * @param goodsCode goodsCode
     */
    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    /**
     * Gets the value of batchNo. *
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo.
     *
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     *
     * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of categoryUniqueCode. *
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode.
     *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    /**
     * Gets the value of enterpriseId. *
     *
     * @return the value of enterpriseId
     */
    public Long getEnterpriseId() {
        return enterpriseId;
    }

    /**
     * Sets the enterpriseId.
     *
     * <p>You can use getEnterpriseId() to get the value of enterpriseId</p>
     *
     * @param enterpriseId enterpriseId
     */
    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    /**
     * Gets the value of productionDate. *
     *
     * @return the value of productionDate
     */
    public Date getProductionDate() {
        return productionDate;
    }

    /**
     * Sets the productionDate.
     *
     * <p>You can use getProductionDate() to get the value of productionDate</p>
     *
     * @param productionDate productionDate
     */
    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }

}
