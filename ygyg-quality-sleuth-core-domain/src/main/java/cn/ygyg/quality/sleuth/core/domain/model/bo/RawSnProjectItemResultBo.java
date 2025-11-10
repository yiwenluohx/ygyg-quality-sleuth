package cn.ygyg.quality.sleuth.core.domain.model.bo;

import javax.persistence.Column;
import javax.persistence.Id;
import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/14 15:45
 * @menu
 */
public class RawSnProjectItemResultBo {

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
     *
     * Code generator automatic generation
     */
    private String parentNoteNames;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private Date iotCheckTime;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    private Date createTime;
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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }

    public String getParentNoteNames() {
        return parentNoteNames;
    }

    public void setParentNoteNames(String parentNoteNames) {
        this.parentNoteNames = parentNoteNames;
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
