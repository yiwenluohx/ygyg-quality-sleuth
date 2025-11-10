package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectCategoryBo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_project_item_rule
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
public interface SleuthCheckProjectItemRuleMapper extends Mapper<SleuthCheckProjectItemRule> {

    void deleteByProjectCode(@Param("projectCode") String projectCode);


    /**
     * 执行规则
     *
     * @param
     * @param enterpriseId
     * @param goodsBatches
     * @param categoryCode
     * @param nodeScopes
     * @return
     */
    List<ProductionProjectItemRuleBo> findExecuteRule(@Param("enterpriseId") Long enterpriseId,
                                                      @Param("goodsBatches") List<GoodsBatch> goodsBatches, @Param("categoryCode") String categoryCode,
                                                      @Param("nodeScopes") List<Integer> nodeScopes,
                                                      @Param("itemRuleConditions") List<String> itemRuleConditions,
                                                      @Param("productionBatchId") Long productionBatchId,
                                                      @Param("checkNodeType") Integer checkNodeType);

    List<SleuthCheckProjectItemRule> queryErrorInfo(Long platformStandardItemId);


    List<SleuthCheckProjectItemRule> queryErrorInfoLM(@Param("projectNodeSettingId") List<Long> projectNodeSettingId);

}