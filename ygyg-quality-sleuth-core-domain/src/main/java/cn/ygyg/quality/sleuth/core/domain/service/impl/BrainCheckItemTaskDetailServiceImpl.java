package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.ItemDetailStatisticsValues;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyDetailsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemGoodsNameBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RuleNameConfigBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.QueryAbnormalCountCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainCheckItemTaskDetailMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskDetailService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.apache.commons.compress.utils.Lists;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.Date;
import java.util.List;

/**
 * brain_check_item_task_detail
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
@Service("brainCheckItemTaskDetailService")
public class BrainCheckItemTaskDetailServiceImpl extends BaseService<BrainCheckItemTaskDetail, BrainCheckItemTaskDetailMapper> implements BrainCheckItemTaskDetailService {

    @Override
    public List<BrainCheckItemTaskDetail> listByDataUUIds(List<String> dataUuid) {
        return this.getMapper().listByDataUUIds(dataUuid);
    }


    @Override
    public List<BrainCheckItemTaskDetail> listByTaskIds(List<Long> taskIds) {
        if (CollectionUtils.isEmpty(taskIds)) {
            return Lists.newArrayList();
        }
        return this.getMapper().selectByItemTaskIds(taskIds);
    }

    @Override
    public void deleteLogicBatchTask(List<Long> taskIds) {
        this.getMapper().deleteLogicBatchTask(taskIds);
    }

    @Override
    public void deleteLogicBatchTaskByUUId(List<String> uuid) {
        this.getMapper().deleteLogicBatchTaskByUuid(uuid);
    }



    @Override
    public List<BrainCheckItemTaskDetail> findRepairInvalid(Long productionBatchId) {
        return this.getMapper().findRepairInvalid(productionBatchId);
    }

    @Override
    public Page<AnomalyDetailsBo> queryAnomalyDetailsBoList(AnomalyDataBatchCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryAnomalyDataItems(cmd);
    }

    @Override
    public List<ItemDetailStatisticsValues> queryDetailStatistics(Date startTime, Date endTime, Integer goodsFlag) {
       return  this.getMapper().queryDetailStatistics(startTime,endTime,goodsFlag);
    }

    @Override
    public List<RuleNameConfigBo> selectRuleNameConfig(QueryAbnormalCountCmd cmd) {
        return this.getMapper().queryRuleNameConfig(cmd);
    }

    @Override
    public List<CheckItemGoodsNameBo> queryGoodsInfos(QueryAbnormalCountCmd cmd) {
        return this.getMapper().queryItemGoodsInfo(cmd);
    }
}