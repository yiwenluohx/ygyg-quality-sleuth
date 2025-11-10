package cn.ygyg.quality.sleuth.application.model.bo;

import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;
import java.util.Date;

/**
 * 运营阶段详情列表
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/3/29 14:09
 * @menu 运营阶段详情列表
 */
public class OperationItemTaskListBo implements Serializable {
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long operateItemTaskId;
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
     * 检测次数
     */
    private Integer checkCount;
    /**
     * 异常次数
     */
    private Integer unusualCount;
    /**
     * 最后检测时间
     */
    private String lastCheckTime;
    /**
     * 实例项ID
     * Code generator automatic generation
     */
    private Long projectNodeSettingId;
    /**
     * 新奥追溯码
     * Code generator automatic generation
     */
    private String ennCode;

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
     * 物联检测时间
     * Code generator automatic generation
     */
    private Date iotCheckTime;


    public Long getOperateItemTaskId() {
        return operateItemTaskId;
    }

    public void setOperateItemTaskId(Long operateItemTaskId) {
        this.operateItemTaskId = operateItemTaskId;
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

    public Integer getCheckCount() {
        return checkCount;
    }

    public void setCheckCount(Integer checkCount) {
        this.checkCount = checkCount;
    }

    public Integer getUnusualCount() {
        return unusualCount;
    }

    public void setUnusualCount(Integer unusualCount) {
        this.unusualCount = unusualCount;
    }

    public String getLastCheckTime() {
        return lastCheckTime;
    }

    public void setLastCheckTime(String lastCheckTime) {
        this.lastCheckTime = lastCheckTime;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public String getEnnCode() {
        return ennCode;
    }

    public void setEnnCode(String ennCode) {
        this.ennCode = ennCode;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Date getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(Date iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }
}
