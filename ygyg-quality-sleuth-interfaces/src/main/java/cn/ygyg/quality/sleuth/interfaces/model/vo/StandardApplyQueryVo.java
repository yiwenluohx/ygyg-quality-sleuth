package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 标准申请列表查询vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/14 下午2:25
 * @menu 标准申请列表查询vo
 */
@ApiModel(value = "标准申请列表查询vo")
public class StandardApplyQueryVo implements Serializable {

    /**
     * 待受理需求量
     */
    @ApiModelProperty(value = "待受理需求量")
    private Integer toBeAcceptedNum;

    /**
     * 待反馈需求量
     */
    @ApiModelProperty(value = "待反馈需求量")
    private Integer toBeFedBackNum;

    /**
     * 申请列表
     */
    @ApiModelProperty(value = "申请列表")
    private List<StandardApply> applyList;

    public static class StandardApply{
        /**
         * 申请id
         */
        @ApiModelProperty(value = "申请id")
        private Long applyId;

        /**
         * 申请标准名称
         */
        @ApiModelProperty(value = "申请标准名称")
        private String applyName;

        /**
         * 申请编码
         */
        @ApiModelProperty(value = "申请编码")
        private String applyCode;

        /**
         * 申请企业id
         */
        @ApiModelProperty(value = "申请企业id")
        private Long applyEid;

        /**
         * 申请企业名称
         */
        @ApiModelProperty(value = "申请企业名称")
        private String applyEName;

        /**
         * 类目唯一code
         */
        @ApiModelProperty(value = "类目唯一code")
        private String categoryUniqueCode;

        /**
         * 类目名称路径，平台类目时有
         */
        @ApiModelProperty(value = "类目名称")
        private String categoryNamePath;

        /**
         * 申请类型
         */
        @ApiModelProperty(value = "申请类型")
        private Integer applyType;

        /**
         * 申请类型文案
         */
        @ApiModelProperty(value = "申请类型文案")
        private Integer applyTypeText;

        /**
         * 申请时间
         */
        @ApiModelProperty(value = "申请时间")
        private Date applyTime;

        /**
         * 申请状态
         */
        @ApiModelProperty(value = "申请状态")
        private Integer state;

        /**
         * 申请状态文案
         */
        @ApiModelProperty(value = "申请状态文案")
        private String stateText;

        /**
         * Gets the value of applyId.
         *
         * @return the value of applyId
         */
        public Long getApplyId() {
            return applyId;
        }

        /**
         * Sets the applyId. *
         * <p>You can use getApplyId() to get the value of applyId</p>
         * * @param applyId applyId
         */
        public void setApplyId(Long applyId) {
            this.applyId = applyId;
        }

        /**
         * Gets the value of applyName.
         *
         * @return the value of applyName
         */
        public String getApplyName() {
            return applyName;
        }

        /**
         * Sets the applyName. *
         * <p>You can use getApplyName() to get the value of applyName</p>
         * * @param applyName applyName
         */
        public void setApplyName(String applyName) {
            this.applyName = applyName;
        }

        /**
         * Gets the value of applyCode.
         *
         * @return the value of applyCode
         */
        public String getApplyCode() {
            return applyCode;
        }

        /**
         * Sets the applyCode. *
         * <p>You can use getApplyCode() to get the value of applyCode</p>
         * * @param applyCode applyCode
         */
        public void setApplyCode(String applyCode) {
            this.applyCode = applyCode;
        }

        /**
         * Gets the value of applyEid.
         *
         * @return the value of applyEid
         */
        public Long getApplyEid() {
            return applyEid;
        }

        /**
         * Sets the applyEid. *
         * <p>You can use getApplyEid() to get the value of applyEid</p>
         * * @param applyEid applyEid
         */
        public void setApplyEid(Long applyEid) {
            this.applyEid = applyEid;
        }

        /**
         * Gets the value of applyEName.
         *
         * @return the value of applyEName
         */
        public String getApplyEName() {
            return applyEName;
        }

        /**
         * Sets the applyEName. *
         * <p>You can use getApplyEName() to get the value of applyEName</p>
         * * @param applyEName applyEName
         */
        public void setApplyEName(String applyEName) {
            this.applyEName = applyEName;
        }

        /**
         * Gets the value of categoryUniqueCode.
         *
         * @return the value of categoryUniqueCode
         */
        public String getCategoryUniqueCode() {
            return categoryUniqueCode;
        }

        /**
         * Sets the categoryUniqueCode. *
         * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
         * * @param categoryUniqueCode categoryUniqueCode
         */
        public void setCategoryUniqueCode(String categoryUniqueCode) {
            this.categoryUniqueCode = categoryUniqueCode;
        }

        /**
         * Gets the value of categoryNamePath.
         *
         * @return the value of categoryNamePath
         */
        public String getCategoryNamePath() {
            return categoryNamePath;
        }

        /**
         * Sets the categoryNamePath. *
         * <p>You can use getCategoryNamePath() to get the value of categoryNamePath</p>
         * * @param categoryNamePath categoryNamePath
         */
        public void setCategoryNamePath(String categoryNamePath) {
            this.categoryNamePath = categoryNamePath;
        }

        /**
         * Gets the value of applyType.
         *
         * @return the value of applyType
         */
        public Integer getApplyType() {
            return applyType;
        }

        /**
         * Sets the applyType. *
         * <p>You can use getApplyType() to get the value of applyType</p>
         * * @param applyType applyType
         */
        public void setApplyType(Integer applyType) {
            this.applyType = applyType;
        }

        /**
         * Gets the value of applyTypeText.
         *
         * @return the value of applyTypeText
         */
        public Integer getApplyTypeText() {
            return applyTypeText;
        }

        /**
         * Sets the applyTypeText. *
         * <p>You can use getApplyTypeText() to get the value of applyTypeText</p>
         * * @param applyTypeText applyTypeText
         */
        public void setApplyTypeText(Integer applyTypeText) {
            this.applyTypeText = applyTypeText;
        }

        /**
         * Gets the value of applyTime.
         *
         * @return the value of applyTime
         */
        public Date getApplyTime() {
            return applyTime;
        }

        /**
         * Sets the applyTime. *
         * <p>You can use getApplyTime() to get the value of applyTime</p>
         * * @param applyTime applyTime
         */
        public void setApplyTime(Date applyTime) {
            this.applyTime = applyTime;
        }

        /**
         * Gets the value of state.
         *
         * @return the value of state
         */
        public Integer getState() {
            return state;
        }

        /**
         * Sets the state. *
         * <p>You can use getState() to get the value of state</p>
         * * @param state state
         */
        public void setState(Integer state) {
            this.state = state;
        }

        /**
         * Gets the value of stateText.
         *
         * @return the value of stateText
         */
        public String getStateText() {
            return stateText;
        }

        /**
         * Sets the stateText. *
         * <p>You can use getStateText() to get the value of stateText</p>
         * * @param stateText stateText
         */
        public void setStateText(String stateText) {
            this.stateText = stateText;
        }
    }

    /**
     * Gets the value of toBeAcceptedNum.
     *
     * @return the value of toBeAcceptedNum
     */
    public Integer getToBeAcceptedNum() {
        return toBeAcceptedNum;
    }

    /**
     * Sets the toBeAcceptedNum. *
     * <p>You can use getToBeAcceptedNum() to get the value of toBeAcceptedNum</p>
     * * @param toBeAcceptedNum toBeAcceptedNum
     */
    public void setToBeAcceptedNum(Integer toBeAcceptedNum) {
        this.toBeAcceptedNum = toBeAcceptedNum;
    }

    /**
     * Gets the value of toBeFedBackNum.
     *
     * @return the value of toBeFedBackNum
     */
    public Integer getToBeFedBackNum() {
        return toBeFedBackNum;
    }

    /**
     * Sets the toBeFedBackNum. *
     * <p>You can use getToBeFedBackNum() to get the value of toBeFedBackNum</p>
     * * @param toBeFedBackNum toBeFedBackNum
     */
    public void setToBeFedBackNum(Integer toBeFedBackNum) {
        this.toBeFedBackNum = toBeFedBackNum;
    }

    /**
     * Gets the value of applyList.
     *
     * @return the value of applyList
     */
    public List<StandardApply> getApplyList() {
        return applyList;
    }

    /**
     * Sets the applyList. *
     * <p>You can use getApplyList() to get the value of applyList</p>
     * * @param applyList applyList
     */
    public void setApplyList(List<StandardApply> applyList) {
        this.applyList = applyList;
    }
}
