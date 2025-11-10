package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemErrorDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemErrorCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemMonitorBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ErrorReasonCountBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckItemErrorBaseCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.DayItemStatisticsCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndexItemCountCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemErrorPageCmd;

import java.util.List;

public interface SupplierItemStaticAppService {

    /**
     * 质控异常统计
     *
     * @param countCmd
     * @return
     */
    List<CheckItemErrorCountBo> selectByParam(IndexItemCountCmd countCmd);

    /**
     * 质控项检测
     *
     * @param baseCmd
     * @return
     */
    List<CheckItemMonitorBo> selectItemMonitorList(DayItemStatisticsCmd baseCmd);

    /**
     * 异常原因统计
     *
     * @param baseCmd
     * @return
     */
    List<ErrorReasonCountBo> selectErrorReason(CheckItemErrorBaseCmd baseCmd);

    /**
     * 质控异常明细
     * @param baseCmd
     * @return
     */
    PagedResultVo<ItemErrorDetailBo> selectByErrorDetailList(ItemErrorPageCmd baseCmd);
}
