package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.util.Date;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/28 17:53
 * @menu
 */
public class ProjectItemVo {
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
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;
    /**
     * 批次号
     * Code generator automatic generation
     */
    private String batchNo;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 企业id
     * Code generator automatic generation
     */
    private Long enterpriseId;
    /**
     * 企业名称
     * Code generator automatic generation
     */
    private String enterpriseName;
    /**
     * 检测次数
     */
    private Integer checkCount;
    /**
     * 检测样本不合格数
     */
    private Integer disqualificationCount;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private String lastCheckTime;

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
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

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getEnterpriseName() {
        return enterpriseName;
    }

    public void setEnterpriseName(String enterpriseName) {
        this.enterpriseName = enterpriseName;
    }

    public Integer getCheckCount() {
        return checkCount;
    }

    public void setCheckCount(Integer checkCount) {
        this.checkCount = checkCount;
    }

    public Integer getDisqualificationCount() {
        return disqualificationCount;
    }

    public void setDisqualificationCount(Integer disqualificationCount) {
        this.disqualificationCount = disqualificationCount;
    }

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }
}
