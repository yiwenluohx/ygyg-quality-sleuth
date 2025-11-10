package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectCategoryBo;

import java.util.List;

/**
 * sleuth_check_project_item_rule
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/05 15:17
 */
public interface SleuthCheckProjectItemRuleService extends IBaseService<SleuthCheckProjectItemRule> {


    /**
     * 查询执行规则
     *
     * @param
     * @param enterpriseId
     * @param categoryCode
     * @param nodeScopes
     * @return
     */
    List<ProductionProjectItemRuleBo> findExecuteRule(Long enterpriseId,
                                                      List<GoodsBatch> goodsBatches,
                                                      String categoryCode,
                                                      List<Integer> nodeScopes,
                                                      List<String> itemRuleConditions,
                                                      Long productionBatchId,
                                                      Integer checkNodeType);


    void deleteByProjectCode(String projectCode);

    List<SleuthCheckProjectItemRule> findExecuteRuleByCategoryCode(String categoryCode, Integer achieveParty, Long enterpriseId, CheckNodeTypeEnum nodeTypeEnum);

    List<SleuthCheckProjectItemRule> queryErrorInfo(Long platformStandardItemId);


    List<SleuthCheckProjectItemRule> queryErrorInfoLM(List<Long> projectNodeSettingId);

}