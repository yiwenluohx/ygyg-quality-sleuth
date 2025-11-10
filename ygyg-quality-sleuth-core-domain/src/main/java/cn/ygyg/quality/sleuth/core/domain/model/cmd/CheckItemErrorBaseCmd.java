package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 异常指标项检测基准类
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 14:01
 */
public class CheckItemErrorBaseCmd implements Serializable {

    /**
     * 开始时间
     */
    protected String startDate;
    /**
     * 结束时间
     */
    protected String endDate;
    /**
     * 质控项名称集合
     */
    protected List<String> itemNameList;
    /**
     * 类目唯一编码集合
     */
    protected List<String> categoryUniqueCodes;
    /**
     * 企业id
     */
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
