package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 批次完检统计
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/7 17:33
 */
public class BatchCheckedCountBo implements Serializable {

    private String batchNo;

    private String categoryUniqueCode;

    private Integer num;

    private Long projectId;

    private Long enterpriseId;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getCategoryUniqueCode() {
        return categoryUniqueCode;
    }

    public void setCategoryUniqueCode(String categoryUniqueCode) {
        this.categoryUniqueCode = categoryUniqueCode;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }
}
