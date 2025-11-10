package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;

/**
 * 中心仓数据对比参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/26 14:03
 */
public class InStorageBatchCmd implements Serializable {

    /**
     * 企业ID
     */
    private Long enterpriseId;
    /**
     * 商品code
     */
    private String goodsCode;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 质检项类型
     */
    private Integer measureItemType;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Integer getMeasureItemType() {
        return measureItemType;
    }

    public void setMeasureItemType(Integer measureItemType) {
        this.measureItemType = measureItemType;
    }
}
