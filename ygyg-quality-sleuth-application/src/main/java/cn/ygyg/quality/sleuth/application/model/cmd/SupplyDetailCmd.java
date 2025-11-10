package cn.ygyg.quality.sleuth.application.model.cmd;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2023/5/17 17:29
 * @menu
 */
public class SupplyDetailCmd extends PagerModel implements Serializable {

    /**
     * 请求参数
     */
    private List<SupplyDetail> supplyDetailList;

    /**
     * Gets the value of supplyDetailList
     *
     * @return the value of supplyDetailList
     */
    public List<SupplyDetail> getSupplyDetailList() {
        return supplyDetailList;
    }

    /**
     * Sets the supplyDetailList
     * <p>You can use getSupplyDetailList() to get the value of supplyDetailList</p>
     *
     * @param supplyDetailList supplyDetailList
     */
    public void setSupplyDetailList(List<SupplyDetail> supplyDetailList) {
        this.supplyDetailList = supplyDetailList;
    }

    public static class SupplyDetail {
        /**
         * 商品唯一code
         */
        private String goodsUniqueCode;

        /**
         * 生产批号
         */
        private String batchNo;


        /**
         * Gets the value of goodsUniqueCode. *
         *
         * @return the value of goodsUniqueCode
         */
        public String getGoodsUniqueCode() {
            return goodsUniqueCode;
        }

        /**
         * Sets the goodsUniqueCode.
         *
         * <p>You can use getGoodsUniqueCode() to get the value of goodsUniqueCode</p>
         *
         * @param goodsUniqueCode goodsUniqueCode
         */
        public void setGoodsUniqueCode(String goodsUniqueCode) {
            this.goodsUniqueCode = goodsUniqueCode;
        }

        /**
         * Gets the value of batchNo
         *
         * @return the value of batchNo
         */
        public String getBatchNo() {
            return batchNo;
        }

        /**
         * Sets the batchNo
         * <p>You can use getBatchNo() to get the value of batchNo</p>
         *
         * @param batchNo batchNo
         */
        public void setBatchNo(String batchNo) {
            this.batchNo = batchNo;
        }
    }

}
