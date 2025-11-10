package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/16 14:58
 * @menu 监控待处理预警入参
 */
public class CheckWarnParam implements Serializable {

    /**
     * 实例id
     */
    @NotNull(message = "实例id不能为空")
    private Long projectId;
    /**
     * 批次ID集合
     */
    private List<Long> batchIdList;

    /**
     * Gets the value of projectId
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId
     * <p>You can use getProjectId() to get the value of projectId</p>
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of batchIdList
     *
     * @return the value of batchIdList
     */
    public List<Long> getBatchIdList() {
        return batchIdList;
    }

    /**
     * Sets the batchIdList
     * <p>You can use getBatchIdList() to get the value of batchIdList</p>
     *
     * @param batchIdList batchIdList
     */
    public void setBatchIdList(List<Long> batchIdList) {
        this.batchIdList = batchIdList;
    }
}
