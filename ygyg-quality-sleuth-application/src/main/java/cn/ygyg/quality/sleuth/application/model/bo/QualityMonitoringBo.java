package cn.ygyg.quality.sleuth.application.model.bo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/5/16 10:48
 * @menu 质量监控出参
 */
public class QualityMonitoringBo {
    /**
     * 0 误报率 1 漏报率 2 掉线率 3质量问题率--pe管--》 4原材料合格率  5静液压合格率 6 中心仓质检合格率 7质量问题数
     */
    private Integer type;
    /**
     * 在线运行比率/全部pe管
     */
    private String onlineRunningRate;
    /**
     * 全链质控比率/全链质控pe管
     */
    private String FullChain;

    /**
     * 在线-次数
     */
    private Long runningNumber;
    /**
     * 在线-运行总数
     */
    private Long RunningTotal;
    /**
     * 全链-次数
     */
    private Long checkNumber;
    /**
     * 全链-总数
     */
    private Long checkTotal;

    public QualityMonitoringBo(Integer type, String onlineRunningRate, String fullChain, Long runningNumber, Long runningTotal, Long checkNumber, Long checkTotal) {
        this.type = type;
        this.onlineRunningRate = onlineRunningRate;
        FullChain = fullChain;
        this.runningNumber = runningNumber;
        RunningTotal = runningTotal;
        this.checkNumber = checkNumber;
        this.checkTotal = checkTotal;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public String getOnlineRunningRate() {
        return onlineRunningRate;
    }

    public void setOnlineRunningRate(String onlineRunningRate) {
        this.onlineRunningRate = onlineRunningRate;
    }

    public String getFullChain() {
        return FullChain;
    }

    public void setFullChain(String fullChain) {
        FullChain = fullChain;
    }

    public Long getRunningNumber() {
        return runningNumber;
    }

    public void setRunningNumber(Long runningNumber) {
        this.runningNumber = runningNumber;
    }

    public Long getRunningTotal() {
        return RunningTotal;
    }

    public void setRunningTotal(Long runningTotal) {
        RunningTotal = runningTotal;
    }

    public Long getCheckNumber() {
        return checkNumber;
    }

    public void setCheckNumber(Long checkNumber) {
        this.checkNumber = checkNumber;
    }

    public Long getCheckTotal() {
        return checkTotal;
    }

    public void setCheckTotal(Long checkTotal) {
        this.checkTotal = checkTotal;
    }
}
