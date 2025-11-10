package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 质量标准申请列表查询入参param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/14 下午2:09
 * @menu 质量标准申请列表查询入参param
 */
@ApiModel(value = "质量标准申请列表查询入参param")
public class StandardApplyQueryParam extends PagerModel implements Serializable {

    /**
     * 申请企业id
     */
    @ApiModelProperty(value = "申请企业id")
    private Long applyEid;

    /**
     * 类目唯一code
     */
    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;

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
     * 申请开始时间
     */
    @ApiModelProperty(value = "申请开始时间")
    private Date applyStartTime;

    /**
     * 申请结束时间
     */
    @ApiModelProperty(value = "申请结束时间")
    private Date applyEndTime;

    /**
     * 状态 0：全部 1：待受理 2：已受理  3：已反馈
     */
    @ApiModelProperty(value = "状态 0：全部 1：待受理 2：已受理  3：已反馈")
    private Integer state;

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
     * Gets the value of applyStartTime.
     *
     * @return the value of applyStartTime
     */
    public Date getApplyStartTime() {
        return applyStartTime;
    }

    /**
     * Sets the applyStartTime. *
     * <p>You can use getApplyStartTime() to get the value of applyStartTime</p>
     * * @param applyStartTime applyStartTime
     */
    public void setApplyStartTime(Date applyStartTime) {
        this.applyStartTime = applyStartTime;
    }

    /**
     * Gets the value of applyEndTime.
     *
     * @return the value of applyEndTime
     */
    public Date getApplyEndTime() {
        return applyEndTime;
    }

    /**
     * Sets the applyEndTime. *
     * <p>You can use getApplyEndTime() to get the value of applyEndTime</p>
     * * @param applyEndTime applyEndTime
     */
    public void setApplyEndTime(Date applyEndTime) {
        this.applyEndTime = applyEndTime;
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
}
