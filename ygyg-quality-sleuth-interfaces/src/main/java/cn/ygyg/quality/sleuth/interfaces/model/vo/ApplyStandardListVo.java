package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 申请标准名称列表vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/15 上午10:44
 * @menu 申请标准名称列表vo
 */
@ApiModel(value = "申请标准名称列表vo")
public class ApplyStandardListVo implements Serializable {
    /**
     * 申请标准id
     */
    @ApiModelProperty(value = "申请标准id")
    private Long applyId;

    /**
     * 申请标准名称
     */
    @ApiModelProperty(value = "申请标准名称")
    private String applyName;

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
}
