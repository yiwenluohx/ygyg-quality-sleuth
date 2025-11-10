package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 全链模板创建Cmd类
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 11:15
 * @menu 全链模板创建Cmd类
 */
public class ScTemplateCreateOrEditCmd implements Serializable {
    /**
     * 模版ID
     */
    private Long templateId;
    /**
     * 模版名称
     */
    private String templateName;
    /**
     * 行业标签code
     */
    private String bizTagCode;
    /**
     * 行业标签名称
     */
    private String bizTagName;
    /**
     * 品类标签code
     */
    private String classTagCode;
    /**
     * 品类标签名称
     */
    private String classTagName;

    /** 类目编码 */
    private List<String> categoryUniqueCodes;

    /** 内容 */
    private List<ScTemplateNodeCreateCmd> nodes;

    /**
     * Gets the value of templateId. *
     *
     * @return the value of templateId
     */
    public Long getTemplateId() {
        return templateId;
    }

    /**
     * Sets the templateId.
     *
     * <p>You can use getTemplateId() to get the value of templateId</p>
     *
     * @param templateId templateId
     */
    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    /**
     * Gets the value of templateName. *
     *
     * @return the value of templateName
     */
    public String getTemplateName() {
        return templateName;
    }

    /**
     * Sets the templateName.
     *
     * <p>You can use getTemplateName() to get the value of templateName</p>
     *
     * @param templateName templateName
     */
    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    /**
     * Gets the value of bizTagCode. *
     *
     * @return the value of bizTagCode
     */
    public String getBizTagCode() {
        return bizTagCode;
    }

    /**
     * Sets the bizTagCode.
     *
     * <p>You can use getBizTagCode() to get the value of bizTagCode</p>
     *
     * @param bizTagCode bizTagCode
     */
    public void setBizTagCode(String bizTagCode) {
        this.bizTagCode = bizTagCode;
    }

    /**
     * Gets the value of bizTagName. *
     *
     * @return the value of bizTagName
     */
    public String getBizTagName() {
        return bizTagName;
    }

    /**
     * Sets the bizTagName.
     *
     * <p>You can use getBizTagName() to get the value of bizTagName</p>
     *
     * @param bizTagName bizTagName
     */
    public void setBizTagName(String bizTagName) {
        this.bizTagName = bizTagName;
    }

    /**
     * Gets the value of classTagCode. *
     *
     * @return the value of classTagCode
     */
    public String getClassTagCode() {
        return classTagCode;
    }

    /**
     * Sets the classTagCode.
     *
     * <p>You can use getClassTagCode() to get the value of classTagCode</p>
     *
     * @param classTagCode classTagCode
     */
    public void setClassTagCode(String classTagCode) {
        this.classTagCode = classTagCode;
    }

    /**
     * Gets the value of classTagName. *
     *
     * @return the value of classTagName
     */
    public String getClassTagName() {
        return classTagName;
    }

    /**
     * Sets the classTagName.
     *
     * <p>You can use getClassTagName() to get the value of classTagName</p>
     *
     * @param classTagName classTagName
     */
    public void setClassTagName(String classTagName) {
        this.classTagName = classTagName;
    }

    /**
     * Gets the value of categoryUniqueCodes. *
     *
     * @return the value of categoryUniqueCodes
     */
    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    /**
     * Sets the categoryUniqueCodes.
     *
     * <p>You can use getCategoryUniqueCodes() to get the value of categoryUniqueCodes</p>
     *
     * @param categoryUniqueCodes categoryUniqueCodes
     */
    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    /**
     * Gets the value of nodes. *
     *
     * @return the value of nodes
     */
    public List<ScTemplateNodeCreateCmd> getNodes() {
        return nodes;
    }

    /**
     * Sets the nodes.
     *
     * <p>You can use getNodes() to get the value of nodes</p>
     *
     * @param nodes nodes
     */
    public void setNodes(List<ScTemplateNodeCreateCmd> nodes) {
        this.nodes = nodes;
    }

    /**
     * 是创建
     *
     * @return boolean
     */
    public boolean isCreate() {
        return this.templateId == null || this.templateId == 0;
    }
}
