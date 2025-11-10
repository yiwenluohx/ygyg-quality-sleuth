package cn.ygyg.quality.sleuth.interfaces.model.param;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 15:51
 * @menu
 */
public class ItemInfoParam {
    /**
     * 项code
     */
    private String itemUniqueCode;
    /**
     * 实例id (实例查看标准传参)
     */
    private Long projectId;
    /**
     * 节点id(实例查看标准传参)
     */
    private Long projectNodeSettingId;

    public String getItemUniqueCode() {
        return itemUniqueCode;
    }

    public void setItemUniqueCode(String itemUniqueCode) {
        this.itemUniqueCode = itemUniqueCode;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public Long getProjectNodeSettingId() {
        return projectNodeSettingId;
    }

    public void setProjectNodeSettingId(Long projectNodeSettingId) {
        this.projectNodeSettingId = projectNodeSettingId;
    }
}
