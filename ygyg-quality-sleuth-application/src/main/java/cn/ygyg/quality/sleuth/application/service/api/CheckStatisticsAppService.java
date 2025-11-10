package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.CheckStatisticsDto;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CheckStatisticsAppService {


    /**
     * 处理单品统计
     *
     * @param checkStatisticsDto
     */
    void handleCheckStatistics(CheckStatisticsDto checkStatisticsDto);

    /**
     * 处理单品的统计数据（历史存量）
     * @param startId
     * @param entId
     */
    void handleSingleData(Long startId,Long entId,Long endId);

    /**
     * 批量处理
     */
    void handleBatchTask(List<BrainCheckItemTask> taskList);

    /**
     * 移除缓存的实例统计数据
     */
    void clearProjectCacheData();

    /**
     * 删除企业统计的数据
     * @param enterpriseId
     */
    void removeStatistics(Long enterpriseId);
}
