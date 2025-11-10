package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 17:27
 * @menu
 */
public class InspectionDataDetailCmd implements Serializable {
    /**
     * 商品code
     * Code generator automatic generation
     */
    private String goodsCode;
    /**
     * 企业ID
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 生产批次
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 测量项 0壁厚 1半径
     * Code generator automatic generation
     */
    private Integer measureItemType;

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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
