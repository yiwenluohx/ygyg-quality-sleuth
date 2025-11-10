package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.io.Serializable;

/**
 * 质控项检测
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 14:13
 */
public class CheckItemMonitorBo implements Serializable {
    /**
     * 质控项
     */
    private String itemName;
    /**
     * 不合格数量
     */
    private Long falseNum;
    /**
     * 总数量
     */
    private Long totalNum;
    /**
     * 合格数量
     */
    private Long trueNum;

    /**
     * 日期
     */
    private String statisticsTime;

    public String getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(String statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public Long getFalseNum() {
        return falseNum;
    }

    public void setFalseNum(Long falseNum) {
        this.falseNum = falseNum;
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
}
