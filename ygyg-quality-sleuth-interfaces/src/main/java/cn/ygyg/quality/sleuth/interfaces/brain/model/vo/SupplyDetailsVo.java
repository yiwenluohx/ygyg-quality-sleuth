package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 收货信息Vo
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2023/5/17 14:54
 * @menu 收货信息Vo
 */
public class SupplyDetailsVo implements Serializable {

    /**
     * 收货企业ID
     */
    @ApiModelProperty(value = "收货企业ID")
    private Long receiveEnterpriseId;
    /**
     * 收货企业名称
     */
    @ApiModelProperty(value = "收货企业名称")
    private String receiveEnterpriseName;
    /**
     * 收货单号
     */
    @ApiModelProperty(value = "收货单号")
    private String receiveNo;
    /**
     * 收货时间
     */
    @ApiModelProperty(value = "收货时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date receiveTime;
    /**
     * 收货⼈
     */
    @ApiModelProperty(value = "收货⼈")
    private String receiver;
    /**
     * 收货人手机号
     */
    @ApiModelProperty(value = "收货人手机号")
    private String receiverPhone;
    /**
     * 收货明细
     */
    @ApiModelProperty(value = "收货明细")
    private List<receiveDetail> receiveDetails;

    /**
     * 收货明细
     */
    public static class receiveDetail implements Serializable {

        /**
         * 商品编码
         */
        @ApiModelProperty(value = "商品编码")
        private String goodsCode;
        /**
         * 商品名称
         */
        @ApiModelProperty(value = "商品名称")
        private String goodsName;
        /**
         * 生产批号
         */
        @ApiModelProperty(value = "生产批号")
        private String batchNo;
        /**
         * 收货数量
         */
        @ApiModelProperty(value = "收货数量")
        private BigDecimal goodsNum;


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
         * Gets the value of goodsName. *
         *
         * @return the value of goodsName
         */
        public String getGoodsName() {
            return goodsName;
        }

        /**
         * Sets the goodsName.
         *
         * <p>You can use getGoodsName() to get the value of goodsName</p>
         *
         * @param goodsName goodsName
         */
        public void setGoodsName(String goodsName) {
            this.goodsName = goodsName;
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

        /**
         * Gets the value of goodsNum. *
         *
         * @return the value of goodsNum
         */
        public BigDecimal getGoodsNum() {
            return goodsNum;
        }

        /**
         * Sets the goodsNum.
         *
         * <p>You can use getGoodsNum() to get the value of goodsNum</p>
         *
         * @param goodsNum goodsNum
         */
        public void setGoodsNum(BigDecimal goodsNum) {
            this.goodsNum = goodsNum;
        }
    }

    /**
     * Gets the value of receiveEnterpriseId. *
     *
     * @return the value of receiveEnterpriseId
     */
    public Long getReceiveEnterpriseId() {
        return receiveEnterpriseId;
    }

    /**
     * Sets the receiveEnterpriseId.
     *
     * <p>You can use getReceiveEnterpriseId() to get the value of receiveEnterpriseId</p>
     *
     * @param receiveEnterpriseId receiveEnterpriseId
     */
    public void setReceiveEnterpriseId(Long receiveEnterpriseId) {
        this.receiveEnterpriseId = receiveEnterpriseId;
    }

    /**
     * Gets the value of receiveEnterpriseName. *
     *
     * @return the value of receiveEnterpriseName
     */
    public String getReceiveEnterpriseName() {
        return receiveEnterpriseName;
    }

    /**
     * Sets the receiveEnterpriseName.
     *
     * <p>You can use getReceiveEnterpriseName() to get the value of receiveEnterpriseName</p>
     *
     * @param receiveEnterpriseName receiveEnterpriseName
     */
    public void setReceiveEnterpriseName(String receiveEnterpriseName) {
        this.receiveEnterpriseName = receiveEnterpriseName;
    }

    /**
     * Gets the value of receiveNo. *
     *
     * @return the value of receiveNo
     */
    public String getReceiveNo() {
        return receiveNo;
    }

    /**
     * Sets the receiveNo.
     *
     * <p>You can use getReceiveNo() to get the value of receiveNo</p>
     *
     * @param receiveNo receiveNo
     */
    public void setReceiveNo(String receiveNo) {
        this.receiveNo = receiveNo;
    }

    /**
     * Gets the value of receiveTime. *
     *
     * @return the value of receiveTime
     */
    public Date getReceiveTime() {
        return receiveTime;
    }

    /**
     * Sets the receiveTime.
     *
     * <p>You can use getReceiveTime() to get the value of receiveTime</p>
     *
     * @param receiveTime receiveTime
     */
    public void setReceiveTime(Date receiveTime) {
        this.receiveTime = receiveTime;
    }

    /**
     * Gets the value of receiver. *
     *
     * @return the value of receiver
     */
    public String getReceiver() {
        return receiver;
    }

    /**
     * Sets the receiver.
     *
     * <p>You can use getReceiver() to get the value of receiver</p>
     *
     * @param receiver receiver
     */
    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    /**
     * Gets the value of receiverPhone. *
     *
     * @return the value of receiverPhone
     */
    public String getReceiverPhone() {
        return receiverPhone;
    }

    /**
     * Sets the receiverPhone.
     *
     * <p>You can use getReceiverPhone() to get the value of receiverPhone</p>
     *
     * @param receiverPhone receiverPhone
     */
    public void setReceiverPhone(String receiverPhone) {
        this.receiverPhone = receiverPhone;
    }

    /**
     * Gets the value of receiveDetails. *
     *
     * @return the value of receiveDetails
     */
    public List<receiveDetail> getReceiveDetails() {
        return receiveDetails;
    }

    /**
     * Sets the receiveDetails.
     *
     * <p>You can use getReceiveDetails() to get the value of receiveDetails</p>
     *
     * @param receiveDetails receiveDetails
     */
    public void setReceiveDetails(List<receiveDetail> receiveDetails) {
        this.receiveDetails = receiveDetails;
    }
}
