package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BatchCheckedCountBo;

import java.util.List;

/**
 * sleuth_check_statistics
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/05/31 15:46
 */
public interface SleuthCheckStatisticsService extends IBaseService<SleuthCheckStatistics> {



    /**
     * 质量监督-质控完检数量
     * @param enterpriseId
     * @param categoryUniqueCode
     * @return
     */
    Long queryCheckedCount(Long enterpriseId, List<String> categoryUniqueCode);

    /**
     * 批次完检统计
     * @param batchNos
     * @param categoryUniqueCodes
     * @param enterpriseIds
     * @return
     */
    List<BatchCheckedCountBo> queryBatchCheckedCount(List<String> batchNos, List<String> categoryUniqueCodes, List<Long> enterpriseIds,List<Long> projectIds);

    /**
     * 删除统计的数据
     * @param enterpriseId
     */
    void deleteStatisticsData(Long enterpriseId);

    /**
     * 根据id删除
     * @param idList
     */
    void deleteByStatisticsIds(List<Long> idList);
}