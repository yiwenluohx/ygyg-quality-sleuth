package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 全链模板内容创建cmd
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 11:57
 * @menu 全链模板内容创建cmd
 */
public class ScTemplateNodeCreateCmd implements Serializable {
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

    /** 下个等级集合 */
    private List<ScTemplateNodeCreateCmd> children;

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
    public List<ScTemplateNodeCreateCmd> getChildren() {
        return children;
    }

    /**
     * Sets the children.
     *
     * <p>You can use getChildren() to get the value of children</p>
     *
     * @param children children
     */
    public void setChildren(List<ScTemplateNodeCreateCmd> children) {
        this.children = children;
    }
}
