package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainOperateCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AbnormalGoodsCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ItemIndexDistributionBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.OperationSearchResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * brain_operate_check_item_task
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/07/03 09:52
 */
public interface BrainOperateCheckItemTaskMapper extends Mapper<BrainOperateCheckItemTask> {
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
     * 删除逻辑任务uuid
     *
     * @param uuid uuid
     */
    void deleteLogicTaskByUuid(@Param("uuid") String uuid);
    /**
     * 根据批次号+企业ID 查询相关列表
     * @param enterpriseId
     * @param ennCode
     * @param categoryUniqueCode
     * @return
     */
    List<BrainOperateCheckItemTask> queryItemTaskByBatchNo(@Param("enterpriseId")Long enterpriseId, @Param("ennCode")String ennCode, @Param("categoryUniqueCode")String categoryUniqueCode);

    /**
     * 查询列表详情
     * @param cmd
     * @return
     */
    Page<BrainOperateCheckItemTask> queryTaskDetailList(ProjectItemCmd cmd);

    List<BrainOperateCheckItemTaskDetail> queryOperateDetailsByIdList(@Param("taskIds")List<Long> taskIds);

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
     * 更新处理信息时更新基础表信息
     * @param disposeResultType
     * @param disposeResult
     * @param disposeInfoId
     * @return
     */
    Integer updateDisposeResultByDisposeInfoIdInteger(@Param("disposeResultType") Integer disposeResultType, @Param("disposeResult")Integer disposeResult, @Param("disposeInfoId")Long disposeInfoId);

    /**
     * 插入处理信息时更新基础信息
     * @param cmd
     * @return
     */
    Integer updateTaskInfo(UpdateStatisticsDisposeCmd cmd);


    /**
     * 查询统计
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return {@link List}<{@link SleuthCheckItemStatisticsBo}>
     */
    List<SleuthCheckItemStatisticsBo> queryStatistics(@Param("startTime") Date startTime, @Param("endTime")Date endTime);

    void insertListHasTime(List<BrainOperateCheckItemTask> insert);


    /**
     * 查询指标分布
     * @return
     */
    List<ItemIndexDistributionBo> selectItemIndexDistributionBos(ItemIndexDistributionCmd cmd);

}