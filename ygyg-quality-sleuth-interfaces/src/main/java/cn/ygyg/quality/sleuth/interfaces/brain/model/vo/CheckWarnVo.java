package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 13:39
 * @menu
 */
public class CheckWarnVo implements Serializable {
    /**
     * 批次异常
     */
    private List<Long> abnormalBatchList;
    /**
     * 单品异常
     */
    private List<String> abnormalProductList;
    /**
     * 预警列表
     */
    private List<CheckWarn> checkWarnList;

    /**
     * Gets the value of abnormalBatchList
     *
     * @return the value of abnormalBatchList
     */
    public List<Long> getAbnormalBatchList() {
        return abnormalBatchList;
    }

    /**
     * Sets the abnormalBatchList
     * <p>You can use getAbnormalBatchList() to get the value of abnormalBatchList</p>
     *
     * @param abnormalBatchList abnormalBatchList
     */
    public void setAbnormalBatchList(List<Long> abnormalBatchList) {
        this.abnormalBatchList = abnormalBatchList;
    }

    /**
     * Gets the value of abnormalProductList
     *
     * @return the value of abnormalProductList
     */
    public List<String> getAbnormalProductList() {
        return abnormalProductList;
    }

    /**
     * Sets the abnormalProductList
     * <p>You can use getAbnormalProductList() to get the value of abnormalProductList</p>
     *
     * @param abnormalProductList abnormalProductList
     */
    public void setAbnormalProductList(List<String> abnormalProductList) {
        this.abnormalProductList = abnormalProductList;
    }

    /**
     * Gets the value of checkWarnList
     *
     * @return the value of checkWarnList
     */
    public List<CheckWarn> getCheckWarnList() {
        return checkWarnList;
    }

    /**
     * Sets the checkWarnList
     * <p>You can use getCheckWarnList() to get the value of checkWarnList</p>
     *
     * @param checkWarnList checkWarnList
     */
    public void setCheckWarnList(List<CheckWarn> checkWarnList) {
        this.checkWarnList = checkWarnList;
    }

    public static class CheckWarn {
        /**
         * 质检要项事件主键
         */
        private Long itemTaskId;
        /**
         * 生产批号
         */
        private String batchNo;
        /**
         * 质控项名称
         */
        private String itemName;
        /**
         * 异常实测值名称
         */
        private String abnormalItemNames;
        /**
         * 检测结果 1合格 2异常 0未检测
         */
        private Integer resultCode;
        /**
         * 0影响范围  1批次 0单品
         */
        private Integer scopeType;
        /**
         * 发生时间
         */
        private Date createTime;
        /**
         * 唯一类目编码
         */
        private String categoryUniqueCode;

        public String getCategoryUniqueCode() {
            return categoryUniqueCode;
        }

        public void setCategoryUniqueCode(String categoryUniqueCode) {
            this.categoryUniqueCode = categoryUniqueCode;
        }

        /**
         * Gets the value of abnormalItemNames
         *
         * @return the value of abnormalItemNames
         */
        public String getAbnormalItemNames() {
            return abnormalItemNames;
        }

        /**
         * Sets the abnormalItemNames
         * <p>You can use getAbnormalItemNames() to get the value of abnormalItemNames</p>
         *
         * @param abnormalItemNames abnormalItemNames
         */
        public void setAbnormalItemNames(String abnormalItemNames) {
            this.abnormalItemNames = abnormalItemNames;
        }

        /**
         * Gets the value of itemTaskId
         *
         * @return the value of itemTaskId
         */
        public Long getItemTaskId() {
            return itemTaskId;
        }

        /**
         * Sets the itemTaskId
         * <p>You can use getItemTaskId() to get the value of itemTaskId</p>
         *
         * @param itemTaskId itemTaskId
         */
        public void setItemTaskId(Long itemTaskId) {
            this.itemTaskId = itemTaskId;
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

        /**
         * Gets the value of itemName
         *
         * @return the value of itemName
         */
        public String getItemName() {
            return itemName;
        }

        /**
         * Sets the itemName
         * <p>You can use getItemName() to get the value of itemName</p>
         *
         * @param itemName itemName
         */
        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        /**
         * Gets the value of resultCode
         *
         * @return the value of resultCode
         */
        public Integer getResultCode() {
            return resultCode;
        }

        /**
         * Sets the resultCode
         * <p>You can use getResultCode() to get the value of resultCode</p>
         *
         * @param resultCode resultCode
         */
        public void setResultCode(Integer resultCode) {
            this.resultCode = resultCode;
        }

        /**
         * Gets the value of scopeType
         *
         * @return the value of scopeType
         */
        public Integer getScopeType() {
            return scopeType;
        }

        /**
         * Sets the scopeType
         * <p>You can use getScopeType() to get the value of scopeType</p>
         *
         * @param scopeType scopeType
         */
        public void setScopeType(Integer scopeType) {
            this.scopeType = scopeType;
        }

        /**
         * Gets the value of createTime
         *
         * @return the value of createTime
         */
        public Date getCreateTime() {
            return createTime;
        }

        /**
         * Sets the createTime
         * <p>You can use getCreateTime() to get the value of createTime</p>
         *
         * @param createTime createTime
         */
        public void setCreateTime(Date createTime) {
            this.createTime = createTime;
        }
    }
}
