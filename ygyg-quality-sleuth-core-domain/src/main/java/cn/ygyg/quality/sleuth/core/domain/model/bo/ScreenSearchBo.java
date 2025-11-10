package cn.ygyg.quality.sleuth.core.domain.model.bo;

import org.apache.commons.lang3.StringUtils;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/6/11 2:45 PM
 * @menu
 */
public class ScreenSearchBo {

    /**
     * 企业
     */
    private Long enterpriseId;

    /**
     * 企业名称
     */
    private String enterpriseName;

    /**
     * 生产日期
     */
    private String productionDate;

    /**
     * 批次号
     */
    private String batchNo;

    /**
     * 商品
     */
    private String goodsCode;

    /**
     * 商品
     */
    private String goodsName;

    private Long batchId;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(String productionDate) {
        if (StringUtils.isNotBlank(productionDate) && productionDate.length() > 10) {
            productionDate = productionDate.substring(0, 10);
        }
        this.productionDate = productionDate;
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

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getBatchId() {
        return batchId;
    }

    public void setBatchId(Long batchId) {
        this.batchId = batchId;
    }
}
