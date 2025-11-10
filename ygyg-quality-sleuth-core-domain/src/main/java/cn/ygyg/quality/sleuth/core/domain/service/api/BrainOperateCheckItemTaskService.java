package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AbnormalGoodsCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemIndexDistributionBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.OperationSearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import com.github.pagehelper.Page;

import java.util.Date;
import java.util.List;

/**
 * brain_operate_check_item_task
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
public interface BrainOperateCheckItemTaskService extends IBaseService<BrainOperateCheckItemTask> {
    /**
     * 运营数据一级列表
     * @param operationFirstCmd
     * @return
     */
    Page<OperationSearchResultBo> operationSearch(OperationFirstCmd operationFirstCmd);

    /**
     * 运营数据二级列表
     * @param projectItemCmd
     * @return
     */
    List<BrainOperateCheckItemTask> projectItemQuery(ProjectItemCmd projectItemCmd);

    /**
     * 运营数据三级列表
     * @param projectItemCmd
     * @return
     */
    Page<BrainOperateCheckItemTask> queryTaskList(ProjectItemCmd projectItemCmd);



    /**
     * 根据批次号+企业ID 查询相关列表
     * @param enterpriseId
     * @param ennCode
     * @param categoryUniqueCode
     * @return
     */
    List<BrainOperateCheckItemTask> queryItemTaskByBatchNo(Long enterpriseId, String ennCode, String categoryUniqueCode);

    /**
     * 运营阶段详情列表
     * @param projectItemCmd
     * @return
     */
    Page<BrainOperateCheckItemTask> queryTaskDetailList(ProjectItemCmd projectItemCmd);


    List<BrainOperateCheckItemTaskDetail> queryItemDetail(List<Long> taskIds);

    /**
     * 查询运营阶段商品总量
     * @param peGoodsCmd
     * @return
     */
    Long queryGoodsCount(QualityIndexQueryCmd peGoodsCmd);

    /**
     * 查询异常商品数
     * @param peGoodsCmd
     * @return
     */
    List<AbnormalGoodsCountBo> batchGoodsAnomalyCount(QualityIndexQueryCmd peGoodsCmd);

    /**
     * 更新运营阶段 处理结果+处理结果枚举
     * @param disposeResultType
     * @param disposeResult
     * @param disposeInfoId
     * @return
     */
    Integer updateTaskByDisposeInfoId(Integer disposeResultType,Integer disposeResult,Long disposeInfoId);

    /**
     * 插入处理信息时 更新基础表task信息
     * @param updateStatisticsDisposeCmd
     * @return
     */
    Integer updateTaskInfo(UpdateStatisticsDisposeCmd updateStatisticsDisposeCmd);

    List<SleuthCheckItemStatisticsBo> queryStatistics(Date startTime, Date endTime);

    /**
     * 查询指标分布
     * @return
     */
    List<ItemIndexDistributionBo> queryDistributionBo(ItemIndexDistributionCmd cmd);


}