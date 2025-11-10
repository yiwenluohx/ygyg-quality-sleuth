package cn.ygyg.quality.sleuth.interfaces.model.vo;

import java.io.Serializable;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/11 16:32
 */
public class GoodsBatchProjectItemVo implements Serializable {
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 实例名称
     */
    private String projectName;
    /**
     * 场景名称
     */
    private String sceneName;
    /**
     * 模块名称
     */
    private String modelName;
    /**
     * 质控项
     */
    private String itemName;
    /**
     * 计划id
     */
    private Long productionBatchId;


    private String uniqueStringCode;

    /**
     * 影响范围
     */
    private Integer scopeType;
    /**
     * 影响范围描述
     */
    private String scopeTypeDesc;
    /**
     * 未预警数量
     */
    private Integer notHandledWarningCount;

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    public String getScopeTypeDesc() {
        return scopeTypeDesc;
    }

    public void setScopeTypeDesc(String scopeTypeDesc) {
        this.scopeTypeDesc = scopeTypeDesc;
    }

    public Integer getNotHandledWarningCount() {
        return notHandledWarningCount;
    }

    public void setNotHandledWarningCount(Integer notHandledWarningCount) {
        this.notHandledWarningCount = notHandledWarningCount;
    }

    public String getUniqueStringCode() {
        return uniqueStringCode;
    }

    public void setUniqueStringCode(String uniqueStringCode) {
        this.uniqueStringCode = uniqueStringCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getSceneName() {
        return sceneName;
    }

    public void setSceneName(String sceneName) {
        this.sceneName = sceneName;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getProductionBatchId() {
        return productionBatchId;
    }

    public void setProductionBatchId(Long productionBatchId) {
        this.productionBatchId = productionBatchId;
    }
}
