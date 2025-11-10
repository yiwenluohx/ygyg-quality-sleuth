package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;

/**
 * 查询标准名称入参param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/16 下午4:15
 * @menu 查询标准名称入参param
 */
@ApiModel(value = "查询标准名称入参param")
public class SelectStandardNameParam implements Serializable {

    @ApiModelProperty(value = "企业id")
    @NotNull(message = "企业id为空")
    private Long eid;

    @ApiModelProperty(value = "类目唯一编码")
    @NotEmpty(message = "类目唯一编码为空")
    private String categoryUniqueCode;

    /**
     * Gets the value of eid.
     *
     * @return the value of eid
     */
    public Long getEid() {
        return eid;
    }

    /**
     * Sets the eid. *
     * <p>You can use getEid() to get the value of eid</p>
     * * @param eid eid
     */
    public void setEid(Long eid) {
        this.eid = eid;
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
}
