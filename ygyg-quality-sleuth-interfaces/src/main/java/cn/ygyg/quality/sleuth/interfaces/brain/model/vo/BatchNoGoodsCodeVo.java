package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * 批次号+商品编码
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/26 15:30
 * @menu 批次号+商品编码
 */
public class BatchNoGoodsCodeVo implements Serializable {
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 商品CODE
     */
    private String goodsCode;
    /**
     * 商品总量
     */
    private Long goodsCount;
    /**
     * 异常商品总量
     */
    private Long abnormalGoodsCount;

    public Long getGoodsCount() {
        return goodsCount;
    }

    public void setGoodsCount(Long goodsCount) {
        this.goodsCount = goodsCount;
    }

    public Long getAbnormalGoodsCount() {
        return abnormalGoodsCount;
    }

    public void setAbnormalGoodsCount(Long abnormalGoodsCount) {
        this.abnormalGoodsCount = abnormalGoodsCount;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getGoodsCode() {
        return goodsCode;
    }

    public void setGoodsCode(String goodsCode) {
        this.goodsCode = goodsCode;
    }
}
