package cn.ygyg.quality.sleuth.core.domain.model.bo;

import javax.persistence.Column;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/11/29 14:50
 * @menu 方案列表查询出参
 */
public class CheckPlanBo {

    /**
     * 方案主键
     * Code generator automatic generation
     */

    private Long planId;
    /**
     * 标准表主键
     * Code generator automatic generation
     */
    private Long standardId;
    /**
     * 标准唯一code
     * Code generator automatic generation
     */
    private String standardUniqueCode;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryNamePath;
    /**
     * 标准名称
     * Code generator automatic generation
     */
    private String standardName;
    /**
     * 方案名称
     * Code generator automatic generation
     */
    private String planName;
    /**
     * 方案唯一CODE
     * Code generator automatic generation
     */
    private String planUniqueCode;
    /**
     * 版本号
     * Code generator automatic generation
     */
    private Integer dataVersion;
    /**
     * 行业标签名称
     * Code generator automatic generation
     */
    private String bizTagName;
    /**
     * 场景标签
     * Code generator automatic generation
     */
    private String sceneTag;
    /**
     * 发布时间（已生效展示发布时间待生效展示创建时间）
     * Code generator automatic generation
     */
    private String publishTime;
    /**
     * 指标项数
     */
    private Integer itemCount;
    /**
     * 合计指标项数
     */
    private Integer allItemCount;
    /**
     * 供应商实例数
     */
    private Integer supplierInstanceCount;
    /**
     * 所含模块数
     */
    private Integer moduleCount;
    /**
     * 质控项数
     */
    private Integer checkItemCount;
    /**
     * 方案状态 0-待生效, 1-已通过, 2-已失效
     * Code generator automatic generation
     */
    private Integer state;
    /**
     * 创建时间
     * Code generator automatic generation
     */
    private String createTime;

    public String getStandardUniqueCode() {
        return standardUniqueCode;
    }

    public void setStandardUniqueCode(String standardUniqueCode) {
        this.standardUniqueCode = standardUniqueCode;
    }

    public Integer getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public Integer getState() {
        return state;
    }

    public void setState(Integer state) {
        this.state = state;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public Long getStandardId() {
        return standardId;
    }

    public void setStandardId(Long standardId) {
        this.standardId = standardId;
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

    public String getStandardName() {
        return standardName;
    }

    public void setStandardName(String standardName) {
        this.standardName = standardName;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    public String getBizTagName() {
        return bizTagName;
    }

    public void setBizTagName(String bizTagName) {
        this.bizTagName = bizTagName;
    }

    public String getSceneTag() {
        return sceneTag;
    }

    public void setSceneTag(String sceneTag) {
        this.sceneTag = sceneTag;
    }

    public String getPublishTime() {
        return publishTime;
    }

    public void setPublishTime(String publishTime) {
        this.publishTime = publishTime;
    }

    public Integer getItemCount() {
        return itemCount;
    }

    public void setItemCount(Integer itemCount) {
        this.itemCount = itemCount;
    }

    public Integer getAllItemCount() {
        return allItemCount;
    }

    public void setAllItemCount(Integer allItemCount) {
        this.allItemCount = allItemCount;
    }

    public Integer getSupplierInstanceCount() {
        return supplierInstanceCount;
    }

    public void setSupplierInstanceCount(Integer supplierInstanceCount) {
        this.supplierInstanceCount = supplierInstanceCount;
    }

    public Integer getModuleCount() {
        return moduleCount;
    }

    public void setModuleCount(Integer moduleCount) {
        this.moduleCount = moduleCount;
    }

    public Integer getCheckItemCount() {
        return checkItemCount;
    }

    public void setCheckItemCount(Integer checkItemCount) {
        this.checkItemCount = checkItemCount;
    }
}
