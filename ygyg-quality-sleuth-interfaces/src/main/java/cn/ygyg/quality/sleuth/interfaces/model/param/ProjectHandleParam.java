package cn.ygyg.quality.sleuth.interfaces.model.param;

import cn.ygyg.quality.sleuth.application.model.ProjectInfoModel;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/3/28 14:45
 */
public class ProjectHandleParam implements Serializable {
    /**
     * 实例信息
     */
    private List<ProjectInfoModel> projectInfos;
    /**
     * 方案id
     */
    private Long planId;

    public Long getPlanId() {
        return planId;
    }

    public void setPlanId(Long planId) {
        this.planId = planId;
    }

    public List<ProjectInfoModel> getProjectInfos() {
        return projectInfos;
    }

    public void setProjectInfos(List<ProjectInfoModel> projectInfos) {
        this.projectInfos = projectInfos;
    }
}
