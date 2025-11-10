package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawProjectItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawSnProjectItemResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchDetailCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Set;

/**
 * brain_half_check_item_task
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/03/14 11:13
 */
public interface BrainHalfCheckItemTaskMapper extends Mapper<BrainHalfCheckItemTask> {
    /**
     * 原材料批次列表
     * @param rawBatchCmd
     * @return
     */
    Page<RawBatchBo> rawBatchSearch(RawBatchCmd rawBatchCmd);

    /**
     * 原材料批次列表结果统计
     * @param rawMaterialBatchNoList
     * @param resultCode
     * @return
     */
    List<RawBatchBo> selectRawMaterialCount(@Param("rawMaterialBatchNoList") List<String> rawMaterialBatchNoList,@Param("resultCode") Integer resultCode,@Param("categoryUniqueCodes")List<String> categoryUniqueCodes);

    /**
     * 查询原材料任务的相关信息
     * @param rawBatchCmd
     * @return
     */
    List<RawProjectItemBo> rawProjectItemSearch(RawBatchCmd rawBatchCmd);

    /**
     * 查询预警数
     * @param itemNameList
     * @param enterpriseId
     * @param rawMaterialBatchNo
     * @param categoryUniqueCode
     * @return
     */
    List<RawProjectItemBo>  selectEarlyWarning(@Param("itemNameList")List<String> itemNameList,@Param("enterpriseId")  Long enterpriseId,@Param("rawMaterialBatchNo")String rawMaterialBatchNo,@Param("categoryUniqueCode")String categoryUniqueCode);

    /**
     * 供应商原材料批次三级列表
     * @param rawBatchCmd
     * @return
     */
    Page<BrainHalfCheckItemTask> rawBatchTaskSearch(RawBatchCmd rawBatchCmd);

    /**
     * 原材料sn列表
     * @param rawBatchCmd
     * @return
     */
    Page<RawBatchBo> rawSnSearch(RawBatchCmd rawBatchCmd);

    /**
     * 原材料数据统计合格
     * @param snCodeList
     * @param resultCode
     * @return
     */
    List<RawBatchBo> selectRawMaterialSnCount(@Param("snCodeList")List<String> snCodeList,@Param("resultCode") Integer resultCode);

    /**
     * 供应商原材料sn二级列表
     * @param rawBatchCmd
     * @return
     */
    List<RawSnProjectItemResultBo> rawSnProjectIteSearch(RawBatchCmd rawBatchCmd);

    void updateRecheckCodeUpdateLatest(@Param("recheckCodes") Set<String> recheckCodes);

    void deleteLogicBatchTask(@Param("taskIds") List<Long> taskIds);

    /**
     * 原材料批次列表
     * @param rawBatchDetailCmd
     * @return
     */
    Page<RawBatchDetailBo> rawBatchDetailSearch(RawBatchDetailCmd rawBatchDetailCmd);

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