package cn.ygyg.quality.sleuth.application.model;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;

import java.util.List;
import java.util.Set;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/5/27 4:34 PM
 * @menu
 */
public class PullDataModel {

    private List<SleuthCheckItemStatistics> sleuthCheckItemStatistics;

    private Set<Long> updateItemStatisticsIds;

    private Set<Long> updateCreateTimeStatisticsIds;

    public List<SleuthCheckItemStatistics> getSleuthCheckItemStatistics() {
        return sleuthCheckItemStatistics;
    }

    public void setSleuthCheckItemStatistics(List<SleuthCheckItemStatistics> sleuthCheckItemStatistics) {
        this.sleuthCheckItemStatistics = sleuthCheckItemStatistics;
    }

    public Set<Long> getUpdateItemStatisticsIds() {
        return updateItemStatisticsIds;
    }

    public void setUpdateItemStatisticsIds(Set<Long> updateItemStatisticsIds) {
        this.updateItemStatisticsIds = updateItemStatisticsIds;
    }

    public Set<Long> getUpdateCreateTimeStatisticsIds() {
        return updateCreateTimeStatisticsIds;
    }

    public void setUpdateCreateTimeStatisticsIds(Set<Long> updateCreateTimeStatisticsIds) {
        this.updateCreateTimeStatisticsIds = updateCreateTimeStatisticsIds;
    }

    public PullDataModel(List<SleuthCheckItemStatistics> sleuthCheckItemStatistics, Set<Long> updateItemStatisticsIds, Set<Long> updateCreateTimeStatisticsIds) {
        this.sleuthCheckItemStatistics = sleuthCheckItemStatistics;
        this.updateItemStatisticsIds = updateItemStatisticsIds;
        this.updateCreateTimeStatisticsIds = updateCreateTimeStatisticsIds;
    }

    public PullDataModel() {
    }
}
