package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.io.Serializable;

/**
 * 质检呢方案创建时查询的模板列表cmd
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/29 下午6:03
 * @menu 质检呢方案创建时查询的模板列表cmd
 */
public class PlanTemplateQueryCmd extends PagerModel implements Serializable {

    /**
     * 类目唯一code
     */
    private String categoryUniqueCode;

    /**
     * 所属行业 null/""：全部
     */
    private String industryLabel;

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
}
