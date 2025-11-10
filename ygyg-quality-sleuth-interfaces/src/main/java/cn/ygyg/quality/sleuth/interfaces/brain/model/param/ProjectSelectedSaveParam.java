package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.ygyg.quality.sleuth.application.model.cmd.ProjectIotNodeCmd;

import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 实例物联设备的保存
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/4 12:32
 * @menu 实例物联设备的保存
 */
public class ProjectSelectedSaveParam implements Serializable {

    /**
     * 实例ID
     */
    @NotNull(message = "实例ID为空")
    private Long projectId;
    /**
     * 已勾选的settingId
     */
    private List<Long> selectedProjectNodeSettingIds;


    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public List<Long> getSelectedProjectNodeSettingIds() {
        return selectedProjectNodeSettingIds;
    }

    public void setSelectedProjectNodeSettingIds(List<Long> selectedProjectNodeSettingIds) {
        this.selectedProjectNodeSettingIds = selectedProjectNodeSettingIds;
    }
}
