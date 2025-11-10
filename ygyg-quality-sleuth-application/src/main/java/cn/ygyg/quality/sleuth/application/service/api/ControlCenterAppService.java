package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/11 10:52
 * @menu
 */
public interface ControlCenterAppService {
    /**
     * 批次详情
     *
     * @param batchDetailCmd
     * @return
     */
    PagedResultVo<BatchDetailBo> batchDetailQuery(BatchDetailCmd batchDetailCmd);

    /**
     * 单品列表
     *
     * @return
     */
    PagedResultVo<SingleSearchBo> singleSearch(SingleSearchCmd singleSearchCmd);

    /**
     * 单品详情列表
     *
     * @param singleDetailCmd
     * @return
     */
    PagedResultVo<SingleDetailBo> singleDetailQuery(SingleDetailCmd singleDetailCmd);

    /**
     * 查询批次的质控实例信息列表
     *
     * @param cmd
     * @return
     */
    List<ProjectBatchListBo> queryBatchInfo(BatchInfoListCmd cmd);

    /**
     * 检测项详情列表
     *
     * @param itemTaskId
     * @return
     */
    List<ItemInfoBo> itemInfoQuery(Long itemTaskId);

    /**
     * 通过质检要项事件主键获取检测项详情的配置信息
     *
     * @param itemTaskId
     * @return
     */
    List<ItemInfoBo> itemInfo(Long itemTaskId);

    /**
     * 查询单品基本信息
     * @param ennCode
     * @return
     */
    SingleInfoBo singleInfoQuery(String ennCode);

    /**
     * 生产批次信息
     * @param cmd
     * @return
     */
    BatchInfoBo productionBatchInfo(BatchInfoListCmd cmd);

    /**
     * 质控中心批次单品详情通用二级列表
     * @param recheckCode
     * @return
     */
    List<HalfCheckItemTaskDetailBo> itemDetailQuery(String recheckCode);
}
