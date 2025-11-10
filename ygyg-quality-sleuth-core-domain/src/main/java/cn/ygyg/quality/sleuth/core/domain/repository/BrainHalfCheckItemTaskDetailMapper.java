package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTaskDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * brain_half_check_item_task_detail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/03/14 11:13
 */
public interface BrainHalfCheckItemTaskDetailMapper extends Mapper<BrainHalfCheckItemTaskDetail> {

    List<BrainHalfCheckItemTaskDetail> selectTaskDetail(@Param("taskIds") List<Long> taskIds);

    void deleteLogicBatchTask(@Param("taskIds") List<Long> taskIds);

    List<BrainHalfCheckItemTaskDetail> listByDataUUIds(@Param("list") List<String> dataUuid);
}