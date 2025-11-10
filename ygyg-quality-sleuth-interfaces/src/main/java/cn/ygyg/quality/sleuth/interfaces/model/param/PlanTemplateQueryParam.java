package cn.ygyg.quality.sleuth.interfaces.model.param;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * 质检方案创建时查询的模板列表param
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/29 下午4:26
 * @menu 质检方案创建时查询的模板列表param
 */
@ApiModel(value = "质检方案创建时查询的模板列表param")
public class PlanTemplateQueryParam implements Serializable {

    /**
     * 类目唯一code
     */
    @ApiModelProperty(value = "类目唯一code")
    private String categoryUniqueCode;

    /**
     * 所属行业 null/""：全部
     */
    @ApiModelProperty(value = "所属行业 null/\"\"：全部 ")
    private String industryLabel;

    /**
     * 展示数量
     */
    @ApiModelProperty(value = "展示数量")
    private Integer limit = 5;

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
     * Gets the value of industryLabel.
     *
     * @return the value of industryLabel
     */
    public String getIndustryLabel() {
        return industryLabel;
    }

    /**
     * Sets the industryLabel. *
     * <p>You can use getIndustryLabel() to get the value of industryLabel</p>
     * * @param industryLabel industryLabel
     */
    public void setIndustryLabel(String industryLabel) {
        this.industryLabel = industryLabel;
    }

    /**
     * Gets the value of limit.
     *
     * @return the value of limit
     */
    public Integer getLimit() {
        return limit;
    }

    /**
     * Sets the limit. *
     * <p>You can use getLimit() to get the value of limit</p>
     * * @param limit limit
     */
    public void setLimit(Integer limit) {
        this.limit = limit;
    }
}
