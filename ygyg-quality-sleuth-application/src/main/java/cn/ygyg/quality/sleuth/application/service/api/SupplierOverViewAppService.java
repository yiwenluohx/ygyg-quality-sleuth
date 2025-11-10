package cn.ygyg.quality.sleuth.application.service.api;

import cn.quality.framework.core.pager.PagerModel;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsModel;
import cn.ygyg.quality.sleuth.application.model.bo.CheckProjectOverViewBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarnBo;
import cn.ygyg.quality.sleuth.application.model.bo.CheckWarnDetailBo;

import java.util.List;

/**
 * @author wuxuenan
 * @version 1.0.0
 * @date: 2022/12/11 11:13
 * @menu
 */
public interface SupplierOverViewAppService {
    /**
     * 质控统计
     *
     * @param eid
     * @return
     */
    CheckStatisticsModel checkStatistics(Long eid);

    /**
     * 概览查询实例
     *
     * @param pagerModel
     * @param eid
     * @return
     */
    PagedResultVo<CheckProjectOverViewBo> queryProjects(PagerModel pagerModel, Long eid);

    /**
     * 待处理预警
     *
     * @param eid
     * @param projectId
     * @param batchIdList
     * @return
     */
    CheckWarnBo queryCheckWarn(Long eid, Long projectId, List<Long> batchIdList);

    /**
     * 预警详情
     *
     * @param itemTaskId
     * @return
     */
    CheckWarnDetailBo queryCheckWarnDetail(Long itemTaskId);

}
