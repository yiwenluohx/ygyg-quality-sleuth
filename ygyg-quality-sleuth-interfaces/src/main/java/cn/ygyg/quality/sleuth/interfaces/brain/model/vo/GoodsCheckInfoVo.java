package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 平台品类质量检测 - 商品流向查询 - 商品质检信息查询vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2023/5/17 下午3:11
 * @menu 平台品类质量检测 - 商品流向查询 - 商品质检信息查询vo
 */
public class GoodsCheckInfoVo implements Serializable {

    /**
     * 质检任务编号
     */
    @ApiModelProperty("质检任务编号")
    private String billNo;

    /**
     * 仓库名称
     */
    @ApiModelProperty("仓库名称")
    private String warehouseName;

    /**
     * 质检完成时间
     */
    @ApiModelProperty("质检完成时间")
    private String CheckFinishTime;

    /**
     * 到货数量
     */
    @ApiModelProperty("到货数量")
    private String arrivalNum;

    /**
     * 抽检数量
     */
    @ApiModelProperty("抽检数量")
    private String sampleCount;

    /**
     * 合格数量
     */
    @ApiModelProperty("合格数量")
    private String qualifyCount;

    /**
     * 不合格数量
     */
    @ApiModelProperty("不合格数量")
    private String unQualifyCount;

    /**
     * 不合格项集合
     */
    @ApiModelProperty("不合格项集合集合")
    private List<CheckItemInfo> unQualifyList;

    /**
     * 抽检项目
     */
    public static class CheckItemInfo implements Serializable {
        /**
         * 质检项名称
         */
        @ApiModelProperty("质检项名称")
        private String itemName;

        /**
         * 质检项id
         */
        @ApiModelProperty("质检项id")
        private Long itemId;

        /**
         * (1,"计量型"),
         * (2,"计数型")
         */
        @ApiModelProperty("抽检类型：1, 计量型；2,计数型")
        private Integer computeType;

        /**
         * 特性等级
         */
        @ApiModelProperty("特性等级")
        private Integer characterLevel;

        /**
         * 特性等级:枚举
         */
        @ApiModelProperty("特性等级:枚举")
        private String characterLevelName;

        /**
         * 计量型：标准要求
         */
        @ApiModelProperty("标准要求")
        private String text;

        /**
         * 计数型：最大值
         */
        @ApiModelProperty("最大值")
        private BigDecimal max;

        /**
         * 计数型：最小值
         */
        @ApiModelProperty("最小值")
        private BigDecimal min;

        /**
         * 计数型：测试数量值
         */
        @ApiModelProperty("测试数量值")
        private Integer computeNumber;

        /**
         * 计数型：保留小数位数
         */
        @ApiModelProperty("保留小数位数")
        private Integer decimalPlace;

        /**
         * Gets the value of itemName.
         *
         * @return the value of itemName
         */
        public String getItemName() {
            return itemName;
        }

        /**
         * Sets the itemName. *
         * <p>You can use getItemName() to get the value of itemName</p>
         * * @param itemName itemName
         */
        public void setItemName(String itemName) {
            this.itemName = itemName;
        }

        /**
         * Gets the value of itemId.
         *
         * @return the value of itemId
         */
        public Long getItemId() {
            return itemId;
        }

        /**
         * Sets the itemId. *
         * <p>You can use getItemId() to get the value of itemId</p>
         * * @param itemId itemId
         */
        public void setItemId(Long itemId) {
            this.itemId = itemId;
        }

        /**
         * Gets the value of computeType.
         *
         * @return the value of computeType
         */
        public Integer getComputeType() {
            return computeType;
        }

        /**
         * Sets the computeType. *
         * <p>You can use getComputeType() to get the value of computeType</p>
         * * @param computeType computeType
         */
        public void setComputeType(Integer computeType) {
            this.computeType = computeType;
        }

        /**
         * Gets the value of characterLevel.
         *
         * @return the value of characterLevel
         */
        public Integer getCharacterLevel() {
            return characterLevel;
        }

        /**
         * Sets the characterLevel. *
         * <p>You can use getCharacterLevel() to get the value of characterLevel</p>
         * * @param characterLevel characterLevel
         */
        public void setCharacterLevel(Integer characterLevel) {
            this.characterLevel = characterLevel;
        }

        /**
         * Gets the value of characterLevelName.
         *
         * @return the value of characterLevelName
         */
        public String getCharacterLevelName() {
            return characterLevelName;
        }

        /**
         * Sets the characterLevelName. *
         * <p>You can use getCharacterLevelName() to get the value of characterLevelName</p>
         * * @param characterLevelName characterLevelName
         */
        public void setCharacterLevelName(String characterLevelName) {
            this.characterLevelName = characterLevelName;
        }

        /**
         * Gets the value of text.
         *
         * @return the value of text
         */
        public String getText() {
            return text;
        }

        /**
         * Sets the text. *
         * <p>You can use getText() to get the value of text</p>
         * * @param text text
         */
        public void setText(String text) {
            this.text = text;
        }

        /**
         * Gets the value of max.
         *
         * @return the value of max
         */
        public BigDecimal getMax() {
            return max;
        }

        /**
         * Sets the max. *
         * <p>You can use getMax() to get the value of max</p>
         * * @param max max
         */
        public void setMax(BigDecimal max) {
            this.max = max;
        }

        /**
         * Gets the value of min.
         *
         * @return the value of min
         */
        public BigDecimal getMin() {
            return min;
        }

        /**
         * Sets the min. *
         * <p>You can use getMin() to get the value of min</p>
         * * @param min min
         */
        public void setMin(BigDecimal min) {
            this.min = min;
        }

        /**
         * Gets the value of computeNumber.
         *
         * @return the value of computeNumber
         */
        public Integer getComputeNumber() {
            return computeNumber;
        }

        /**
         * Sets the computeNumber. *
         * <p>You can use getComputeNumber() to get the value of computeNumber</p>
         * * @param computeNumber computeNumber
         */
        public void setComputeNumber(Integer computeNumber) {
            this.computeNumber = computeNumber;
        }

        /**
         * Gets the value of decimalPlace.
         *
         * @return the value of decimalPlace
         */
        public Integer getDecimalPlace() {
            return decimalPlace;
        }

        /**
         * Sets the decimalPlace. *
         * <p>You can use getDecimalPlace() to get the value of decimalPlace</p>
         * * @param decimalPlace decimalPlace
         */
        public void setDecimalPlace(Integer decimalPlace) {
            this.decimalPlace = decimalPlace;
        }
    }

    /**
     * Gets the value of billNo.
     *
     * @return the value of billNo
     */
    public String getBillNo() {
        return billNo;
    }

    /**
     * Sets the billNo. *
     * <p>You can use getBillNo() to get the value of billNo</p>
     * * @param billNo billNo
     */
    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    /**
     * Gets the value of warehouseName.
     *
     * @return the value of warehouseName
     */
    public String getWarehouseName() {
        return warehouseName;
    }

    /**
     * Sets the warehouseName. *
     * <p>You can use getWarehouseName() to get the value of warehouseName</p>
     * * @param warehouseName warehouseName
     */
    public void setWarehouseName(String warehouseName) {
        this.warehouseName = warehouseName;
    }

    /**
     * Gets the value of CheckFinishTime.
     *
     * @return the value of CheckFinishTime
     */
    public String getCheckFinishTime() {
        return CheckFinishTime;
    }

    /**
     * Sets the CheckFinishTime. *
     * <p>You can use getCheckFinishTime() to get the value of CheckFinishTime</p>
     * * @param CheckFinishTime CheckFinishTime
     */
    public void setCheckFinishTime(String checkFinishTime) {
        CheckFinishTime = checkFinishTime;
    }

    /**
     * Gets the value of arrivalNum.
     *
     * @return the value of arrivalNum
     */
    public String getArrivalNum() {
        return arrivalNum;
    }

    /**
     * Sets the arrivalNum. *
     * <p>You can use getArrivalNum() to get the value of arrivalNum</p>
     * * @param arrivalNum arrivalNum
     */
    public void setArrivalNum(String arrivalNum) {
        this.arrivalNum = arrivalNum;
    }

    /**
     * Gets the value of sampleCount.
     *
     * @return the value of sampleCount
     */
    public String getSampleCount() {
        return sampleCount;
    }

    /**
     * Sets the sampleCount. *
     * <p>You can use getSampleCount() to get the value of sampleCount</p>
     * * @param sampleCount sampleCount
     */
    public void setSampleCount(String sampleCount) {
        this.sampleCount = sampleCount;
    }

    /**
     * Gets the value of qualifyCount.
     *
     * @return the value of qualifyCount
     */
    public String getQualifyCount() {
        return qualifyCount;
    }

    /**
     * Sets the qualifyCount. *
     * <p>You can use getQualifyCount() to get the value of qualifyCount</p>
     * * @param qualifyCount qualifyCount
     */
    public void setQualifyCount(String qualifyCount) {
        this.qualifyCount = qualifyCount;
    }

    /**
     * Gets the value of unQualifyCount.
     *
     * @return the value of unQualifyCount
     */
    public String getUnQualifyCount() {
        return unQualifyCount;
    }

    /**
     * Sets the unQualifyCount. *
     * <p>You can use getUnQualifyCount() to get the value of unQualifyCount</p>
     * * @param unQualifyCount unQualifyCount
     */
    public void setUnQualifyCount(String unQualifyCount) {
        this.unQualifyCount = unQualifyCount;
    }

    /**
     * Gets the value of unQualifyList.
     *
     * @return the value of unQualifyList
     */
    public List<CheckItemInfo> getUnQualifyList() {
        return unQualifyList;
    }

    /**
     * Sets the unQualifyList. *
     * <p>You can use getUnQualifyList() to get the value of unQualifyList</p>
     * * @param unQualifyList unQualifyList
     */
    public void setUnQualifyList(List<CheckItemInfo> unQualifyList) {
        this.unQualifyList = unQualifyList;
    }
}
