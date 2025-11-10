package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemErrorPageCmd;
import com.github.pagehelper.Page;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.QueryAbnormalCountCmd;
import org.apache.ibatis.annotations.Param;


import java.util.List;


/**
 * brain_operate_check_item_task_detail
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
public interface BrainOperateCheckItemTaskDetailMapper extends Mapper<BrainOperateCheckItemTaskDetail> {



    Page<OperationItemDetailBo> selectErrorItemDetail(ItemErrorPageCmd baseCmd);
    /**
     * 删除逻辑任务细节uuid
     *
     * @param uuid uuid
     */
    void deleteLogicTaskDetailByUuid(@Param("uuid") String uuid);

    /**
     * 根据任务ids查询详情信息
     * @param taskIds
     * @return
     */
    List<BrainOperateCheckItemTaskDetail> queryItemDetail(@Param("taskIds") List<Long> taskIds);

    /**
     * 质量监督-数据明细展开列表
     * @param cmd
     * @return
     */
    Page<AnomalyDetailsBo> queryAnomalyDetailsBoList(AnomalyDataBatchCmd cmd);

    void insertListHasTime(List<BrainOperateCheckItemTaskDetail> insert);

    /**
     * 查询质检项异常影响商品个数
     * @return
     */
    List<ExceptionSurveyBo> queryExceptionGoodsCount(QueryAbnormalCountCmd cmd);


    List<RuleNameConfigBo> queryRuleNameConfig(QueryAbnormalCountCmd cmd);


    List<CheckItemGoodsNameBo> queryItemGoodsInfo(QueryAbnormalCountCmd cmd);

}