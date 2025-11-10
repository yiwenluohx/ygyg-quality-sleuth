package cn.ygyg.quality.sleuth.core.domain.model.bo;

import javax.persistence.Column;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 16:15
 * @menu 单品详情列表
 */
public class SingleDetailResultBo {
    /**
     * 质检要项事件主键
     * Code generator automatic generation
     */
    private Long itemTaskId;
    /**
     * 实例名称
     * Code generator automatic generation
     */
    private String namePath;
    /**
     * 实例主键
     * Code generator automatic generation
     */
    private Long projectId;
    /**
     * 实例名称
     * Code generator automatic generation
     */
    private String projectName;
    /**
     * 场景名称
     */
    private String sceneName;
    /**
     * 模块名称
     */
    private String moduleName;
    /**
     * 质控项名称
     */
    private String itemName;
    /**
     * 1合格 2异常 0未检测
     * Code generator automatic generation
     */
    private Integer resultCode;
    /**
     * 同样品第几次数
     * Code generator automatic generation
     */
    private Integer recheckCount;
    /**
     * 检测类型
     * Code generator automatic generation
     */
    private String recheckCountDesc;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private String iotCheckTime;
    /**
     * 物联检测时间
     * Code generator automatic generation
     */
    private String createTime;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 唯一类目名称
     * Code generator automatic generation
     */
    private String categoryNamePath;
    /**
     * 复检唯一code
     * Code generator automatic generation
     */
    private String recheckCode;
    /**
     * 0无需处理 1已处理 2未处理
     * Code generator automatic generation
     */
    private Integer disposeCode;
    /**
     * -1 未知 0质量问题 1非质量问题
     * Code generator automatic generation
     */
    private Integer disposeResult;

    public Integer getDisposeCode() {
        return disposeCode;
    }

    public void setDisposeCode(Integer disposeCode) {
        this.disposeCode = disposeCode;
    }

    public Integer getDisposeResult() {
        return disposeResult;
    }

    public void setDisposeResult(Integer disposeResult) {
        this.disposeResult = disposeResult;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public String getRecheckCode() {
        return recheckCode;
    }

    public void setRecheckCode(String recheckCode) {
        this.recheckCode = recheckCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public String getNamePath() {
        return namePath;
    }

    public void setNamePath(String namePath) {
        this.namePath = namePath;
    }

    public Long getItemTaskId() {
        return itemTaskId;
    }

    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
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

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public Integer getRecheckCount() {
        return recheckCount;
    }

    public void setRecheckCount(Integer recheckCount) {
        this.recheckCount = recheckCount;
    }

    public String getRecheckCountDesc() {
        return recheckCountDesc;
    }

    public void setRecheckCountDesc(String recheckCountDesc) {
        this.recheckCountDesc = recheckCountDesc;
    }

    public String getIotCheckTime() {
        return iotCheckTime;
    }

    public void setIotCheckTime(String iotCheckTime) {
        this.iotCheckTime = iotCheckTime;
    }
}
