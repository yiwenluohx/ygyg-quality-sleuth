package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 15:45
 * @menu
 */
public class RawSnProjectItemBo {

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
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;
    /**
     * 结果
     * Code generator automatic generation
     */
    private String resultCodeName;
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long halfItemTaskId;

    /**
     * 最后检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Long getHalfItemTaskId() {
        return halfItemTaskId;
    }

    public void setHalfItemTaskId(Long halfItemTaskId) {
        this.halfItemTaskId = halfItemTaskId;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultCodeName() {
        return resultCodeName;
    }

    public void setResultCodeName(String resultCodeName) {
        this.resultCodeName = resultCodeName;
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

}
