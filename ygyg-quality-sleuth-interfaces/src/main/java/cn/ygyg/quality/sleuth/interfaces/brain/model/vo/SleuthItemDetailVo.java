package cn.ygyg.quality.sleuth.interfaces.brain.model.vo;

import java.io.Serializable;

/**
 * 检测项详情
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/6/11 15:25
 */
public class SleuthItemDetailVo implements Serializable {
    /**
     * 项名称
     */
    private String itemName;
    /**
     * 合格数
     */
    private Integer trueNum;
    /**
     * 检测数
     */
    private Integer totalNum;
    /**
     * 合格率
     */
    private String rate;
    /**
     * 类型 0:单品，1：批次
     */
    private Integer scopeType;

    /**
     * 是否合格 1：合格，2：不合格,3:为检测
     */
    private Integer status;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Integer getTrueNum() {
        return trueNum;
    }

    public void setTrueNum(Integer trueNum) {
        this.trueNum = trueNum;
    }

    public Integer getTotalNum() {
        return totalNum;
    }

    public void setTotalNum(Integer totalNum) {
        this.totalNum = totalNum;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public Integer getScopeType() {
        return scopeType;
    }

    public void setScopeType(Integer scopeType) {
        this.scopeType = scopeType;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
