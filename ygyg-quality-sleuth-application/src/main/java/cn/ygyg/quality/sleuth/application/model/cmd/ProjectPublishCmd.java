package cn.ygyg.quality.sleuth.application.model.cmd;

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
public class ProjectPublishCmd extends ProjectIotSaveCmd implements Serializable {

    /**
     * 已勾选的settingId
     */
    private List<Long> selectedProjectNodeSettingIds;

    /**
     * 0 平台运营 1供应商
     * @return
     */
    private Integer source;

    public Integer getSource() {
        return source;
    }

    public void setSource(Integer source) {
        this.source = source;
    }

    public List<Long> getSelectedProjectNodeSettingIds() {
        return selectedProjectNodeSettingIds;
    }

    public void setSelectedProjectNodeSettingIds(List<Long> selectedProjectNodeSettingIds) {
        this.selectedProjectNodeSettingIds = selectedProjectNodeSettingIds;
    }
}
