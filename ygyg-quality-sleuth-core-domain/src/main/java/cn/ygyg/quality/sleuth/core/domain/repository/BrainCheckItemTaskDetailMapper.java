package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.ItemDetailStatisticsValues;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyDetailsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemGoodsNameBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RuleNameConfigBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProcessedListCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.QueryAbnormalCountCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * brain_check_item_task_detail
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public interface BrainCheckItemTaskDetailMapper extends Mapper<BrainCheckItemTaskDetail> {

    List<BrainCheckItemTaskDetail> listByDataUUIds(@Param("list") List<String> dataUuid);


    List<BrainCheckItemTaskDetail> selectByItemTaskIds(@Param("list") List<Long> list);

    void deleteLogicBatchTask(@Param("taskIds") List<Long> taskIds);

    List<BrainCheckItemTaskDetail> findRepairInvalid(@Param("productionBatchId") Long productionBatchId);

    void deleteLogicBatchTaskByUuid(@Param("uuids") List<String> uuid);

    /**
     * 异常数据明细  查询检测结果为不合格的检测任务
     *
     * @param cmd
     * @return
     */
    Page<AnomalyDetailsBo> queryAnomalyDataItems(AnomalyDataBatchCmd cmd);

    /**
     * 查询详细统计数据
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return {@link List}<{@link ItemDetailStatisticsValues}>
     */
    List<ItemDetailStatisticsValues> queryDetailStatistics(@Param("startTime") Date startTime, @Param("endTime") Date endTime, @Param("goodsFlag") Integer goodsFlag);

    List<RuleNameConfigBo> queryRuleNameConfig(QueryAbnormalCountCmd cmd);

    List<CheckItemGoodsNameBo> queryItemGoodsInfo(QueryAbnormalCountCmd cmd);
}