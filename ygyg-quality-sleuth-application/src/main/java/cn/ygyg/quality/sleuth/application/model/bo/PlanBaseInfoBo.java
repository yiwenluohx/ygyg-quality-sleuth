package cn.ygyg.quality.sleuth.application.model.bo;

import java.io.Serializable;

/**
 * 方案基本信息
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/30 15:05
 */
public class PlanBaseInfoBo implements Serializable {
    /**
     * 方案id
     */
    private Long planId;
    /**
     * 方案编码
     */
    private String planUniqueCode;
    /**
     * 方案名称
     */
    private String planName;
    /**
     * 类目唯一编码
     */
    private String categoryUniqueCode;
    /**
     * 类目名称
     */
    private String categoryName;
    /**
     * 类目名称路径
     */
    private String categoryNamePath;

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getPlanUniqueCode() {
        return planUniqueCode;
    }

    public void setPlanUniqueCode(String planUniqueCode) {
        this.planUniqueCode = planUniqueCode;
    }

    public String getPlanName() {
        return planName;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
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

    public String getCategoryNamePath() {
        return categoryNamePath;
    }

    public void setCategoryNamePath(String categoryNamePath) {
        this.categoryNamePath = categoryNamePath;
    }
}
