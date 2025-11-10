package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.ygyg.quality.sleuth.application.model.ProjectItemConfigModel;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.SampleNumRule;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/4 10:36
 */
public class ProjectNodeConfigParam implements Serializable {
    /**
     * 实例节点id
     */
    @NotNull(message = "实例节点必传")
    private Long projectNodeSettingId;


    private List<ProjectItemConfigModel> ruleList;


    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }

    public List<ProjectItemConfigModel> getRuleList() {
        return ruleList;
    }

    public void setRuleList(List<ProjectItemConfigModel> ruleList) {
        this.ruleList = ruleList;
    }
}
