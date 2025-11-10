package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainProjectProductionBatchRel;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsBatchInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProBatchSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BrainProjectProductionBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.DeployCountBo;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainProjectProductionBatchRelMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainProjectProductionBatchRelService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.apache.commons.compress.utils.Lists;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * brain_project_production_batch_rel
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
@Service("brainProjectProductionBatchRelService")
public class BrainProjectProductionBatchRelServiceImpl extends BaseService<BrainProjectProductionBatchRel, BrainProjectProductionBatchRelMapper> implements BrainProjectProductionBatchRelService {


    @Override
    public Page<GoodsBatchInfoBo> selectGoodsListByParam(ProBatchSearchCmd searchCmd) {
        PageHelper.startPage(searchCmd.getPageNum(), searchCmd.getPageSize());
        return this.getMapper().selectGoodsListByParam(searchCmd);
    }

    @Override
    public List<BrainProjectProductionBatchRel> queryByProjectIdList(List<Long> projectIdList) {
        return this.getMapper().queryByProjectIdList(projectIdList);
    }

    @Override
    public List<DeployCountBo> queryDeployCount(List<Long> projectIds) {
        return this.getMapper().queryDeployCount(projectIds);
    }

    @Override
    public List<BrainProjectProductionBatchBo> queryRelBrainProject(List<Long> batchIds, Long eid) {
        return this.getMapper().queryRelBrainProject(batchIds, eid);
    }

    @Override
    public String queryEnterpriseName(Long eid) {
        return this.getMapper().queryEnterpriseName(eid);
    }

    @Override
    public BrainProjectProductionBatchRel queryProjectBatchRel(Long batchId, Long eid) {
        BrainProjectProductionBatchRel batchRel = new BrainProjectProductionBatchRel();
        batchRel.setDeleteFlag(YesOrNo._0.getCode());
        batchRel.setEnterpriseId(eid);
        batchRel.setProductionBatchId(batchId);
        return this.getMapper().selectOne(batchRel);
    }

    @Override
    public void updateProjectEid(BrainProjectProductionBatchRel updateParam) {
         this.getMapper().updateProjectEid(updateParam);
    }
}
