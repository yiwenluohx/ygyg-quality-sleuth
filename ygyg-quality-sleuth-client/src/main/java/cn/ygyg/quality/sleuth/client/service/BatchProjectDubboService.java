package cn.ygyg.quality.sleuth.client.service;

import cn.ygyg.quality.sleuth.client.dto.ProductionBatchRelDto;
import cn.ygyg.quality.sleuth.client.param.ProjectProductionParam;
import top.rdfa.framework.biz.ro.RdfaResult;

import java.util.ArrayList;
import java.util.List;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2022/12/26 14:44
 * @menu 生产批次实例dubbo接口
 */
public interface BatchProjectDubboService {

    /**
     * 生产批次绑定实例
     *
     * @param param
     * @return
     */
    RdfaResult<Integer> addProjectProductionBatch(ProjectProductionParam param);

    /**
     * 查询排产计划id是否关联
     *
     * @param productionBatchIds
     * @return
     */
    RdfaResult<ArrayList<ProductionBatchRelDto>> selectProductionBatchRel(List<Long> productionBatchIds);

    /**
     * 删除生产批次并同步实例关联表
     *
     * @param productionBatchId
     * @param eid
     * @return
     */
    RdfaResult<Integer> delProjectBatchRel(Long productionBatchId, Long eid);

    /**
     * 生产批次更新或绑定实例
     *
     * @param param
     * @return
     */
    RdfaResult<Integer> addOrUpdateProjectBatchRel(ProjectProductionParam param);



    /**
     * 原材料关联触发质检
     *
     * @param param
     * @return
     */
    RdfaResult<Integer> rawMaterialRelCheckItem(ProjectProductionParam param);
}
