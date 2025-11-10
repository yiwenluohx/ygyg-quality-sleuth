package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import cn.quality.framework.core.pager.PagerModel;

import java.io.Serializable;

/**
 * 行业模板列表查询入参cmd
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/23 下午12:16
 * @menu 行业模板列表查询入参cmd
 */
public class IndustryTemplateQueryCmd extends PagerModel implements Serializable {

    /**
     * 类目唯一code
     */
    private String categoryUniqueCode;

    /**
     * 模板名称
     */
    private String templateName;

    /**
     * 所属行业 null/""：全部
     */
    private String industryLabel;

    /**
     * 品类标签 null/""：全部
     */
    private String classLabel;

    /**
     * 状态 -1/null： 全部  0： 待生效 1： 已生效
     */
    private Integer state;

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
     * Gets the value of templateName.
     *
     * @return the value of templateName
     */
    public String getTemplateName() {
        return templateName;
    }

    /**
     * Sets the templateName. *
     * <p>You can use getTemplateName() to get the value of templateName</p>
     * * @param templateName templateName
     */
    public void setTemplateName(String templateName) {
        this.templateName = templateName;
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
     * Gets the value of classLabel.
     *
     * @return the value of classLabel
     */
    public String getClassLabel() {
        return classLabel;
    }

    /**
     * Sets the classLabel. *
     * <p>You can use getClassLabel() to get the value of classLabel</p>
     * * @param classLabel classLabel
     */
    public void setClassLabel(String classLabel) {
        this.classLabel = classLabel;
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
