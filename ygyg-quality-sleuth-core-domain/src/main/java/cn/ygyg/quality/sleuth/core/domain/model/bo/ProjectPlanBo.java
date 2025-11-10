package cn.ygyg.quality.sleuth.core.domain.model.bo;

/** 创建实例中方案列表
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/4 13:41
 * @menu
 */
public class ProjectPlanBo {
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
    private String categoryNamePath;
    /**
     * 类目名称
     * Code generator automatic generation
     */
    private Integer status;
    private Long enterpriseId;

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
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

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
