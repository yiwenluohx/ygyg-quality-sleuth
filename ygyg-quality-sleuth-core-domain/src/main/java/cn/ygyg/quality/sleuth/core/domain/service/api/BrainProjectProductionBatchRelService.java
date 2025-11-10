package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainProjectProductionBatchRel;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsBatchInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProBatchSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BrainProjectProductionBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.DeployCountBo;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * brain_project_production_batch_rel
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public interface BrainProjectProductionBatchRelService extends IBaseService<BrainProjectProductionBatchRel> {

    Page<GoodsBatchInfoBo> selectGoodsListByParam(ProBatchSearchCmd searchCmd);

    /**
     * 根据实例id查询批次数据
     *
     * @param projectIdList
     * @return
     */
    List<BrainProjectProductionBatchRel> queryByProjectIdList(List<Long> projectIdList);

    /**
     * 根据实例ids查询被引用次数
     *
     * @param projectIds
     * @return
     */
    List<DeployCountBo> queryDeployCount(List<Long> projectIds);

    /**
     * 通过企业id和批次id集合查询关联的实例信息
     *
     * @param batchIds
     * @param eid
     * @return
     */
    List<BrainProjectProductionBatchBo> queryRelBrainProject(List<Long> batchIds, Long eid);

    String queryEnterpriseName(Long eid);

    /**
     * 通过批次id和企业id查询该企业下的该批次是否已关联实例
     *
     * @param batchId
     * @param eid
     * @return
     */
    BrainProjectProductionBatchRel queryProjectBatchRel(Long batchId, Long eid);

    void updateProjectEid(BrainProjectProductionBatchRel updateParam);
}
