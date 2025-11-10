package cn.ygyg.quality.sleuth.interfaces.brain.model.param.instorage;


import cn.quality.framework.core.pager.PagerModel;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 入库质控异常明细
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/17 14:17
 */
public class ItemDetailParam extends PagerModel implements Serializable {

    /**
     * 开始时间
     */
    @NotNull(message = "开始时间必传")
    private String startDate;
    /**
     * 结束时间
     */
    @NotNull(message = "结束时间必传")
    private String endDate;
    /**
     * 类目唯一编码集合
     */
    @NotNull(message = "类目必传")
    private List<String> categoryUniqueCodes;

    /**
     * 企业id
     */
    @NotNull(message = "企业id必传")
    private Long enterpriseId;

    /**
     * 质控项名称
     */
    @NotNull(message = "质检项名称必传")
    private List<String> itemNameList;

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

    public List<String> getItemNameList() {
        return itemNameList;
    }

    public void setItemNameList(List<String> itemNameList) {
        this.itemNameList = itemNameList;
    }
}
