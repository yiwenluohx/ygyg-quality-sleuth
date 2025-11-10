package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanNodeCmd;

import javax.validation.constraints.*;
import java.io.Serializable;
import java.util.List;

/**
 * 质检方案保存Cmd
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/29 15:35
 * @menu 质检方案保存Cmd
 */
public class CheckPlanEditSaveOrCommitParam implements Serializable {

    /**
     * 方案唯一CODE
     */
    @NotNull(message = "方案版本ID为空", groups = {Def.class})
    private Long planId;
    /**
     * 模版ID
     */
    private Long templateId;

    /**
     * 方案名称
     */
    @NotBlank(message = "方案名称为空", groups = {Def.class})
    @Pattern(regexp = "^[a-zA-Z0-9_\u4e00-\u9fa5]+$", message = "名称格式：汉字，字母，数字，下划线", groups = {Def.class})
    private String planName;
    /**
     * 标准表主键
     */
    @NotNull(message = "产品质量标准为空", groups = {Def.class})
    private Long standardId;

    @NotNull(message = "产品质量标准为空", groups = {Def.class})
    private String standardUniqueCode;

    /**
     * 唯一类目编码
     */
    @NotBlank(message = "类目编码为空", groups = {Def.class})
    private String categoryUniqueCode;
    /**
     * 行业标签code
     */
    @NotBlank(message = "行业标签编码为空", groups = {Def.class})
    private String bizTagCode;
    /**
     * 行业标签名称
     */
    @NotBlank(message = "行业标签名称为空", groups = {Def.class})
    private String bizTagName;
    /**
     * 场景标签
     */
    private String sceneTag;
    /**
     * 全局锁
     */
    @NotNull(message = "锁编码为空", groups = {Def.class})
    private Integer globalLock;
    /**
     * 方案节点结构
     */
    @NotEmpty(message = "请先添加质控场景", groups = Commit.class)
    @Size(min = 1, message = "请先添加质控场景", groups = Commit.class)
    private List<Node> nodes;

    public interface Commit {

    }

    public interface Def {
    }

    /**
     * Gets the value of planId. *
     *
     * @return the value of planId
     */
    public Long getPlanId() {
        return planId;
    }

    /**
     * Sets the planId.
     *
     * <p>You can use getPlanId() to get the value of planId</p>
     *
     * @param planId planId
     */
    public void setPlanId(Long planId) {
        this.planId = planId;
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
     * Gets the value of planName. *
     *
     * @return the value of planName
     */
    public String getPlanName() {
        return planName;
    }

    /**
     * Sets the planName.
     *
     * <p>You can use getPlanName() to get the value of planName</p>
     *
     * @param planName planName
     */
    public void setPlanName(String planName) {
        this.planName = planName;
    }

    /**
     * Gets the value of standardId. *
     *
     * @return the value of standardId
     */
    public Long getStandardId() {
        return standardId;
    }

    /**
     * Sets the standardId.
     *
     * <p>You can use getStandardId() to get the value of standardId</p>
     *
     * @param standardId standardId
     */
    public void setStandardId(Long standardId) {
        this.standardId = standardId;
    }

    /**
     * Gets the value of categoryUniqueCode. *
     *
     * @return the value of categoryUniqueCode
     */
    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    /**
     * Sets the categoryUniqueCode.
     *
     * <p>You can use getCategoryUniqueCode() to get the value of categoryUniqueCode</p>
     *
     * @param categoryUniqueCode categoryUniqueCode
     */
    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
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
     * Gets the value of sceneTag. *
     *
     * @return the value of sceneTag
     */
    public String getSceneTag() {
        return sceneTag;
    }

    /**
     * Sets the sceneTag.
     *
     * <p>You can use getSceneTag() to get the value of sceneTag</p>
     *
     * @param sceneTag sceneTag
     */
    public void setSceneTag(String sceneTag) {
        this.sceneTag = sceneTag;
    }

    /**
     * Gets the value of globalLock. *
     *
     * @return the value of globalLock
     */
    public Integer getGlobalLock() {
        return globalLock;
    }

    /**
     * Sets the globalLock.
     *
     * <p>You can use getGlobalLock() to get the value of globalLock</p>
     *
     * @param globalLock globalLock
     */
    public void setGlobalLock(Integer globalLock) {
        this.globalLock = globalLock;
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

    public static class Node extends CheckPlanNodeCmd {

    }

    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }
}
