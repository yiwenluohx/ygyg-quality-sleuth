package cn.ygyg.quality.sleuth.interfaces.model.param;


import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;

/**
 * 平台标准详情入参
 *
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/11 18:30
 * @menu
 */
public class StandardDetailParam {

    /**
     * 平台标准唯一code
     */
    @ApiModelProperty(value = "平台标准唯一code")
    @NotEmpty(message = "标准唯一code不能为空")
    private String platformStandardUniqueCode;

    /**
     * 标准状态  0 待发布/草稿  2已生效  不传默认查生效
     */
    @ApiModelProperty(value = "0 待发布/草稿  2已生效")
    private Integer state;

    /**
     * Gets the value of state
     *
     * @return the value of state
     */
    public Integer getState() {
        return state;
    }

    /**
     * Sets the state
     * <p>You can use getState() to get the value of state</p>
     *
     * @param state state
     */
    public void setState(Integer state) {
        this.state = state;
    }

    public String getPlatformStandardUniqueCode() {
        return platformStandardUniqueCode;
    }

    public void setPlatformStandardUniqueCode(String platformStandardUniqueCode) {
        this.platformStandardUniqueCode = platformStandardUniqueCode;
    }
}
