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
public class ProjectIotSaveCmd implements Serializable {

    /**
     * 实例ID
     */
    private Long projectId;



    /**
     * 物联设备树
     */
    private List<ProjectIotNodeCmd> iotNodes;

    /**
     * Gets the value of projectId. *
     *
     * @return the value of projectId
     */
    public Long getProjectId() {
        return projectId;
    }

    /**
     * Sets the projectId.
     *
     * <p>You can use getProjectId() to get the value of projectId</p>
     *
     * @param projectId projectId
     */
    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    /**
     * Gets the value of iotNodes. *
     *
     * @return the value of iotNodes
     */
    public List<ProjectIotNodeCmd> getIotNodes() {
        return iotNodes;
    }

    /**
     * Sets the iotNodes.
     *
     * <p>You can use getIotNodes() to get the value of iotNodes</p>
     *
     * @param iotNodes iotNodes
     */
    public void setIotNodes(List<ProjectIotNodeCmd> iotNodes) {
        this.iotNodes = iotNodes;
    }
}
