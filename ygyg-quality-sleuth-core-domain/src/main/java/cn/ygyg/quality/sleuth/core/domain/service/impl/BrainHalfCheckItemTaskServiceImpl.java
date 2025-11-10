package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainHalfCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawProjectItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawSnProjectItemResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchItemQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainHalfCheckItemTaskMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainHalfCheckItemTaskService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

/**
 * brain_half_check_item_task
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/03/14 11:13
 */
@Service("brainHalfCheckItemTaskService")
public class BrainHalfCheckItemTaskServiceImpl extends BaseService<BrainHalfCheckItemTask, BrainHalfCheckItemTaskMapper> implements BrainHalfCheckItemTaskService {

    @Override
    public Page<RawBatchBo> rawBatchSearch(RawBatchCmd query) {
        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        return this.getMapper().rawBatchSearch(query);
    }

    @Override
    public List<RawBatchBo> selectRawMaterialCount(List<String> rawMaterialBatchNoList, Integer resultCode,List<String> categoryUniqueCodes) {
        return this.getMapper().selectRawMaterialCount(rawMaterialBatchNoList, resultCode,categoryUniqueCodes);
    }

    @Override
    public List<RawProjectItemBo> rawProjectItemSearch(RawBatchCmd rawBatchCmd) {
        return this.getMapper().rawProjectItemSearch(rawBatchCmd);
    }

    @Override
    public List<RawProjectItemBo> selectEarlyWarning(List<String> itemNameList, Long enterpriseId,String rawMaterialBatchNo,String categoryUniqueCode) {
        return this.getMapper().selectEarlyWarning(itemNameList, enterpriseId, rawMaterialBatchNo,categoryUniqueCode);
    }

    @Override
    public Page<BrainHalfCheckItemTask> rawBatchTaskSearch(RawBatchCmd rawBatchCmd) {
        PageHelper.startPage(rawBatchCmd.getPageNum(), rawBatchCmd.getPageSize());
        return this.getMapper().rawBatchTaskSearch(rawBatchCmd);
    }

    @Override
    public Page<RawBatchBo> rawSnSearch(RawBatchCmd rawBatchCmd) {
        PageHelper.startPage(rawBatchCmd.getPageNum(), rawBatchCmd.getPageSize());
        return this.getMapper().rawSnSearch(rawBatchCmd);
    }

    @Override
    public List<RawBatchBo> selectRawMaterialSnCount(List<String> snCodeList, Integer resultCode) {
        return this.getMapper().selectRawMaterialSnCount(snCodeList, resultCode);
    }

    @Override
    public List<RawSnProjectItemResultBo> rawSnProjectIteSearch(RawBatchCmd rawBatchCmd) {
        return this.getMapper().rawSnProjectIteSearch(rawBatchCmd);
    }

    @Override
    public void updateRecheckCodeUpdateLatest(Set<String> recheckCodeUpdateLatest) {
         this.getMapper().updateRecheckCodeUpdateLatest(recheckCodeUpdateLatest);
    }

    @Override
    public void deleteLogicBatchTask(List<Long> deleteTask) {
        this.getMapper().deleteLogicBatchTask(deleteTask);
    }

    @Override
    public Page<RawBatchDetailBo> rawBatchDetailSearch(RawBatchDetailCmd rawBatchDetailCmd) {
        PageHelper.startPage(rawBatchDetailCmd.getPageNum(), rawBatchDetailCmd.getPageSize());
        return this.getMapper().rawBatchDetailSearch(rawBatchDetailCmd);
    }

    @Override
    public List<BrainHalfCheckItemTask> rawBatchDetailQuery(String recheckCode) {
        BrainHalfCheckItemTask param = new BrainHalfCheckItemTask();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setRecheckCode(recheckCode);
        return this.selectList(param, "recheck_count desc");
    }

    @Override
    public List<BrainHalfCheckItemTask> rawBatchItemDetailQuery(RawBatchItemQueryCmd rawBatchItemQueryCmd) {
        BrainHalfCheckItemTask param = new BrainHalfCheckItemTask();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setItemName(rawBatchItemQueryCmd.getItemName());
        param.setRawMaterialBatchNo(rawBatchItemQueryCmd.getRawMaterialBatchNo());
        return  this.selectList(param, "iot_check_time");
    }

    @Override
    public List<BrainHalfCheckItemTask> selectAllResultCode(RawBatchDetailCmd rawBatchDetailCmd) {
        return this.getMapper().selectAllResultCode(rawBatchDetailCmd);
    }

    @Override
    public Page<RawBatchDetailBo> rawSnDetailSearch(RawBatchDetailCmd rawBatchDetailCmd) {
        return this.getMapper().rawSnDetailSearch(rawBatchDetailCmd);
    }
}