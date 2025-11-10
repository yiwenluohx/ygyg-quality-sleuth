package cn.ygyg.quality.sleuth.core.domain.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 15:45
 * @menu
 */
public class RawProjectItemBo {
    /**
     * 原料批次号
     * Code generator automatic generation
     */
    private String rawMaterialBatchNo;
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 实例项ID
     * Code generator automatic generation
     */
    private Long projectNodeSettingId;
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
    private String parentNoteNames;
    /**
     * 未预警数量
     */
    private Integer notHandledWarningCount;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public String getParentNoteNames() {
        return parentNoteNames;
    }

    public void setParentNoteNames(String parentNoteNames) {
        this.parentNoteNames = parentNoteNames;
    }

    public String getRawMaterialBatchNo() {
        return rawMaterialBatchNo;
    }

    public void setRawMaterialBatchNo(String rawMaterialBatchNo) {
        this.rawMaterialBatchNo = rawMaterialBatchNo;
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

    public Integer getNotHandledWarningCount() {
        return notHandledWarningCount;
    }

    public void setNotHandledWarningCount(Integer notHandledWarningCount) {
        this.notHandledWarningCount = notHandledWarningCount;
    }
}
