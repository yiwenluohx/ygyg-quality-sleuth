package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemErrorPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.QueryAbnormalCountCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainOperateCheckItemTaskDetailMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskDetailService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * brain_operate_check_item_task_detail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
@Service("brainOperateCheckItemTaskDetailService")
public class BrainOperateCheckItemTaskDetailServiceImpl extends BaseService<BrainOperateCheckItemTaskDetail,BrainOperateCheckItemTaskDetailMapper> implements BrainOperateCheckItemTaskDetailService {




    @Override
    public Page<OperationItemDetailBo> selectItemDetail(ItemErrorPageCmd baseCmd) {
        PageHelper.startPage(baseCmd.getPageNum(), baseCmd.getPageSize());
        return this.getMapper().selectErrorItemDetail(baseCmd);
    }

    @Override
    public List<BrainOperateCheckItemTaskDetail> queryItemDetail(List<Long> taskIds) {
        return this.getMapper().queryItemDetail(taskIds);
    }

    @Override
    public Page<AnomalyDetailsBo> queryAnomalyDetailsBoList(AnomalyDataBatchCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryAnomalyDetailsBoList(cmd);
    }


    @Override
    public List<ExceptionSurveyBo> queryGoodsAnomalyCount(QueryAbnormalCountCmd cmd) {
        return this.getMapper().queryExceptionGoodsCount(cmd);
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