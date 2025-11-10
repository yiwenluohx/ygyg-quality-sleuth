package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemErrorPageCmd;
import com.github.pagehelper.Page;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.QueryAbnormalCountCmd;

import java.util.List;

/**
 * brain_operate_check_item_task_detail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
public interface BrainOperateCheckItemTaskDetailService extends IBaseService<BrainOperateCheckItemTaskDetail> {
    /**
     * 根据任务ids查询详情
     * @param taskIds
     * @return
     */
    List<BrainOperateCheckItemTaskDetail> queryItemDetail(List<Long> taskIds);

    /**
     * 运营异常明细
     * @param baseCmd
     * @return
     */
    Page<OperationItemDetailBo> selectItemDetail(ItemErrorPageCmd baseCmd);
    /**
     * 数据明细展开列表
     * @param cmd
     * @return
     */
    Page<AnomalyDetailsBo> queryAnomalyDetailsBoList(AnomalyDataBatchCmd cmd);



    /**
     * 质量异常协同信息-异常概述
     * @param cmd
     * @return
     */
    List<ExceptionSurveyBo> queryGoodsAnomalyCount(QueryAbnormalCountCmd cmd);


    List<RuleNameConfigBo> selectRuleNameConfig(QueryAbnormalCountCmd cmd);


    /**
     * 查询有异常数据的商品信息（指标分布）
     * @param cmd
     * @return
     */
    List<CheckItemGoodsNameBo> queryGoodsInfos(QueryAbnormalCountCmd cmd);
}