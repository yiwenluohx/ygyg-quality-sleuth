package cn.ygyg.quality.sleuth.application.model.bo;


/** 创建实例中方案列表
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/4 13:41
 * @menu
 */
public class ProjectPlanSearchBo {
    /**
     * 方案主键
     * Code generator automatic generation
     */
    private Long planId;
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
     * 供应商实例数
     */
    private Integer supplierCount;
    /**
     * 唯一类目编码
     * Code generator automatic generation
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private String categoryName;
    /**
     * 状态 0未创建，1已创建
     * Code generator automatic generation
     */
    private Integer status;

    public Integer getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(Integer dataVersion) {
        this.dataVersion = dataVersion;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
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

    public Integer getSupplierCount() {
        return supplierCount;
    }

    public void setSupplierCount(Integer supplierCount) {
        this.supplierCount = supplierCount;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
