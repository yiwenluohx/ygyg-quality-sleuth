package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainHalfCheckItemTaskDetailMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainHalfCheckItemTaskDetailService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * brain_half_check_item_task_detail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/03/14 11:13
 */
@Service("brainHalfCheckItemTaskDetailService")
public class BrainHalfCheckItemTaskDetailServiceImpl extends BaseService<BrainHalfCheckItemTaskDetail,BrainHalfCheckItemTaskDetailMapper> implements BrainHalfCheckItemTaskDetailService {

    @Override
    public List<BrainHalfCheckItemTaskDetail> selectTaskDetail(List<Long> taskIds) {
        return this.getMapper().selectTaskDetail(taskIds);
    }

    @Override
    public void deleteLogicBatchTask(List<Long> deleteTask) {
        this.getMapper().deleteLogicBatchTask(deleteTask);
    }

    @Override
    public List<BrainHalfCheckItemTaskDetail> listByDataUUIds(List<String> dataUuid) {
        return this.getMapper().listByDataUUIds(dataUuid);
    }
}