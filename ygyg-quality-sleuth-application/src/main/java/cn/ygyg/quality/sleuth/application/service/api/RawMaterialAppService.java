package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.DetailExtInfoCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchDetailSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchSearchCmd;

import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 15:19
 * @menu
 */
public interface RawMaterialAppService {

    /**
     * 原材料批次列表
     * @param rawBatchSearchCmd
     * @return
     */
    PagedResultVo<RawBatchSearchBo> rawBatchSearch(RawBatchSearchCmd rawBatchSearchCmd);

    /**
     * 原材料批次二级列表
     * @param rawBatchSearchCmd
     * @return
     */
    List<RawBatchProjectItemBo> rawProjectItemSearch(RawBatchSearchCmd rawBatchSearchCmd);

    /**
     *  原材料批次三级列表
     * @param rawBatchSearchCmd
     * @return
     */
    PagedResultVo<RawBatchTaskSearchBo> rawBatchTaskSearch(RawBatchSearchCmd rawBatchSearchCmd);

    /**
     * 原材料sn列表
     * @param rawBatchSearchCmd
     * @return
     */
    PagedResultVo<RawBatchSearchBo> rawSnSearch(RawBatchSearchCmd rawBatchSearchCmd);

    /**
     * 原材料sn二级列表
     * @param rawBatchSearchCmd
     * @return
     */
    List<RawSnProjectItemBo> rawSnProjectIteSearch(RawBatchSearchCmd rawBatchSearchCmd);

    /**
     * 原材料sn三级列表
     * @param taskId
     * @return
     */
    List<HalfCheckItemTaskDetailBo> rawSnItemQuery(Long taskId);

    /**
     * 原材料批次详情一级列表
     * @param rawBatchDetailSearchCmd
     * @return
     */
    PagedResultVo<RawBatchDetailSearchBo> rawBatchDetailSearch(RawBatchDetailSearchCmd rawBatchDetailSearchCmd);

    /**
     * 原材料批次详情二级列表
     * @param recheckCode
     * @return
     */
    List<HalfCheckItemTaskDetailBo> rawBatchDetailQuery(String recheckCode);
    /**
     *   原材料详情基础信息
     */
    RawDetailInfoBo rawDetailInfo(RawBatchDetailSearchCmd rawBatchDetailSearchCmd);

    /**
     * 原材料批次二级详情
     * @param rawBatchItemCmd
     * @return
     */
    List<HalfCheckItemTaskDetailBo> rawBatchItemDetailQuery(RawBatchItemCmd rawBatchItemCmd);

    PagedResultVo<RawBatchDetailSearchBo> snDetailSearch(RawBatchDetailSearchCmd rawBatchDetailSearchCmd);

    /**
     * 质控中心查询附加信息
     * @param detailExtInfoCmd
     * @return
     */
    List<ExtInfoBo> queryItemExtInfo(DetailExtInfoCmd detailExtInfoCmd);
}
