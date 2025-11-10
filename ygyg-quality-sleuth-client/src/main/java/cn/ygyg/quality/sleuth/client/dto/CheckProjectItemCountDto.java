package cn.ygyg.quality.sleuth.client.dto;

import java.io.Serializable;

/**
 * 实例质控项统计
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/12/14 21:13
 * @menu 实例质控项统计
 */
public class CheckProjectItemCountDto implements Serializable {
    /**
     * 实例ID
     */
    private Long projectId;
    /**
     * 质控项数量
     */
    private Long itemCount;

    public CheckProjectItemCountDto(Long projectId, Long itemCount) {
        this.projectId = projectId;
        this.itemCount = itemCount;
    }

    public CheckProjectItemCountDto() {
    }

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
     * Gets the value of itemCount. *
     *
     * @return the value of itemCount
     */
    public Long getItemCount() {
        return itemCount;
    }

    /**
     * Sets the itemCount.
     *
     * <p>You can use getItemCount() to get the value of itemCount</p>
     *
     * @param itemCount itemCount
     */
    public void setItemCount(Long itemCount) {
        this.itemCount = itemCount;
    }
}
