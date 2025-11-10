package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.bo.IotQualityMessageStatisticalBo;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/7/20 15:55
 * @menu
 */
public interface PreprocessingAppService {
    /**
     * 大数据预处理统计
     * @return
     */
    IotQualityMessageStatisticalBo statisticsQuery();
}
