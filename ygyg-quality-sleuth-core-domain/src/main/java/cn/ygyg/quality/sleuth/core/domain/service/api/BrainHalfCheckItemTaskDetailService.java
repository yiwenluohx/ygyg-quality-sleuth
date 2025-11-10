package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTaskDetail;

import java.util.List;

/**
 * brain_half_check_item_task_detail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/03/14 11:13
 */
public interface BrainHalfCheckItemTaskDetailService extends IBaseService<BrainHalfCheckItemTaskDetail> {
    /**
     * 根据任务ids查询任务详情
     * @param taskIds
     * @return
     */
    List<BrainHalfCheckItemTaskDetail> selectTaskDetail(List<Long> taskIds);

    void deleteLogicBatchTask(List<Long> deleteTask);

    List<BrainHalfCheckItemTaskDetail> listByDataUUIds(List<String> collect);
}