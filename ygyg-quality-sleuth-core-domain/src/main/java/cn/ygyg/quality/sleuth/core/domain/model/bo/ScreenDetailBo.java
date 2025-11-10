package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 大屏展示详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/11 16:11
 */
public class ScreenDetailBo implements Serializable {

    private String itemName;

    private Long totalNum;

    private Long trueNum;

    private Long handleTrueNum;

    private Integer nodeScope;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Long totalNum) {
        this.totalNum = totalNum;
    }

    public Long getTrueNum() {
        return trueNum;
    }

    public void setTrueNum(Long trueNum) {
        this.trueNum = trueNum;
    }

    public Long getHandleTrueNum() {
        return handleTrueNum;
    }

    public void setHandleTrueNum(Long handleTrueNum) {
        this.handleTrueNum = handleTrueNum;
    }

    public Integer getNodeScope() {
        return nodeScope;
    }

    public void setNodeScope(Integer nodeScope) {
        this.nodeScope = nodeScope;
    }
}
