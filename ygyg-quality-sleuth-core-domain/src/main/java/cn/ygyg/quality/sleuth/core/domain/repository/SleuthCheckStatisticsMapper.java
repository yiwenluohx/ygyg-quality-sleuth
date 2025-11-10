package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BatchCheckedCountBo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_statistics
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/05/31 15:46
 */
public interface SleuthCheckStatisticsMapper extends Mapper<SleuthCheckStatistics> {
    //质量监督 查完检数
    Long queryCheckedItemCount(@Param("enterpriseId") Long enterpriseId, @Param("categoryUniqueCode") List<String> categoryUniqueCode);


    /**
     * 批次完检统计
     * @param categoryUniqueCodes
     * @param batchNos
     * @param enterpriseId
     * @return
     */
    List<BatchCheckedCountBo> queryBatchCheckedCount(@Param("categoryUniqueCodes") List<String> categoryUniqueCodes,
                                                     @Param("batchNos") List<String> batchNos, @Param("entIds") List<Long> entIds,@Param("projectIds") List<Long> projectIds);


    /**
     * 根据企业删除
     * @param enterpriseId
     */
    void deleteByEnterpriseId(@Param("entId") Long enterpriseId);


    /**
     * 根据id删除
     * @param ids
     */
    void deleteByStatisticsIds(@Param("ids") List<Long> ids);

}