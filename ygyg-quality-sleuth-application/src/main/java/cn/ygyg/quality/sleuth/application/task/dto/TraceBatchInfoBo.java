package cn.ygyg.quality.sleuth.application.task.dto;

import java.io.Serializable;
import java.util.Date;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/9/17 上午10:57
 * @menu
 */
public class TraceBatchInfoBo implements Serializable {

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
    /**
     * 生产日期
     */
    private Date productionDate;


    /**
     *
     */
    private Integer planProductCount;

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }


    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }


    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }

    public Integer getPlanProductCount() {
        return planProductCount;
    }

    public void setPlanProductCount(Integer planProductCount) {
        this.planProductCount = planProductCount;
    }


    public String getGoodsCode() {
        return goodsCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public Date getProductionDate() {
        return productionDate;
    }
}
