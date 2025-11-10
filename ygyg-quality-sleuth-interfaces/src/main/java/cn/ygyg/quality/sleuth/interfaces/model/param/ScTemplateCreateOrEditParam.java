package cn.ygyg.quality.sleuth.interfaces.model.param;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.io.Serializable;
import java.util.List;

/**
 * 保存和发布的入参对象
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 13:50
 * @menu 保存和发布的入参对象
 */
public class ScTemplateCreateOrEditParam implements Serializable {

    /**
     * 模版ID
     */
    private Long templateId;
    /**
     * 模版名称
     */
    @NotBlank(message = "模板名称为空", groups = {Save.class, Push.class})
    @Pattern(regexp = "^[a-zA-Z0-9_\u4e00-\u9fa5]+$", message = "名称格式：汉字，字母，数字，下划线")
    private String templateName;
    /**
     * 行业标签code
     */
    @NotBlank(message = "行业标签为空", groups = {Push.class})
    private String bizTagCode;
    /**
     * 行业标签名称
     */
    @NotBlank(message = "行业标签为空", groups = {Push.class})
    private String bizTagName;
    /**
     * 品类标签code
     */
    @NotBlank(message = "品类标签为空", groups = {Push.class})
    private String classTagCode;
    /**
     * 品类标签名称
     */
    @NotBlank(message = "品类标签为空", groups = {Push.class})
    private String classTagName;

    /** 类目编码 */
    @NotNull(message = "使用范围为空", groups = {Push.class})
    private List<String> categoryUniqueCodes;

    /** 内容 */
    @NotNull(message = "最少一个场景", groups = {Push.class})
    private List<Node> nodes;

    public interface Save {
    }

    public interface Push {
    }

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
    public List<Node> getNodes() {
        return nodes;
    }

    /**
     * Sets the nodes.
     *
     * <p>You can use getNodes() to get the value of nodes</p>
     *
     * @param nodes nodes
     */
    public void setNodes(List<Node> nodes) {
        this.nodes = nodes;
    }

    public static class Node {
        /**
         * 模版节点主键ID
         */
        private Long templateNodeId;
        /**
         * 节点名称
         */
        private String templateNodeName;
        /**
         * 节点等级 0场景 1模块
         */
        private Integer nodeLevel;
        /**
         * 节点类型 0实时监控 1实验监控
         */
        private Integer nodeType;
        /**
         * 下个等级集合
         */
        private List<Node> children;

        /**
         * Gets the value of templateNodeId. *
         *
         * @return the value of templateNodeId
         */
        public Long getTemplateNodeId() {
            return templateNodeId;
        }

        /**
         * Sets the templateNodeId.
         *
         * <p>You can use getTemplateNodeId() to get the value of templateNodeId</p>
         *
         * @param templateNodeId templateNodeId
         */
        public void setTemplateNodeId(Long templateNodeId) {
            this.templateNodeId = templateNodeId;
        }

        /**
         * Gets the value of templateNodeName. *
         *
         * @return the value of templateNodeName
         */
        public String getTemplateNodeName() {
            return templateNodeName;
        }

        /**
         * Sets the templateNodeName.
         *
         * <p>You can use getTemplateNodeName() to get the value of templateNodeName</p>
         *
         * @param templateNodeName templateNodeName
         */
        public void setTemplateNodeName(String templateNodeName) {
            this.templateNodeName = templateNodeName;
        }

        /**
         * Gets the value of nodeLevel. *
         *
         * @return the value of nodeLevel
         */
        public Integer getNodeLevel() {
            return nodeLevel;
        }

        /**
         * Sets the nodeLevel.
         *
         * <p>You can use getNodeLevel() to get the value of nodeLevel</p>
         *
         * @param nodeLevel nodeLevel
         */
        public void setNodeLevel(Integer nodeLevel) {
            this.nodeLevel = nodeLevel;
        }

        /**
         * Gets the value of nodeType. *
         *
         * @return the value of nodeType
         */
        public Integer getNodeType() {
            return nodeType;
        }

        /**
         * Sets the nodeType.
         *
         * <p>You can use getNodeType() to get the value of nodeType</p>
         *
         * @param nodeType nodeType
         */
        public void setNodeType(Integer nodeType) {
            this.nodeType = nodeType;
        }

        /**
         * Gets the value of children. *
         *
         * @return the value of children
         */
        public List<Node> getChildren() {
            return children;
        }

        /**
         * Sets the children.
         *
         * <p>You can use getChildren() to get the value of children</p>
         *
         * @param children children
         */
        public void setChildren(List<Node> children) {
            this.children = children;
        }
    }
}
