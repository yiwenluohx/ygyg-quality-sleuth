package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/25 14:03
 * @menu
 */
public class DistortionSearchVo {

    /**
     * 类目
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 商品code
     * Code generator automatic generation
     */
    private String goodsCode;
    /**
     * 商品名称
     * Code generator automatic generation
     */
    private String goodsName;
    /**
     * 批次总数
     * Code generator automatic generation
     */
    private Long batchNum;
    /**
     * 赋码数
     * Code generator automatic generation
     */
    private Integer traceCodeNum;
    /**
     * 质控数据偏差失真批次数
     * Code generator automatic generation
     */
    private Long batchDeviateNum;
    /**
     * 生产端或者中心仓质检质检暂时不全未完成对比分析批次数
     * Code generator automatic generation
     */
    private Long batchDeficientDeviateNum;
    /**
     * 低于供应商平均水平批次数
     * Code generator automatic generation
     */
    private Long batchDelineAvgDeviateNum;
    /**
     * 生产端和中心仓质检数据对比一致性较好
     * Code generator automatic generation
     */
    private Long goodConsistencyNum;

    public Integer getTraceCodeNum() {
        return traceCodeNum;
    }

    public void setTraceCodeNum(Integer traceCodeNum) {
        this.traceCodeNum = traceCodeNum;
    }

    public Long getGoodConsistencyNum() {
        return goodConsistencyNum;
    }

    public void setGoodConsistencyNum(Long goodConsistencyNum) {
        this.goodConsistencyNum = goodConsistencyNum;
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

    public String getGoodsName() {
        return goodsName;
    }

    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    public Long getBatchNum() {
        return batchNum;
    }

    public void setBatchNum(Long batchNum) {
        this.batchNum = batchNum;
    }

    public Long getBatchDeviateNum() {
        return batchDeviateNum;
    }

    public void setBatchDeviateNum(Long batchDeviateNum) {
        this.batchDeviateNum = batchDeviateNum;
    }

    public Long getBatchDeficientDeviateNum() {
        return batchDeficientDeviateNum;
    }

    public void setBatchDeficientDeviateNum(Long batchDeficientDeviateNum) {
        this.batchDeficientDeviateNum = batchDeficientDeviateNum;
    }

    public Long getBatchDelineAvgDeviateNum() {
        return batchDelineAvgDeviateNum;
    }

    public void setBatchDelineAvgDeviateNum(Long batchDelineAvgDeviateNum) {
        this.batchDelineAvgDeviateNum = batchDelineAvgDeviateNum;
    }
}
