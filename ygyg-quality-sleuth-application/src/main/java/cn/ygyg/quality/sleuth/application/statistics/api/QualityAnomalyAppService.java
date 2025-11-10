package cn.ygyg.quality.sleuth.application.statistics.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.model.cmd.GoodsFlowCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.QueryStandardInfoCmd;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckItemGoodsNameBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.AnomalyDataBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.application.model.cmd.DataDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyCountByTimeBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.AnomalyDetailsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ExceptionSurveyBo;
import cn.ygyg.quality.sleuth.application.model.cmd.AbnormalHandlingCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;

import java.util.List;

/**
 * 质量异常协同信息相关接口
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 13:44
 * @menu 质量异常协同信息相关接口
 */
public interface QualityAnomalyAppService {
    /**
     * 提交异常处理结论
     *
     * @return
     */
    Long submitAnomalyHandleInfo(AbnormalHandlingCmd cmd);

    /**
     * 已处理异常列表
     *
     * @param cmd
     * @return
     */
    List<AbnormalHandlingBo> queryProcessedList(ProcessedListCmd cmd);

    /**
     * 协同意见列表
     *
     * @param cmd
     * @return
     */
    PagedResultVo<AbnormalHandlingBo> querySyncOpinionList(ProcessedSyncListCmd cmd);

    /**
     * 查询指标项不合格的商品个数
     *
     * @param cmd
     * @return
     */
    List<ExceptionSurveyBo> queryAnomalyGoodsCount(ProcessedListCmd cmd);

    /**
     * 时间分布
     *
     * @param cmd
     * @return
     */
    List<AnomalyCountByTimeBo> queryAnomalyCountTime(ProcessedListCmd cmd);


    /**
     * 流通信息
     *
     * @param cmd 查询流通信息入参
     * @return {@link GoodsCirculationBo}
     */
    GoodsCirculationBo getCirculationInfo(GoodsFlowCmd cmd);

    /**
     * 入库质检信息
     *
     * @param cmd 查询入库质检信息入参
     * @return {@link List}<{@link GoodsCheckInfoBo}>
     */
    List<GoodsCheckInfoBo> getWarehousingCheckInfo(GoodsFlowCmd cmd);

    /**
     * 数据明细
     *
     * @param cmd
     * @return
     */
    List<BatchNoGoodsCodeBo> queryAnomalyDetail(DataDetailCmd cmd);

    /**
     * 数据明细二级列表
     *
     * @param cmd
     * @return
     */
    PagedResultVo<AnomalyDetailsBo> queryAnomalyDetails(AnomalyDataBatchCmd cmd);

    /**
     * 插库
     *
     * @param sleuthCheckDisposeInfo
     * @param cmd
     */
    void updateInfo(SleuthCheckDisposeInfo sleuthCheckDisposeInfo, AbnormalHandlingCmd cmd);

    /**
     * 数据明细查看标准值信息
     * @param cmd
     * @return
     */
    StaticStandardSetting queryStandardSettingInfo(QueryStandardInfoCmd cmd);

    /**
     * 指标分布 折线图
     * @param cmd
     * @return
     */
   IndexDistributionBo queryIndexDistribution(ItemIndexDistributionCmd cmd);

    /**
     * 查询pe应用列表
     *
     * @param cmd cmd
     * @return {@link List}<{@link PeApplyInfoBo}>
     */
    PagedResultVo<PeApplyInfoBo> queryPeApplyList(PeApplyInfoCmd cmd);

    /**
     * 更新处理信息
     * @param cmd
     */
   void updateDisposeInfo(AbnormalHandlingUpdateCmd cmd);

    /**
     * 修改记录
     * @return
     */
    List<AbnormalHandlingBo> queryUpdateInfoLog(Long disposeInfoId);

    /**
     * 指标分布 查询数值类型的指标项
     * @param cmd
     * @return
     */
    List<String> selectIndexItemName(ProcessedListCmd cmd);

    /**
     * 查询存在异常项的商品信息 （指标分布下拉列表）
     * @param cmd
     * @return
     */
    List<CheckItemGoodsNameBo> queryItemGoods(ProcessedListCmd cmd);
}
