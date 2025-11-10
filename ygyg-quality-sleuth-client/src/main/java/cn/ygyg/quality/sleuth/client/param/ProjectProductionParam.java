package cn.ygyg.quality.sleuth.client.param;

import java.io.Serializable;
import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/26 14:37
 * @menu
 */
public class ProjectProductionParam implements Serializable {

    public static final Integer RAWMATERIALRELTYPE_Y = 1;
    public static final Integer RAWMATERIALRELTYPE_N = 0;
    /**
     * 排产计划主键ID
     * Code generator automatic generation
     */
    private Long productionBatchId;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 类目Code
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 商品Code
     * Code generator automatic generation
     */
    private String goodsCode;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 来源 0 API,1生产批次
     */
    private Integer source;
    /**
     * 生产日期
     */
    private Date productionDate;

    /**
     * 是否关联原材料 1关联了原材料  0没有关联原材料
     */
    private Integer rawMaterialRel;

    public Date getProductionDate() {
        return productionDate;
    }

    public void setProductionDate(Date productionDate) {
        this.productionDate = productionDate;
    }

    public Integer getSource() {
        return source;
    }

    public void setSource(Integer source) {
        this.source = source;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }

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

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Integer getRawMaterialRel() {
        return rawMaterialRel;
    }

    public void setRawMaterialRel(Integer rawMaterialRel) {
        this.rawMaterialRel = rawMaterialRel;
    }
}
