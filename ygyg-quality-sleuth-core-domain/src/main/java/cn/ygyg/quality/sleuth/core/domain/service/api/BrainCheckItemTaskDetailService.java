package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.ItemDetailStatisticsValues;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyDetailsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemGoodsNameBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RuleNameConfigBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.QueryAbnormalCountCmd;
import com.github.pagehelper.Page;

import java.util.Date;
import java.util.List;

/**
 * brain_check_item_task_detail
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public interface BrainCheckItemTaskDetailService extends IBaseService<BrainCheckItemTaskDetail> {


    List<BrainCheckItemTaskDetail> listByDataUUIds(List<String> dataUuid);

    List<BrainCheckItemTaskDetail> listByTaskIds(List<Long> taskIds);

    void deleteLogicBatchTask(List<Long> taskId);

    void deleteLogicBatchTaskByUUId(List<String> uuid);

    List<BrainCheckItemTaskDetail> findRepairInvalid(Long productionBatchId);


    /**
     * 数据明细二级列表
     *
     * @param cmd
     * @return
     */
    Page<AnomalyDetailsBo> queryAnomalyDetailsBoList(AnomalyDataBatchCmd cmd);

    /**
     * 查询详细统计数据
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return {@link List}<{@link ItemDetailStatisticsValues}>
     */
    List<ItemDetailStatisticsValues> queryDetailStatistics(Date startTime, Date endTime, Integer goodsFlag);

    List<RuleNameConfigBo> selectRuleNameConfig(QueryAbnormalCountCmd cmd);

    /**
     * 查询有异常数据的商品信息（指标分布）
     *
     * @param cmd
     * @return
     */
    List<CheckItemGoodsNameBo> queryGoodsInfos(QueryAbnormalCountCmd cmd);
}