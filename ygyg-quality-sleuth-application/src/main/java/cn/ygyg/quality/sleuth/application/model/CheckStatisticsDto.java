package cn.ygyg.quality.sleuth.application.model;

import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;

import java.io.Serializable;
import java.util.List;

/**
 * 单品统计入参
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/31 16:11
 */
public class CheckStatisticsDto implements Serializable {
    /**
     * taskList （同一个ennCode的）
     */
    private List<BrainCheckItemTask> taskList;
    /**
     * 企业id
     */
    private Long enterpriseId;
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 类目
     */
    private String categoryUniqueCode;



    public List<BrainCheckItemTask> getTaskList() {
        return taskList;
    }

    public void setTaskList(List<BrainCheckItemTask> taskList) {
        this.taskList = taskList;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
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

}
