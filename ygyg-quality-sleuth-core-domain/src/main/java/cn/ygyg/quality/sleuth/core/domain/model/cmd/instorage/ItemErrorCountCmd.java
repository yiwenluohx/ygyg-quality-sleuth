package cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage;

import java.io.Serializable;
import java.util.List;

/**
 * 入库统计基本 参数
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 19:59
 */
public class ItemErrorCountCmd implements Serializable {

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
