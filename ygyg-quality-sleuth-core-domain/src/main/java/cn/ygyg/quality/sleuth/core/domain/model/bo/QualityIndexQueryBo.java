package cn.ygyg.quality.sleuth.core.domain.model.bo;

import java.util.Date;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/17 10:17
 * @menu
 */
public class QualityIndexQueryBo {

    /**
     * 类型 0误报率 1 漏报率 2 掉线率 3其他质量控制 4原料合格率 5静液压合格率
     */
    private Integer type;
    /**
     * 质控项集合
     */
    List<String> itemNameList;
    /**
     * 比率
     */
    private String rate;
    /**
     * 次数
     */
    private Long frequency;
    /**
     * 运行总数
     */
    private Long runningTotal;
    /**
     * 待处理质控异常
     */
    private Long pendingNumber;
    /**
     * 全部质控异常
     */
    private Long allNumber;
    private Long enterpriseId;
    /**
     * 统计时间
     * @return
     */
    private Date statisticsTime;

    public Date getStatisticsTime() {
        return statisticsTime;
    }

    public void setStatisticsTime(Date statisticsTime) {
        this.statisticsTime = statisticsTime;
    }

    public Long getEnterpriseId() {
        return enterpriseId;
    }

    public void setEnterpriseId(Long enterpriseId) {
        this.enterpriseId = enterpriseId;
    }

    public List<String> getItemNameList() {
        return itemNameList;
    }

    public void setItemNameList(List<String> itemNameList) {
        this.itemNameList = itemNameList;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getRate() {
        return rate;
    }

    public void setRate(String rate) {
        this.rate = rate;
    }

    public Long getFrequency() {
        return frequency;
    }

    public void setFrequency(Long frequency) {
        this.frequency = frequency;
    }

    public Long getRunningTotal() {
        return runningTotal;
    }

    public void setRunningTotal(Long runningTotal) {
        this.runningTotal = runningTotal;
    }

    public Long getPendingNumber() {
        return pendingNumber;
    }

    public void setPendingNumber(Long pendingNumber) {
        this.pendingNumber = pendingNumber;
    }

    public Long getAllNumber() {
        return allNumber;
    }

    public void setAllNumber(Long allNumber) {
        this.allNumber = allNumber;
    }
}
