package cn.ygyg.quality.sleuth.application.service.impl;

import cn.ygyg.quality.sleuth.application.service.api.CheckProjectItemRuleAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.application.task.rule.ItemRuleClient;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectItemRule;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseProjectNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.*;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/5 下午3:22
 * @menu
 */
@Service
public class CheckProjectItemRuleAppServiceImpl implements CheckProjectItemRuleAppService {

    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;

    @Autowired
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;

    @Autowired
    private SleuthCheckProjectService projectService;
    @Autowired
    private SnowflakeHandler snowflakeHandler;
    @Autowired
    private ItemRuleClient itemRuleClient;

    @Autowired
    private SleuthProjectAppService projectAppService;


    /**
     * 实例发布的时候调用
     *
     * @param projectId
     */
    @Transactional
    public void create(Long projectId) {

        //String projectUniqueCode = deleteUpVersion(projectId);
        SleuthCheckProject byProjectId = projectService.findByProjectId(projectId);

        ArrayList<SleuthCheckProjectItemRule> itemRules = Lists.newArrayList();
        List<EnterpriseProjectNodeSetting> sleuthCheckProjectNodeSettings = projectNodeSettingService.enterpriseIdListByProjectId(projectId);

        for (EnterpriseProjectNodeSetting nodeSetting : sleuthCheckProjectNodeSettings) {
            if (nodeSetting.getNodeLevel() == PlanNodeLevelEnum.LEVEL_0.getLevel() || nodeSetting.getNodeLevel() == PlanNodeLevelEnum.LEVEL_1.getLevel()) {
                continue;
            }
            ProjectNode2Setting projectNode2Setting = JsonUtil.toBean(nodeSetting.getRuleConfig(), ProjectNode2Setting.class);

            for (ItemRuleConfig itemRuleConfig : projectNode2Setting.getRuleConfigs()) {
                of(itemRuleConfig, nodeSetting, itemRules, byProjectId.getProjectUniqueCode(),projectNode2Setting);
            }
        }
        projectItemRuleService.insertList(itemRules);
    }


    /**
     * 删除之前版本的
     *
     * @param projectId
     */
    public String deleteUpVersion(Long projectId) {
        SleuthCheckProject byProjectId = projectService.findByProjectId(projectId);
        //projectItemRuleService.deleteByProjectCode(byProjectId.getProjectUniqueCode());
        return byProjectId.getProjectUniqueCode();
    }

    @Override
    @Transactional
    public void delete(String projectCode) {

       /* projectItemRuleService.deleteByProjectCode(projectCode);*/
    }

    private void of(ItemRuleConfig itemRuleConfig, EnterpriseProjectNodeSetting nodeSetting, List<SleuthCheckProjectItemRule> itemRules, String projectUniqueCode,ProjectNode2Setting projectNode2Setting) {

        ProjectItemRuleConfig projectItemRuleConfig = itemRuleClient.adapter(itemRuleConfig);

        projectItemRuleConfig.setDetectSourceType(projectNode2Setting.getDetectSourceType());
        projectItemRuleConfig.setIotScene(projectNode2Setting.getIotScene());
        projectItemRuleConfig.setIotSceneName(projectNode2Setting.getIotSceneName());
        projectItemRuleConfig.setSelected(projectNode2Setting.getSelected());

        SleuthCheckProjectItemRule itemRule = new SleuthCheckProjectItemRule();
        itemRule.setProjectItemRuleId(snowflakeHandler.nextId());
        itemRule.setProjectId(nodeSetting.getProjectId());
        itemRule.setProjectUniqueCode(projectUniqueCode);
        itemRule.setProjectNodeSettingId(nodeSetting.getProjectNodeSettingId());
        itemRule.setEnterpriseId(nodeSetting.getEnterpriseId());
        itemRule.setCategoryUniqueCode(nodeSetting.getCategoryUniqueCode());
        itemRule.setNodeType(nodeSetting.getNodeType());
        itemRule.setNodeScope(nodeSetting.getNodeScope());
        itemRule.setItemName(nodeSetting.getNodeName());
        itemRule.setRuleQlexpress(projectItemRuleConfig.getQlExpress());
        itemRule.setRuleConfig(JsonUtil.toJson(projectItemRuleConfig));
        List<String> strings = projectAppService.queryProjectPathName(nodeSetting.getProjectNodeSettingId());
        itemRule.setParentNoteNames(StringUtils.join(strings,","));
        itemRule.setItemRuleName(projectItemRuleConfig.getName());
        itemRule.setItemRuleCondition(projectItemRuleConfig.getRuleConditionCode());
        itemRule.setCheckNodeType(nodeSetting.getCheckNodeType());
        if (projectItemRuleConfig.getStandardItemSetting() != null) {
            StandardItemSetting setting = projectItemRuleConfig.getStandardItemSetting();
            if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
                if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                    itemRule.setStandardTypeCode(StandardTypeCodeEnum.RATION_COMMON.getCode());
                }
                if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                    itemRule.setStandardTypeCode(StandardTypeCodeEnum.RATION_ATTR.getCode());
                }
            }
            if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
                itemRule.setStandardTypeCode(StandardTypeCodeEnum.PROPERTY.getCode());
            }
            if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
                itemRule.setStandardTypeCode(StandardTypeCodeEnum.YES_NO.getCode());
            }
            if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
                itemRule.setStandardTypeCode(StandardTypeCodeEnum.ENUMS.getCode());
            }
        }else {
            itemRule.setStandardTypeCode(StandardTypeCodeEnum.NO_STANDARD.getCode());
        }
        itemRule.setUpdateByEnterpriseId(LocalContext.getEid());
        itemRule.setUpdateByUserId(LocalContext.getUserId());
        itemRule.setDeleteFlag(YesOrNo._0.getCode());
        itemRule.setCreateByUserId(LocalContext.getUserId());
        itemRule.setCreateByEnterpriseId(LocalContext.getEid());
        itemRule.setSelectedFlag(projectNode2Setting.getSelected());
        itemRules.add(itemRule);
    }
}
