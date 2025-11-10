package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/18 12:28
 * @menu
 */
public class AbnormalModuleCategoryVo {

    private String goodsCode;
    private String batchNo;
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
}
