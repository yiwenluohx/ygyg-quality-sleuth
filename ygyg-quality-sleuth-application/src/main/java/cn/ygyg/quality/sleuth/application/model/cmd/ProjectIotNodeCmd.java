package cn.ygyg.quality.sleuth.application.model.cmd;

import java.io.Serializable;
import java.util.List;

/**
 * 实例物联设备的cmd
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/4 12:32
 * @menu 实例物联设备的cmd
 */
public class ProjectIotNodeCmd implements Serializable {

    /**
     * 实例物联网节点ID
     */
    private Long iotNodeId;
    /**
     * 节点等级 0场景 1设备 2质检项
     */
    private Integer iotNodeLevel;
    /**
     * 业务主键ID,level1是设备ID,level2实测值Code
     */
    private String bizCode;
    /**
     * 业务描述,level1是设备,level2实测值
     */
    private String bizName;
    /**
     * 下级节点
     */
    private List<ProjectIotNodeCmd> children;

    /**
     * Gets the value of iotNodeId. *
     *
     * @return the value of iotNodeId
     */
    public Long getIotNodeId() {
        return iotNodeId;
    }

    /**
     * Sets the iotNodeId.
     *
     * <p>You can use getIotNodeId() to get the value of iotNodeId</p>
     *
     * @param iotNodeId iotNodeId
     */
    public void setIotNodeId(Long iotNodeId) {
        this.iotNodeId = iotNodeId;
    }

    /**
     * Gets the value of iotNodeLevel. *
     *
     * @return the value of iotNodeLevel
     */
    public Integer getIotNodeLevel() {
        return iotNodeLevel;
    }

    /**
     * Sets the iotNodeLevel.
     *
     * <p>You can use getIotNodeLevel() to get the value of iotNodeLevel</p>
     *
     * @param iotNodeLevel iotNodeLevel
     */
    public void setIotNodeLevel(Integer iotNodeLevel) {
        this.iotNodeLevel = iotNodeLevel;
    }
    /**
     * Gets the value of bizCode. *
     *
     * @return the value of bizCode
     */
    public String getBizCode() {
        return bizCode;
    }

    /**
     * Sets the bizCode.
     *
     * <p>You can use getBizCode() to get the value of bizCode</p>
     *
     * @param bizCode bizCode
     */
    public void setBizCode(String bizCode) {
        this.bizCode = bizCode;
    }

    /**
     * Gets the value of bizName. *
     *
     * @return the value of bizName
     */
    public String getBizName() {
        return bizName;
    }

    /**
     * Sets the bizName.
     *
     * <p>You can use getBizName() to get the value of bizName</p>
     *
     * @param bizName bizName
     */
    public void setBizName(String bizName) {
        this.bizName = bizName;
    }

    /**
     * Gets the value of children. *
     *
     * @return the value of children
     */
    public List<ProjectIotNodeCmd> getChildren() {
        return children;
    }

    /**
     * Sets the children.
     *
     * <p>You can use getChildren() to get the value of children</p>
     *
     * @param children children
     */
    public void setChildren(List<ProjectIotNodeCmd> children) {
        this.children = children;
    }
}
