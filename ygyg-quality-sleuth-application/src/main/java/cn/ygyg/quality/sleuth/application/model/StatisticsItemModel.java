package cn.ygyg.quality.sleuth.application.model;

import java.io.Serializable;

/**
 * 单品统计 扩展信息结构
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/1 14:34
 */
public class StatisticsItemModel implements Serializable {

    /**
     * 质检项名称
     */
    private String itemName;
    /**
     * taskId
     */
    private Long itemTaskId;
    /**
     * 检测结果
     */
    private Integer status;
    /**
     *
     */
    private Integer scopeType;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getItemTaskId() {
        return itemTaskId;
    }

    public void setItemTaskId(Long itemTaskId) {
        this.itemTaskId = itemTaskId;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }
}
