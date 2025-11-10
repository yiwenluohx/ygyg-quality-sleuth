package cn.ygyg.quality.sleuth.interfaces.brain.model.param;


import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 指标项 质控异常统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 10:11
 */
public class IndexItemCountParam implements Serializable {

    /**
     * 异常处理状态
     */
    private Integer status;

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间必填")
    private String startDate;
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间必填")
    private String endDate;
    /**
     * 质控项名称集合
     */
    @NotNull(message = "质控项必填")
    private List<String> itemNameList;
    /**
     * 类目唯一编码集合
     */
    @NotNull(message = "类目必填")
    private List<String> categoryUniqueCodes;
    /**
     * 企业id
     */
    @NotNull(message = "企业id必填")
    private Long enterpriseId;

    
    public Integer getStatus() {
        return status;
    }

    
    public void setStatus(Integer status) {
        this.status = status;
    }

    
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

    
    public List<String> getItemNameList() {
        return itemNameList;
    }

    
    public void setItemNameList(List<String> itemNameList) {
        this.itemNameList = itemNameList;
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
