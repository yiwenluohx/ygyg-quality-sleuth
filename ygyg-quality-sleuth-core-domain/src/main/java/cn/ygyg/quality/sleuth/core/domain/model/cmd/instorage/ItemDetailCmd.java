package cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage;

import cn.quality.framework.core.pager.PagerModel;

import java.util.List;

/**
 * 质控异常明细入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/17 11:37
 */
public class ItemDetailCmd extends PagerModel {
    /**
     * 开始时间
     */
    protected String startDate;
    /**
     * 结束时间
     */
    protected String endDate;
    /**
     * 类目唯一编码集合
     */
    protected List<String> categoryUniqueCodes;

    /**
     * 企业id
     */
    protected Long enterpriseId;

    /**
     * 质控项名称
     */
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
