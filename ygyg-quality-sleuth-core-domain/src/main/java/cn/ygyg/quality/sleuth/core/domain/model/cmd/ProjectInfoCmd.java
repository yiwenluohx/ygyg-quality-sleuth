package cn.ygyg.quality.sleuth.core.domain.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/30 17:26
 */
public class ProjectInfoCmd implements Serializable {

    private List<Long> enterpriseIds;

    private Long planId;

    private String categoryUniqueCode;

    private List<Integer> stateLists;

    public List<Long> getEnterpriseIds() {
        return enterpriseIds;
    }

    public void setEnterpriseIds(List<Long> enterpriseIds) {
        this.enterpriseIds = enterpriseIds;
    }

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public List<Integer> getStateLists() {
        return stateLists;
    }

    public void setStateLists(List<Integer> stateLists) {
        this.stateLists = stateLists;
    }
}
