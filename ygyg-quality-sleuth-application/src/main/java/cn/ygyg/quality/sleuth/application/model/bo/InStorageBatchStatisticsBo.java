package cn.ygyg.quality.sleuth.application.model.bo;

import cn.ygyg.data.yard.trace.client.dto.vo.WareHouseBatchStatisticsVo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 入库检统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/7/26 14:26
 */
public class InStorageBatchStatisticsBo implements Serializable {
    /**
     * 平均值
     */
    private BigDecimal averageValue;

    /**
     * 各个仓的统计数据
     */
    private List<WareHouseBatchStatisticsBo> statisticsVos;

    public BigDecimal getAverageValue() {
        return averageValue;
    }

    public void setAverageValue(BigDecimal averageValue) {
        this.averageValue = averageValue;
    }

    public List<WareHouseBatchStatisticsBo> getStatisticsVos() {
        return statisticsVos;
    }

    public void setStatisticsVos(List<WareHouseBatchStatisticsBo> statisticsVos) {
        this.statisticsVos = statisticsVos;
    }

    public static class WareHouseBatchStatisticsBo implements Serializable{
        /**
         * 仓code
         */
        private String warehouseCode;
        /**
         * 仓名称
         */
        private String warehouseName;
        /**
         * 联系人
         */
        private String contact;
        /**
         * 联系电话
         */
        private String contactTel;
        /**
         * 最大值
         */
        private BigDecimal maxValue;
        /**
         * 最小值
         */
        private BigDecimal minValue;
        /**
         * 上四位
         */
        private BigDecimal upFourBit;
        /**
         * 中位
         */
        private BigDecimal midFourBit;
        /**
         * 下四位
         */
        private BigDecimal downFourBit;
        /**
         * 总次数
         */
        private Integer totalCount;
        /**
         * 值
         */
        private List<BigDecimal> valueList;


        public String getWarehouseCode() {
            return warehouseCode;
        }

        public void setWarehouseCode(String warehouseCode) {
            this.warehouseCode = warehouseCode;
        }

        public String getWarehouseName() {
            return warehouseName;
        }

        public void setWarehouseName(String warehouseName) {
            this.warehouseName = warehouseName;
        }

        public String getContact() {
            return contact;
        }

        public void setContact(String contact) {
            this.contact = contact;
        }

        public String getContactTel() {
            return contactTel;
        }

        public void setContactTel(String contactTel) {
            this.contactTel = contactTel;
        }

        public BigDecimal getMaxValue() {
            return maxValue;
        }

        public void setMaxValue(BigDecimal maxValue) {
            this.maxValue = maxValue;
        }

        public BigDecimal getMinValue() {
            return minValue;
        }

        public void setMinValue(BigDecimal minValue) {
            this.minValue = minValue;
        }

        public BigDecimal getUpFourBit() {
            return upFourBit;
        }

        public void setUpFourBit(BigDecimal upFourBit) {
            this.upFourBit = upFourBit;
        }

        public BigDecimal getMidFourBit() {
            return midFourBit;
        }

        public void setMidFourBit(BigDecimal midFourBit) {
            this.midFourBit = midFourBit;
        }

        public BigDecimal getDownFourBit() {
            return downFourBit;
        }

        public void setDownFourBit(BigDecimal downFourBit) {
            this.downFourBit = downFourBit;
        }

        public Integer getTotalCount() {
            return totalCount;
        }

        public void setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
        }

        public List<BigDecimal> getValueList() {
            return valueList;
        }

        public void setValueList(List<BigDecimal> valueList) {
            this.valueList = valueList;
        }

    }
}
