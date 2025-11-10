package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawProjectItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawSnProjectItemResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchItemQueryCmd;
import com.github.pagehelper.Page;

import java.util.List;
import java.util.Set;

/**
 * brain_half_check_item_task
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/03/14 11:13
 */
public interface BrainHalfCheckItemTaskService extends IBaseService<BrainHalfCheckItemTask> {
    /**
     * 原材料批次列表
     * @param rawBatchCmd
     * @return
     */
    Page<RawBatchBo> rawBatchSearch(RawBatchCmd rawBatchCmd);

    /**
     * 原材料批次结果统计
     * @param rawMaterialBatchNoList
     * @return
     */
    List<RawBatchBo> selectRawMaterialCount(List<String> rawMaterialBatchNoList,Integer resultCode,List<String> categoryUniqueCodes);

    /**
     * 查询原材料任务的相关信息
     * @param rawBatchCmd
     * @return
     */
    List<RawProjectItemBo> rawProjectItemSearch(RawBatchCmd rawBatchCmd);

    /**
     * 查询批次二级列表预警数
     * @param itemNameList
     * @param enterpriseId
     * @return
     */
    List<RawProjectItemBo>  selectEarlyWarning(List<String> itemNameList, Long enterpriseId,String rawMaterialBatchNo,String categoryUniqueCode);

    /**
     * 供应商原材料批次三级列表
     * @param rawBatchCmd
     * @return
     */
    Page<BrainHalfCheckItemTask> rawBatchTaskSearch(RawBatchCmd rawBatchCmd);

    /**
     * 查询原材料sn列表
     * @param rawBatchCmd
     * @return
     */
    Page<RawBatchBo> rawSnSearch(RawBatchCmd rawBatchCmd);

    /**
     * 原材料数据统计
     * @param snCodeList
     * @param resultCode
     * @return
     */
    List<RawBatchBo> selectRawMaterialSnCount(List<String> snCodeList, Integer resultCode);
    /**
     * 查询sn二级列表
     * @param rawBatchCmd
     * @return
     */
    List<RawSnProjectItemResultBo> rawSnProjectIteSearch(RawBatchCmd rawBatchCmd);

    void updateRecheckCodeUpdateLatest(Set<String> recheckCodeUpdateLatest);

    void deleteLogicBatchTask(List<Long> deleteTask);

    /**
     * 原材料详情一级列表
     * @param rawBatchDetailCmd
     * @return
     */
    Page<RawBatchDetailBo> rawBatchDetailSearch(RawBatchDetailCmd rawBatchDetailCmd);

    /**
     * 根据复检code查询原材料批次详情
     * @param recheckCode
     * @return
     */
    List<BrainHalfCheckItemTask> rawBatchDetailQuery(String recheckCode);

    /**
     * 根据项名称和原材料批次查询任务
     * @param rawBatchItemQueryCmd
     * @return
     */
    List<BrainHalfCheckItemTask> rawBatchItemDetailQuery(RawBatchItemQueryCmd rawBatchItemQueryCmd);

    /**
     * 获取批次下所有的结果
     * @param rawBatchDetailCmd
     * @return
     */
    List<BrainHalfCheckItemTask> selectAllResultCode(RawBatchDetailCmd rawBatchDetailCmd);

    /**
     * 原材料sn列表
     * @param rawBatchDetailCmd
     * @return
     */
    Page<RawBatchDetailBo> rawSnDetailSearch(RawBatchDetailCmd rawBatchDetailCmd);
}