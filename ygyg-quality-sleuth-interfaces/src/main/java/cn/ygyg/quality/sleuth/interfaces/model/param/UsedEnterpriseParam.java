package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.quality.framework.core.pager.PagerModel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 已使用标准企业分页查询param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/12 下午7:02
 * @menu 已使用标准企业分页查询param
 */
@ApiModel(value = "已使用标准企业分页查询param")
public class UsedEnterpriseParam extends PagerModel implements Serializable {

    /**
     * 标准唯一code
     */
    @ApiModelProperty(value = "标准唯一code")
    private String standardUniqueCode;

    /**
     * Gets the value of standardUniqueCode.
     *
     * @return the value of standardUniqueCode
     */
    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    /**
     * Sets the standardUniqueCode. *
     * <p>You can use getStandardUniqueCode() to get the value of standardUniqueCode</p>
     * * @param standardUniqueCode standardUniqueCode
     */
    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }
}
