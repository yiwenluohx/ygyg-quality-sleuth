package cn.ygyg.quality.sleuth.core.domain.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 19:05
 * @menu
 */
public class DeployCountBo {
    /**
     * 实例id
     */
    private Long projectId;
    /**
     * 已部署生产批次量
     */
    private Integer deployCount;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Integer getDeployCount() {
        return deployCount;
    }

    public void setDeployCount(Integer deployCount) {
        this.deployCount = deployCount;
    }
}
