package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BatchCheckedCountBo;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckStatisticsMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckStatisticsService;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * sleuth_check_statistics
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/05/31 15:46
 */
@Service("sleuthCheckStatisticsService")
public class SleuthCheckStatisticsServiceImpl extends BaseService<SleuthCheckStatistics,SleuthCheckStatisticsMapper> implements SleuthCheckStatisticsService {



    @Override
    public Long queryCheckedCount(Long enterpriseId, List<String> categoryUniqueCode) {
        return this.getMapper().queryCheckedItemCount(enterpriseId,categoryUniqueCode);
    }


    @Override
    public List<BatchCheckedCountBo> queryBatchCheckedCount(List<String> batchNos,List<String> categoryUniqueCodes,List<Long> enterpriseIds,List<Long> projectIds){
        if(CollectionUtils.isEmpty(batchNos) || CollectionUtils.isEmpty(categoryUniqueCodes)||CollectionUtils.isEmpty(enterpriseIds)||CollectionUtils.isEmpty(projectIds)){
            return Lists.newArrayList();
        }
        return this.getMapper().queryBatchCheckedCount(categoryUniqueCodes,batchNos,enterpriseIds,projectIds);
    }

    @Override
    public void deleteStatisticsData(Long enterpriseId){
        this.getMapper().deleteByEnterpriseId(enterpriseId);
    }


    @Override
    public void deleteByStatisticsIds(List<Long> idList){
        if(CollectionUtils.isEmpty(idList)){
            return;
        }
        this.getMapper().deleteByStatisticsIds(idList);
    }
}