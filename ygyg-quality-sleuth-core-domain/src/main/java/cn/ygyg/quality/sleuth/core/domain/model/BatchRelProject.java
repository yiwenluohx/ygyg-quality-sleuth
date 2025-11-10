package cn.ygyg.quality.sleuth.core.domain.model;

import java.io.Serializable;
import java.util.Date;

/**
 * 批次关联实例-批次信息
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/26 15:29
 * @menu 批次关联实例-批次信息
 */
public class BatchRelProject implements Serializable {

    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 生产批次id
     */
    private Long batchId;
    /**
     * 生产批次号
     */
    private String batchNo;
    /**
     * 生产日期
     */
    private Date productionDate;

    public BatchRelProject() {
    }

    public BatchRelProject(String goodsCode, Long batchId, String batchNo, Date productionDate) {
        this.goodsCode = goodsCode;
        this.batchId = batchId;
        this.batchNo = batchNo;
        this.productionDate = productionDate;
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
     * Gets the value of batchId. *
     *
     * @return the value of batchId
     */
    public Long getBatchId() {
        return batchId;
    }

    /**
     * Sets the batchId.
     *
     * <p>You can use getBatchId() to get the value of batchId</p>
     *
     * @param batchId batchId
     */
    public void setBatchId(Long batchId) {
        this.batchId = batchId;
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
