package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 平台品类质量检测 - 商品流向查询 - 履约信息查询vo(采购/补货（包含仓库补货）)
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2023/5/17 下午3:09
 * @menu 平台品类质量检测 - 商品流向查询 - 履约信息查询vo(采购/补货（包含仓库补货）)
 */
public class GoodsCirculationVo implements Serializable {

    /**
     * 商品名称
     */
    private String goodsName;

    /**
     * 生产批次
     */
    private String batchNo;

    /**
     * 商品流通（履约）信息
     */
    private List<CirculationInfoVo> circulationInfoVoList;

    /**
     * 流通信息vo
     */
    public static class CirculationInfoVo implements Serializable {
        /**
         * 模板类型 1 - 包含仓  2 - 不包含仓
         */
        private Integer templateType;

        /**
         * 采购商or补货仓
         */
        private String purchaserOrWarehouseName;

        /**
         * 收货地址
         */
        private String deliveryAddress;

        /**
         * 订单编号或补货单号
         */
        private String orderNo;

        /**
         * 下单时间
         */
        private String placeOrderTime;

        /**
         * 下单人
         */
        private String placeOrderMan;

        /**
         * 下单数量
         */
        private String placeOrderNum;

        /**
         * 收发货信息 1: 发货 2：收货
         */
        private Map<Integer, ReceiptSend> receiptSendMap;

        /**
         * 订单/补货单状态
         */
        private String status;

        /**
         * 收发货
         */
        public static class ReceiptSend implements Serializable {

            /**
             * 发货/收货单号
             */
            private String sendOrReceiptNo;

            /**
             * 发货/收货时间
             */
            private String sendOrReceiptTime;

            /**
             * 发货/收货人
             */
            private String sendOrReceiptMan;

            /**
             * 发货/收货数量
             */
            private String sendOrReceiptNum;

            /**
             * Gets the value of sendOrReceiptNo.
             *
             * @return the value of sendOrReceiptNo
             */
            public String getSendOrReceiptNo() {
                return sendOrReceiptNo;
            }

            /**
             * Sets the sendOrReceiptNo. *
             * <p>You can use getSendOrReceiptNo() to get the value of sendOrReceiptNo</p>
             * * @param sendOrReceiptNo sendOrReceiptNo
             */
            public void setSendOrReceiptNo(String sendOrReceiptNo) {
                this.sendOrReceiptNo = sendOrReceiptNo;
            }

            /**
             * Gets the value of sendOrReceiptTime.
             *
             * @return the value of sendOrReceiptTime
             */
            public String getSendOrReceiptTime() {
                return sendOrReceiptTime;
            }

            /**
             * Sets the sendOrReceiptTime. *
             * <p>You can use getSendOrReceiptTime() to get the value of sendOrReceiptTime</p>
             * * @param sendOrReceiptTime sendOrReceiptTime
             */
            public void setSendOrReceiptTime(String sendOrReceiptTime) {
                this.sendOrReceiptTime = sendOrReceiptTime;
            }

            /**
             * Gets the value of sendOrReceiptMan.
             *
             * @return the value of sendOrReceiptMan
             */
            public String getSendOrReceiptMan() {
                return sendOrReceiptMan;
            }

            /**
             * Sets the sendOrReceiptMan. *
             * <p>You can use getSendOrReceiptMan() to get the value of sendOrReceiptMan</p>
             * * @param sendOrReceiptMan sendOrReceiptMan
             */
            public void setSendOrReceiptMan(String sendOrReceiptMan) {
                this.sendOrReceiptMan = sendOrReceiptMan;
            }

            /**
             * Gets the value of sendOrReceiptNum.
             *
             * @return the value of sendOrReceiptNum
             */
            public String getSendOrReceiptNum() {
                return sendOrReceiptNum;
            }

            /**
             * Sets the sendOrReceiptNum. *
             * <p>You can use getSendOrReceiptNum() to get the value of sendOrReceiptNum</p>
             * * @param sendOrReceiptNum sendOrReceiptNum
             */
            public void setSendOrReceiptNum(String sendOrReceiptNum) {
                this.sendOrReceiptNum = sendOrReceiptNum;
            }
        }

        /**
         * Gets the value of templateType.
         *
         * @return the value of templateType
         */
        public Integer getTemplateType() {
            return templateType;
        }

        /**
         * Sets the templateType. *
         * <p>You can use getTemplateType() to get the value of templateType</p>
         * * @param templateType templateType
         */
        public void setTemplateType(Integer templateType) {
            this.templateType = templateType;
        }

        /**
         * Gets the value of purchaserOrWarehouseName.
         *
         * @return the value of purchaserOrWarehouseName
         */
        public String getPurchaserOrWarehouseName() {
            return purchaserOrWarehouseName;
        }

        /**
         * Sets the purchaserOrWarehouseName. *
         * <p>You can use getPurchaserOrWarehouseName() to get the value of purchaserOrWarehouseName</p>
         * * @param purchaserOrWarehouseName purchaserOrWarehouseName
         */
        public void setPurchaserOrWarehouseName(String purchaserOrWarehouseName) {
            this.purchaserOrWarehouseName = purchaserOrWarehouseName;
        }

        /**
         * Gets the value of deliveryAddress.
         *
         * @return the value of deliveryAddress
         */
        public String getDeliveryAddress() {
            return deliveryAddress;
        }

        /**
         * Sets the deliveryAddress. *
         * <p>You can use getDeliveryAddress() to get the value of deliveryAddress</p>
         * * @param deliveryAddress deliveryAddress
         */
        public void setDeliveryAddress(String deliveryAddress) {
            this.deliveryAddress = deliveryAddress;
        }

        /**
         * Gets the value of orderNo.
         *
         * @return the value of orderNo
         */
        public String getOrderNo() {
            return orderNo;
        }

        /**
         * Sets the orderNo. *
         * <p>You can use getOrderNo() to get the value of orderNo</p>
         * * @param orderNo orderNo
         */
        public void setOrderNo(String orderNo) {
            this.orderNo = orderNo;
        }

        /**
         * Gets the value of placeOrderTime.
         *
         * @return the value of placeOrderTime
         */
        public String getPlaceOrderTime() {
            return placeOrderTime;
        }

        /**
         * Sets the placeOrderTime. *
         * <p>You can use getPlaceOrderTime() to get the value of placeOrderTime</p>
         * * @param placeOrderTime placeOrderTime
         */
        public void setPlaceOrderTime(String placeOrderTime) {
            this.placeOrderTime = placeOrderTime;
        }

        /**
         * Gets the value of placeOrderMan.
         *
         * @return the value of placeOrderMan
         */
        public String getPlaceOrderMan() {
            return placeOrderMan;
        }

        /**
         * Sets the placeOrderMan. *
         * <p>You can use getPlaceOrderMan() to get the value of placeOrderMan</p>
         * * @param placeOrderMan placeOrderMan
         */
        public void setPlaceOrderMan(String placeOrderMan) {
            this.placeOrderMan = placeOrderMan;
        }

        /**
         * Gets the value of placeOrderNum.
         *
         * @return the value of placeOrderNum
         */
        public String getPlaceOrderNum() {
            return placeOrderNum;
        }

        /**
         * Sets the placeOrderNum. *
         * <p>You can use getPlaceOrderNum() to get the value of placeOrderNum</p>
         * * @param placeOrderNum placeOrderNum
         */
        public void setPlaceOrderNum(String placeOrderNum) {
            this.placeOrderNum = placeOrderNum;
        }

        /**
         * Gets the value of receiptSendMap.
         *
         * @return the value of receiptSendMap
         */
        public Map<Integer, ReceiptSend> getReceiptSendMap() {
            return receiptSendMap;
        }

        /**
         * Sets the receiptSendMap. *
         * <p>You can use getReceiptSendMap() to get the value of receiptSendMap</p>
         * * @param receiptSendMap receiptSendMap
         */
        public void setReceiptSendMap(Map<Integer, ReceiptSend> receiptSendMap) {
            this.receiptSendMap = receiptSendMap;
        }

        /**
         * Gets the value of status.
         *
         * @return the value of status
         */
        public String getStatus() {
            return status;
        }

        /**
         * Sets the status. *
         * <p>You can use getStatus() to get the value of status</p>
         * * @param status status
         */
        public void setStatus(String status) {
            this.status = status;
        }
    }

    /**
     * Gets the value of goodsName.
     *
     * @return the value of goodsName
     */
    public String getGoodsName() {
        return goodsName;
    }

    /**
     * Sets the goodsName. *
     * <p>You can use getGoodsName() to get the value of goodsName</p>
     * * @param goodsName goodsName
     */
    public void setGoodsName(String goodsName) {
        this.goodsName = goodsName;
    }

    /**
     * Gets the value of batchNo.
     *
     * @return the value of batchNo
     */
    public String getBatchNo() {
        return batchNo;
    }

    /**
     * Sets the batchNo. *
     * <p>You can use getBatchNo() to get the value of batchNo</p>
     * * @param batchNo batchNo
     */
    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    /**
     * Gets the value of circulationInfoVoList.
     *
     * @return the value of circulationInfoVoList
     */
    public List<CirculationInfoVo> getCirculationInfoVoList() {
        return circulationInfoVoList;
    }

    /**
     * Sets the circulationInfoVoList. *
     * <p>You can use getCirculationInfoVoList() to get the value of circulationInfoVoList</p>
     * * @param circulationInfoVoList circulationInfoVoList
     */
    public void setCirculationInfoVoList(List<CirculationInfoVo> circulationInfoVoList) {
        this.circulationInfoVoList = circulationInfoVoList;
    }
}
