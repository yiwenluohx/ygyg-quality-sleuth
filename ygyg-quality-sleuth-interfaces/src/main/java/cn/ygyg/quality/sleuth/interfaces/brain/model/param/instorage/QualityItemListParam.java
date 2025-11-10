package cn.ygyg.quality.sleuth.interfaces.brain.model.param.instorage;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 质检质控项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/19 14:22
 */
public class QualityItemListParam implements Serializable {


    /**
     * 开始时间
     */
    @NotNull(message = "开始时间必传")
    protected String startDate;
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间必传")
    protected String endDate;
    /**
     * 类目唯一编码集合
     */
    @NotNull(message = "类目必传")
    protected List<String> categoryUniqueCodes;
    /**
     * 企业id
     */
    @NotNull(message = "企业id必传")
    protected Long enterpriseId;

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public List<String> getCategoryUniqueCodes() {
        return categoryUniqueCodes;
    }

    public void setCategoryUniqueCodes(List<String> categoryUniqueCodes) {
        this.categoryUniqueCodes = categoryUniqueCodes;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }
}
