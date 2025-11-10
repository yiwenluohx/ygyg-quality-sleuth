package cn.ygyg.quality.sleuth.interfaces.brain.model.param;


import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * PE燃气管应用信息查询入参
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/6/7 15:57
 * @menu PE燃气管应用信息查询入参
 */
public class PeApplyInfoParam extends PagerModel implements Serializable {

    /** 企业标识 */
    @NotNull(message = "企业ID为空")
    private Long enterpriseId;

    /** 跟踪代码列表 */
    private List<String> traceCodeList;

    /** 商品和批处理列表 */
    private List<GoodsAndBatch> goodsAndBatchList;

    public static class GoodsAndBatch {

        /** 商品代码 */
        private String goodsCode;

        /** 生产批号 */
        private String batchNo;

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
     * Gets the value of traceCodeList. *
     *
     * @return the value of traceCodeList
     */
    public List<String> getTraceCodeList() {
        return traceCodeList;
    }

    /**
     * Sets the traceCodeList.
     *
     * <p>You can use getTraceCodeList() to get the value of traceCodeList</p>
     *
     * @param traceCodeList traceCodeList
     */
    public void setTraceCodeList(List<String> traceCodeList) {
        this.traceCodeList = traceCodeList;
    }

    /**
     * Gets the value of goodsAndBatchList. *
     *
     * @return the value of goodsAndBatchList
     */
    public List<GoodsAndBatch> getGoodsAndBatchList() {
        return goodsAndBatchList;
    }

    /**
     * Sets the goodsAndBatchList.
     *
     * <p>You can use getGoodsAndBatchList() to get the value of goodsAndBatchList</p>
     *
     * @param goodsAndBatchList goodsAndBatchList
     */
    public void setGoodsAndBatchList(List<GoodsAndBatch> goodsAndBatchList) {
        this.goodsAndBatchList = goodsAndBatchList;
    }
}
