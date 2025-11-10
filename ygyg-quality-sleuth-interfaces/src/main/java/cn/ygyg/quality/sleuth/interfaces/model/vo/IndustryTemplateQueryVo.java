package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.Date;

/**
 * 行业模板列表查询vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/23 上午11:37
 * @menu 行业模板列表查询vo
 */
@ApiModel(value = "行业模板列表查询vo")
public class IndustryTemplateQueryVo implements Serializable {

    /**
     * 模版id
     */
    @ApiModelProperty(value = "模版id")
    private Long templateId;

    /**
     * 模版名称
     */
    @ApiModelProperty(value = "模版名称")
    private String templateName;

    /**
     * 类目名称（多个用逗号分开）
     */
    @ApiModelProperty(value = "类目名称（多个用逗号分开）")
    private String categoryNames;

    /**
     * 所属行业code
     */
    @ApiModelProperty(value = "所属行业code")
    private String industryCode;

    /**
     * 所属行业名称
     */
    @ApiModelProperty(value = "所属行业名称")
    private String industryName;

    /**
     * 品类code
     */
    @ApiModelProperty(value = "品类code")
    private String classCode;

    /**
     * 品类名称
     */
    @ApiModelProperty(value = "品类名称")
    private String className;

    /**
     * 引用次数
     */
    @ApiModelProperty(value = "引用次数")
    private Integer quoteNum = 0;

    /**
     * 所含场景数量
     */
    @ApiModelProperty(value = "所含场景数量")
    private Integer sceneNum;

    /**
     * 质控模块数量
     */
    @ApiModelProperty(value = "质控模块数量")
    private Integer moduleNum;

    /**
     * 状态: 0待生效 1已生效
     */
    @ApiModelProperty(value = "状态: 0待生效 1已生效")
    private Integer state;

    /**
     * 状态文案
     */
    @ApiModelProperty(value = "状态文案")
    private String stateText;

    /**
     * 创建时间
     */
    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    /**
     * Gets the value of templateId.
     *
     * @return the value of templateId
     */
    public Long getTemplateId() {
        return templateId;
    }

    /**
     * Sets the templateId. *
     * <p>You can use getTemplateId() to get the value of templateId</p>
     * * @param templateId templateId
     */
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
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
     * Gets the value of categoryNames.
     *
     * @return the value of categoryNames
     */
    public String getCategoryNames() {
        return categoryNames;
    }

    /**
     * Sets the categoryNames. *
     * <p>You can use getCategoryNames() to get the value of categoryNames</p>
     * * @param categoryNames categoryNames
     */
    public void setCategoryNames(String categoryNames) {
        this.categoryNames = categoryNames;
    }

    /**
     * Gets the value of industryCode.
     *
     * @return the value of industryCode
     */
    public String getIndustryCode() {
        return industryCode;
    }

    /**
     * Sets the industryCode. *
     * <p>You can use getIndustryCode() to get the value of industryCode</p>
     * * @param industryCode industryCode
     */
    public void setIndustryCode(String industryCode) {
        this.industryCode = industryCode;
    }

    /**
     * Gets the value of industryName.
     *
     * @return the value of industryName
     */
    public String getIndustryName() {
        return industryName;
    }

    /**
     * Sets the industryName. *
     * <p>You can use getIndustryName() to get the value of industryName</p>
     * * @param industryName industryName
     */
    public void setIndustryName(String industryName) {
        this.industryName = industryName;
    }

    /**
     * Gets the value of classCode.
     *
     * @return the value of classCode
     */
    public String getClassCode() {
        return classCode;
    }

    /**
     * Sets the classCode. *
     * <p>You can use getClassCode() to get the value of classCode</p>
     * * @param classCode classCode
     */
    public void setClassCode(String classCode) {
        this.classCode = classCode;
    }

    /**
     * Gets the value of className.
     *
     * @return the value of className
     */
    public String getClassName() {
        return className;
    }

    /**
     * Sets the className. *
     * <p>You can use getClassName() to get the value of className</p>
     * * @param className className
     */
    public void setClassName(String className) {
        this.className = className;
    }

    /**
     * Gets the value of quoteNum.
     *
     * @return the value of quoteNum
     */
    public Integer getQuoteNum() {
        return quoteNum;
    }

    /**
     * Sets the quoteNum. *
     * <p>You can use getQuoteNum() to get the value of quoteNum</p>
     * * @param quoteNum quoteNum
     */
    public void setQuoteNum(Integer quoteNum) {
        this.quoteNum = quoteNum;
    }

    /**
     * Gets the value of sceneNum.
     *
     * @return the value of sceneNum
     */
    public Integer getSceneNum() {
        return sceneNum;
    }

    /**
     * Sets the sceneNum. *
     * <p>You can use getSceneNum() to get the value of sceneNum</p>
     * * @param sceneNum sceneNum
     */
    public void setSceneNum(Integer sceneNum) {
        this.sceneNum = sceneNum;
    }

    /**
     * Gets the value of moduleNum.
     *
     * @return the value of moduleNum
     */
    public Integer getModuleNum() {
        return moduleNum;
    }

    /**
     * Sets the moduleNum. *
     * <p>You can use getModuleNum() to get the value of moduleNum</p>
     * * @param moduleNum moduleNum
     */
    public void setModuleNum(Integer moduleNum) {
        this.moduleNum = moduleNum;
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

    /**
     * Gets the value of createTime.
     *
     * @return the value of createTime
     */
    public Date getCreateTime() {
        return createTime;
    }

    /**
     * Sets the createTime. *
     * <p>You can use getCreateTime() to get the value of createTime</p>
     * * @param createTime createTime
     */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }
}
