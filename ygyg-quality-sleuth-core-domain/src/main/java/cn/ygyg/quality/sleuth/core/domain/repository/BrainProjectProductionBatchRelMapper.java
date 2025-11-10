package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainProjectProductionBatchRel;
import cn.ygyg.quality.sleuth.core.domain.model.bo.GoodsBatchInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProBatchSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BrainProjectProductionBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.DeployCountBo;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * brain_project_production_batch_rel
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public interface BrainProjectProductionBatchRelMapper extends Mapper<BrainProjectProductionBatchRel> {




    Page<GoodsBatchInfoBo> selectGoodsListByParam(ProBatchSearchCmd proBatchSearchCmd);

    /**
     * 根据实例id集合查询批次
     *
     * @param projectIdList
     * @return
     */
    List<BrainProjectProductionBatchRel> queryByProjectIdList(@Param("list") List<Long> projectIdList);

    /**
     * 根据实例ids查询被引用数
     *
     * @param projectIds
     * @return
     */
    List<DeployCountBo> queryDeployCount(@Param("projectIds") List<Long> projectIds);

    /**
     * 通过企业id和批次id集合查询关联的实例信息
     *
     * @param batchIds
     * @param eid
     * @return
     */
    List<BrainProjectProductionBatchBo> queryRelBrainProject(@Param("batchIds") List<Long> batchIds, @Param("eid") Long eid);

    /**
     * 获取企业名称
     * @param eid
     * @return
     */
    String queryEnterpriseName(@Param("eid") Long eid);

    void updateProjectEid(BrainProjectProductionBatchRel updateParam);
}
