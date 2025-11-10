package cn.ygyg.quality.sleuth.interfaces.brain.model.param;

import java.io.Serializable;

/**
 * 更新分析记录
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/7/26 10:46
 * @menu 更新分析记录
 */
public class UpdateAnalysisRecordInfoParam implements Serializable {
    /**
     * 主键
     */
    private Long goodsItemDeviateStatisticsId;
    /**
     * 分析原因：0：质控偏差问题，1：非指控偏差问题，2：暂无法确认
     */
    private Integer analysisCause;
    /**
     * 分析原因概述
     */
    private String analysisRecord;

    public Long getGoodsItemDeviateStatisticsId() {
        return goodsItemDeviateStatisticsId;
    }

    public void setGoodsItemDeviateStatisticsId(Long goodsItemDeviateStatisticsId) {
        this.goodsItemDeviateStatisticsId = goodsItemDeviateStatisticsId;
    }

    public Integer getAnalysisCause() {
        return analysisCause;
    }

    public void setAnalysisCause(Integer analysisCause) {
        this.analysisCause = analysisCause;
    }

    public String getAnalysisRecord() {
        return analysisRecord;
    }

    public void setAnalysisRecord(String analysisRecord) {
        this.analysisRecord = analysisRecord;
    }
}
