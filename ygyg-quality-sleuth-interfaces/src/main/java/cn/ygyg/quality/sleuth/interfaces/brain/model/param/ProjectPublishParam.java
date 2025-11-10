package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import cn.ygyg.quality.sleuth.application.model.cmd.ProjectIotNodeCmd;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;

/**
 * 实例发布入参
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/4 12:32
 * @menu 实例发布入参
 */
public class ProjectPublishParam extends ProjectIotSaveParam implements Serializable {

    /**
     * 已勾选的settingId
     */
    private List<Long> selectedProjectNodeSettingIds;

    public List<Long> getSelectedProjectNodeSettingIds() {
        return selectedProjectNodeSettingIds;
    }

    public void setSelectedProjectNodeSettingIds(List<Long> selectedProjectNodeSettingIds) {
        this.selectedProjectNodeSettingIds = selectedProjectNodeSettingIds;
    }
}
