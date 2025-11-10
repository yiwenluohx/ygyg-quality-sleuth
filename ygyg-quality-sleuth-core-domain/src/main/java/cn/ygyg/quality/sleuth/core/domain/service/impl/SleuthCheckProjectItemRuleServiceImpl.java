package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.constant.CommonConstant;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProjectCategoryBo;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckProjectItemRuleMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_project_item_rule
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/05 15:17
 */
@Service("sleuthCheckProjectItemRuleService")
public class SleuthCheckProjectItemRuleServiceImpl extends BaseService<SleuthCheckProjectItemRule, SleuthCheckProjectItemRuleMapper> implements SleuthCheckProjectItemRuleService {


    @Autowired
    private SleuthCheckProjectService checkProjectService;

    /**
     * 查询执行规则
     *
     * @param
     * @param enterpriseId
     * @param categoryCode
     * @param nodeScopes
     * @return
     */

    @Override
    public List<ProductionProjectItemRuleBo> findExecuteRule(Long enterpriseId,
                                                             List<GoodsBatch> goodsBatches,
                                                             String categoryCode,
                                                             List<Integer> nodeScopes,
                                                             List<String> itemRuleConditions,
                                                             Long productionBatchId,
                                                             Integer checkNodeType) {
        return this.getMapper().findExecuteRule(enterpriseId, goodsBatches, categoryCode, nodeScopes, itemRuleConditions, productionBatchId, checkNodeType);
    }

    @Override
    public void deleteByProjectCode(String projectCode) {
        this.getMapper().deleteByProjectCode(projectCode);
    }


    @Override
    public List<SleuthCheckProjectItemRule> findExecuteRuleByCategoryCode(String categoryCode, Integer achieveParty, Long enterpriseId, CheckNodeTypeEnum nodeTypeEnum) {
        SleuthCheckProject project = checkProjectService.findMaxUpdateValidProject(categoryCode, enterpriseId,achieveParty);
        if (project == null) {
            return null;
        }

        SleuthCheckProjectItemRule param = new SleuthCheckProjectItemRule();
        param.setProjectId(project.getProjectId());
        param.setCheckNodeType(nodeTypeEnum.getCode());
        param.setSelectedFlag(CommonConstant.SELECTED);
        return this.getMapper().selectList(param);
    }


    @Override
    public List<SleuthCheckProjectItemRule> queryErrorInfo(Long platformStandardItemId) {
        return this.getMapper().queryErrorInfo(platformStandardItemId);
    }


    @Override
    public List<SleuthCheckProjectItemRule> queryErrorInfoLM(List<Long> projectNodeSettingId) {
        return this.getMapper().queryErrorInfoLM(projectNodeSettingId);
    }

}