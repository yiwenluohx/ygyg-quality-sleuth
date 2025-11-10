package cn.ygyg.quality.sleuth.interfaces.model.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.List;

/**
 * 质控模版详情vo
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/11/23 下午6:00
 * @menu 质控模版详情vo
 */
@ApiModel(value = "质控模版详情vo")
public class TemplateDetailVo implements Serializable {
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
     * 所属行业code
     */
    @ApiModelProperty(value = "所属行业code")
    private String bizTagCode;

    /**
     * 所属行业名称
     */
    @ApiModelProperty(value = "所属行业名称")
    private String bizTagName;

    /**
     * 品类code
     */
    @ApiModelProperty(value = "品类code")
    private String classTagCode;

    /**
     * 品类名称
     */
    @ApiModelProperty(value = "品类名称")
    private String classTagName;

    /**
     * 类目唯一编码code
     */
    @ApiModelProperty(value = "类目唯一编码code")
    private List<String> categoryUniqueCodes;

    /**
     * 类目名称集合
     */
    @ApiModelProperty(value = "类目名称集合")
    private List<String> categoryNames;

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
     * 模版配置集合
     */
    @ApiModelProperty(value = "模版配置集合")
    private List<TemplateNode> nodes;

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
     * Gets the value of bizTagCode.
     *
     * @return the value of bizTagCode
     */
    public String getBizTagCode() {
        return bizTagCode;
    }

    /**
     * Sets the bizTagCode. *
     * <p>You can use getBizTagCode() to get the value of bizTagCode</p>
     * * @param bizTagCode bizTagCode
     */
    public void setBizTagCode(String bizTagCode) {
        this.bizTagCode = bizTagCode;
    }

    /**
     * Gets the value of bizTagName.
     *
     * @return the value of bizTagName
     */
    public String getBizTagName() {
        return bizTagName;
    }

    /**
     * Sets the bizTagName. *
     * <p>You can use getBizTagName() to get the value of bizTagName</p>
     * * @param bizTagName bizTagName
     */
    public void setBizTagName(String bizTagName) {
        this.bizTagName = bizTagName;
    }

    /**
     * Gets the value of classTagCode.
     *
     * @return the value of classTagCode
     */
    public String getClassTagCode() {
        return classTagCode;
    }

    /**
     * Sets the classTagCode. *
     * <p>You can use getClassTagCode() to get the value of classTagCode</p>
     * * @param classTagCode classTagCode
     */
    public void setClassTagCode(String classTagCode) {
        this.classTagCode = classTagCode;
    }

    /**
     * Gets the value of classTagName.
     *
     * @return the value of classTagName
     */
    public String getClassTagName() {
        return classTagName;
    }

    /**
     * Sets the classTagName. *
     * <p>You can use getClassTagName() to get the value of classTagName</p>
     * * @param classTagName classTagName
     */
    public void setClassTagName(String classTagName) {
        this.classTagName = classTagName;
    }

    /**
     * Gets the value of categoryUniqueCodes.
     *
     * @return the value of categoryUniqueCodes
     */
    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    /**
     * Sets the categoryUniqueCodes. *
     * <p>You can use getCategoryUniqueCodes() to get the value of categoryUniqueCodes</p>
     * * @param categoryUniqueCodes categoryUniqueCodes
     */
    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    /**
     * Gets the value of categoryNames.
     *
     * @return the value of categoryNames
     */
    public List<String> getCategoryNames() {
        return categoryNames;
    }

    /**
     * Sets the categoryNames. *
     * <p>You can use getCategoryNames() to get the value of categoryNames</p>
     * * @param categoryNames categoryNames
     */
    public void setCategoryNames(List<String> categoryNames) {
        this.categoryNames = categoryNames;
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
     * Gets the value of nodes.
     *
     * @return the value of nodes
     */
    public List<TemplateNode> getNodes() {
        return nodes;
    }

    /**
     * Sets the nodes. *
     * <p>You can use getNodes() to get the value of nodes</p>
     * * @param nodes nodes
     */
    public void setNodes(List<TemplateNode> nodes) {
        this.nodes = nodes;
    }

    /**
     * 模版节点
     */
    public static class TemplateNode {

        /**
         * 模版节点主键ID
         */
        @ApiModelProperty(value = "模版节点主键ID")
        private Long templateNodeId;

        /**
         * 节点名称
         */
        @ApiModelProperty(value = "节点名称")
        private String templateNodeName;

        /**
         * 节点等级 0场景 1模块
         */
        @ApiModelProperty(value = "节点等级 0场景 1模块")
        private Integer nodeLevel;

        /**
         * 节点类型 0实时监控 1实验监控
         */
        @ApiModelProperty(value = "节点类型 0实时监控 1实验监控")
        private Integer nodeType;

        /**
         * 下个等级集合
         */
        @ApiModelProperty(value = "下个等级集合")
        private List<TemplateNode> children;

        /**
         * Gets the value of templateNodeId.
         *
         * @return the value of templateNodeId
         */
        public Long getTemplateNodeId() {
            return templateNodeId;
        }

        /**
         * Sets the templateNodeId. *
         * <p>You can use getTemplateNodeId() to get the value of templateNodeId</p>
         * * @param templateNodeId templateNodeId
         */
        public void setTemplateNodeId(Long templateNodeId) {
            this.templateNodeId = templateNodeId;
        }

        /**
         * Gets the value of templateNodeName.
         *
         * @return the value of templateNodeName
         */
        public String getTemplateNodeName() {
            return templateNodeName;
        }

        /**
         * Sets the templateNodeName. *
         * <p>You can use getTemplateNodeName() to get the value of templateNodeName</p>
         * * @param templateNodeName templateNodeName
         */
        public void setTemplateNodeName(String templateNodeName) {
            this.templateNodeName = templateNodeName;
        }

        /**
         * Gets the value of nodeLevel.
         *
         * @return the value of nodeLevel
         */
        public Integer getNodeLevel() {
            return nodeLevel;
        }

        /**
         * Sets the nodeLevel. *
         * <p>You can use getNodeLevel() to get the value of nodeLevel</p>
         * * @param nodeLevel nodeLevel
         */
        public void setNodeLevel(Integer nodeLevel) {
            this.nodeLevel = nodeLevel;
        }

        /**
         * Gets the value of nodeType.
         *
         * @return the value of nodeType
         */
        public Integer getNodeType() {
            return nodeType;
        }

        /**
         * Sets the nodeType. *
         * <p>You can use getNodeType() to get the value of nodeType</p>
         * * @param nodeType nodeType
         */
        public void setNodeType(Integer nodeType) {
            this.nodeType = nodeType;
        }

        /**
         * Gets the value of children.
         *
         * @return the value of children
         */
        public List<TemplateNode> getChildren() {
            return children;
        }

        /**
         * Sets the children. *
         * <p>You can use getChildren() to get the value of children</p>
         * * @param children children
         */
        public void setChildren(List<TemplateNode> children) {
            this.children = children;
        }
    }
}
