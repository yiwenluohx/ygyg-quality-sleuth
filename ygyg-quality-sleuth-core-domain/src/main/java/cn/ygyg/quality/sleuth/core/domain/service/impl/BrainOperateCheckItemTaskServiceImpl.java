package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AbnormalGoodsCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemIndexDistributionBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.OperationSearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainOperateCheckItemTaskMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * brain_operate_check_item_task
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
@Service("brainOperateCheckItemTaskService")
public class BrainOperateCheckItemTaskServiceImpl extends BaseService<BrainOperateCheckItemTask,BrainOperateCheckItemTaskMapper> implements BrainOperateCheckItemTaskService {

    @Override
    public Page<OperationSearchResultBo> operationSearch(OperationFirstCmd operationFirstCmd) {
        PageHelper.startPage(operationFirstCmd.getPageNum(), operationFirstCmd.getPageSize());
        return this.getMapper().operationSearch(operationFirstCmd);
    }

    @Override
    public List<BrainOperateCheckItemTask> projectItemQuery(ProjectItemCmd projectItemCmd) {
        return this.getMapper().projectItemQuery(projectItemCmd);
    }

    @Override
    public Page<BrainOperateCheckItemTask> queryTaskList(ProjectItemCmd projectItemCmd) {
        PageHelper.startPage(projectItemCmd.getPageNum(), projectItemCmd.getPageSize());
        return this.getMapper().queryTaskList(projectItemCmd);
    }

    @Override
    public List<BrainOperateCheckItemTask> queryItemTaskByBatchNo(Long enterpriseId, String ennCode, String categoryUniqueCode) {
        return this.getMapper().queryItemTaskByBatchNo(enterpriseId,ennCode,categoryUniqueCode);
    }

    @Override
    public Page<BrainOperateCheckItemTask> queryTaskDetailList(ProjectItemCmd projectItemCmd) {
        PageHelper.startPage(projectItemCmd.getPageNum(),projectItemCmd.getPageSize());
        return this.getMapper().queryTaskDetailList(projectItemCmd);
    }

    @Override
    public List<BrainOperateCheckItemTaskDetail> queryItemDetail(List<Long> taskIds) {
        return this.getMapper().queryOperateDetailsByIdList(taskIds);
    }

    @Override
    public Long queryGoodsCount(QualityIndexQueryCmd peGoodsCmd) {
        return this.getMapper().queryGoodsCount(peGoodsCmd);
    }

    @Override
    public List<AbnormalGoodsCountBo> batchGoodsAnomalyCount(QualityIndexQueryCmd peGoodsCmd) {
        return this.getMapper().batchGoodsAnomalyCount(peGoodsCmd);
    }

    @Override
    public Integer updateTaskByDisposeInfoId(Integer disposeResultType, Integer disposeResult, Long disposeInfoId) {
        return this.getMapper().updateDisposeResultByDisposeInfoIdInteger(disposeResultType,disposeResult,disposeInfoId);
    }

    @Override
    public Integer updateTaskInfo(UpdateStatisticsDisposeCmd updateStatisticsDisposeCmd) {
        return this.getMapper().updateTaskInfo(updateStatisticsDisposeCmd);
    }

    @Override
    public List<SleuthCheckItemStatisticsBo> queryStatistics(Date startTime, Date endTime) {
        return this.getMapper().queryStatistics(startTime, endTime);
    }
    @Override
    public List<ItemIndexDistributionBo> queryDistributionBo(ItemIndexDistributionCmd cmd) {
        return this.getMapper().selectItemIndexDistributionBos(cmd);
    }
}