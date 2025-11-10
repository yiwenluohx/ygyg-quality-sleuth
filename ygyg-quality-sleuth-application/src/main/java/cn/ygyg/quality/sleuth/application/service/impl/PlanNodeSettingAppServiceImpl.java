package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.application.model.bo.PlanItemNodeInfoBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanNodeSettingItemBo;
import cn.ygyg.quality.sleuth.application.model.bo.PlanNodeSettingModelBo;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.PlanNodeSettingModelCmd;
import cn.ygyg.quality.sleuth.application.service.api.PlanNodeSettingAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNodeSetting;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode1Setting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.PlanNode2Setting;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import jodd.util.StringUtil;
import org.apache.commons.lang3.tuple.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/11/29 下午3:42
 * @menu
 */
@Service
public class PlanNodeSettingAppServiceImpl implements PlanNodeSettingAppService {

    private final static Logger logger = LoggerFactory.getLogger(PlanNodeSettingAppServiceImpl.class);

    @Autowired
    private SleuthCheckPlanNodeSettingService sleuthCheckPlanNodeSettingService;

    @Autowired
    private SleuthCheckPlanService sleuthCheckPlanService;

    @Resource
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private SleuthPlatformStandardItemService standardItemService;

    @Override
    @Transactional
    public Pair<Long, Integer> addOrUpdate(PlanNodeSettingCmd cmd) {
        SleuthCheckPlanNodeSetting setting = null;

        if (cmd instanceof PlanNodeSettingItemCmd) {
            PlanNodeSettingItemCmd modelCmd = (PlanNodeSettingItemCmd) cmd;
            if (modelCmd.getRuleConfigs().size() != modelCmd.getRuleConfigs().stream().map(it -> it.getName()).distinct().count()) {
                throw new ServiceException("判定条件不能重复");
            }
            //附加信息
            List<ItemExtInfo> extInfos = modelCmd.getItemExtInfos();
            if(!CollectionUtils.isEmpty(extInfos)){
                List<String> extGroups = extInfos.stream().map(x->x.getItemExtName()).distinct().collect(Collectors.toList());
                Assert.isNotTrue(extInfos.size() != extGroups.size(),"附加信息分组不能重复", Level.INFO);
            }
        }

        Long planId = cmd.getPlanId();
        SleuthCheckPlan sleuthCheckPlan = null;
        if ((planId != null && (sleuthCheckPlan = sleuthCheckPlanService.oneByPlanId(planId)).getState() == PlanStateEnum.VALID.getCode())
                || cmd.getPlanNodeSettingId() == null
                || (setting = sleuthCheckPlanNodeSettingService.oneBySettingId(cmd.getPlanNodeSettingId())) == null) {
            cmd.setPlanNodeSettingId(snowflakeHandler.nextId());
            String funcPrefixKey = "";
            if (cmd instanceof PlanNodeSettingModelCmd) {
                funcPrefixKey = RedisKeyEnum.PLAN_NODE_MODEL_SETTING.getFuncPrefixKey();
            } else {
                funcPrefixKey = RedisKeyEnum.PLAN_NODE_ITEM_SETTING.getFuncPrefixKey();
            }
            String key = String.format(funcPrefixKey, cmd.getPlanNodeSettingId());
            CacheUtils.set(key, JsonUtil.toJson(cmd), 6 * 60 * 60 * 1000);
            /*if (setting.getPlanId() != null) {
                SleuthCheckPlan sleuthCheckPlan = sleuthCheckPlanService.oneByPlanId(setting.getPlanId());
                return Pair.of(cmd.getPlanNodeSettingId(), sleuthCheckPlan.getGlobalLock());
            }*/
            return Pair.of(cmd.getPlanNodeSettingId(), cmd.getGlobalLock());
        }

        if (cmd.getGlobalLock() == null) {
            throw new ServiceException("编辑必须要有全局版本号");
        }
        if (sleuthCheckPlan.getGlobalLock().longValue() != cmd.getGlobalLock().longValue()) {
            throw new ServiceException("已经被别人修改了请刷新");
        }

        setting.setUpdateByEnterpriseId(LocalContext.getEid());
        setting.setUpdateByUserId(LocalContext.getUserId());
        setting.setNodeLevel(cmd.getNodeLevel());


        if (cmd instanceof PlanNodeSettingModelCmd) {
            PlanNodeSettingModelCmd modelCmd = (PlanNodeSettingModelCmd) cmd;
            PlanNodeAchievePartyEnum partyEnum = PlanNodeAchievePartyEnum.parseCode(Integer.valueOf(modelCmd.getAchieveParty()));
            setting.setNodeScope(modelCmd.getNodeScope());
            setting.setRuleConfig(JsonUtil.toJsonFilterNull(new PlanNode1Setting(partyEnum.name(),modelCmd.getCheckNodeType())));
            setting.setCheckNodeType(modelCmd.getCheckNodeType());
            setting.setAchieveParty(partyEnum == null ? -1 : partyEnum.getCode());
        } else {
            PlanNodeSettingItemCmd itemCmd = (PlanNodeSettingItemCmd) cmd;
            PlanNode2Setting setting2 = new PlanNode2Setting();
            setting2.setRuleConfigs(itemCmd.getRuleConfigs());
            PlanNodeAchievePartyEnum partyEnum = PlanNodeAchievePartyEnum.parseCode(Integer.valueOf(itemCmd.getAchieveParty()));
            setting.setAchieveParty(partyEnum == null ? -1 : partyEnum.getCode());
            //附加信息
            setting2.setItemExtInfos(itemCmd.getItemExtInfos());
            setting2.setDetectSourceType(itemCmd.getDetectSourceType());
            setting2.setIotScene(itemCmd.getIotScene());
            setting2.setIotSceneName(itemCmd.getIotSceneName());
            setting2.setRequired(itemCmd.getRequired());
            setting.setRuleConfig(JsonUtil.toJson(setting2));
        }
        setting.setPlanNodeName(cmd.getPlanNodeName());
        setting.setDeleteFlag(YesOrNo._0.getCode());

        sleuthCheckPlanNodeSettingService.update(setting);

        if (sleuthCheckPlanService.updateGlobalLock(setting.getPlanId(), cmd.getGlobalLock()) <= 0) {
            throw new ServiceException("已经被别人修改了请刷新");
        }

        return Pair.of(cmd.getPlanNodeSettingId(), (cmd.getGlobalLock() + 1));
    }

    public PlanNodeSettingCmd view(Long settingId, Integer nodeLevel) {
        SleuthCheckPlanNodeSetting setting = sleuthCheckPlanNodeSettingService.oneBySettingId(settingId);
        if (setting == null) {
            return getRedisSettingInfo(settingId, nodeLevel);
        }
        return build(setting);
    }


    /**
     * planNodeSettingId 配置ID
     * <p>
     * addVersionFlag 是否新增版本 true 新增  false 不是
     * <p>
     * planNodeSettingName 配置名称
     */
    @Transactional
    public SleuthCheckPlanNodeSetting addItemSetting(Long planNodeSettingId, boolean addVersionFlag, String planNodeSettingName, Integer nodeLevel, Long planId, Long planNodeId) {

        logger.info("添加配置节点planNodeSettingId={}开始", planNodeSettingId);


        SleuthCheckPlanNodeSetting setting = sleuthCheckPlanNodeSettingService.oneBySettingId(planNodeSettingId);

        if (setting != null) {
            //如果是新增版本
            if (addVersionFlag) {
                setting.setPlanNodeSettingId(snowflakeHandler.nextId());
                setting.setUpdateByEnterpriseId(LocalContext.getEid());
                setting.setUpdateByUserId(LocalContext.getUserId());
                setting.setNodeLevel(nodeLevel);
                setting.setCreateByUserId(LocalContext.getUserId());
                setting.setCreateByEnterpriseId(LocalContext.getEid());
                setting.setPlanId(planId);
                setting.setPlanNodeId(planNodeId);
                setting.setPlanNodeName(planNodeSettingName);
                sleuthCheckPlanNodeSettingService.insert(setting);
                return setting;
            }
            if (!StringUtil.equals(planNodeSettingName, setting.getPlanNodeName())) {
                setting.setPlanNodeName(planNodeSettingName);
                sleuthCheckPlanNodeSettingService.update(setting);
            }
            return setting;
        }

        PlanNodeSettingCmd cmd = getRedisSettingInfo(planNodeSettingId, nodeLevel);
        //前端bug 导致数据不一致
        SleuthCheckPlanNodeSetting param = new SleuthCheckPlanNodeSetting();
        param.setDeleteFlag(YesOrNo._1.getCode());
        param.setPlanNodeId(planNodeId);
        sleuthCheckPlanNodeSettingService.update(param);

        setting = BeanMapperUtils.copyProperties(cmd, SleuthCheckPlanNodeSetting.class);
        setting.setUpdateByEnterpriseId(LocalContext.getEid());
        setting.setUpdateByUserId(LocalContext.getUserId());
        setting.setNodeLevel(cmd.getNodeLevel());
        setting.setCreateByUserId(LocalContext.getUserId());
        setting.setCreateByEnterpriseId(LocalContext.getEid());
        setting.setPlanId(planId);
        setting.setPlanNodeId(planNodeId);

        if (cmd instanceof PlanNodeSettingModelCmd) {
            PlanNodeSettingModelCmd modelCmd = (PlanNodeSettingModelCmd) cmd;
            PlanNodeAchievePartyEnum partyEnum = PlanNodeAchievePartyEnum.parseCode(modelCmd.getAchieveParty());
            setting.setNodeScope(modelCmd.getNodeScope());
            setting.setRuleConfig(JsonUtil.toJsonFilterNull(new PlanNode1Setting(partyEnum.name(),modelCmd.getCheckNodeType())));
            setting.setCheckNodeType(modelCmd.getCheckNodeType());
            setting.setAchieveParty(modelCmd.getAchieveParty());
        } else {
            PlanNodeSettingItemCmd itemCmd = (PlanNodeSettingItemCmd) cmd;
            PlanNode2Setting setting2 = new PlanNode2Setting();
            setting.setNodeScope(PlanNodeSettingScopeEnum.NON.getCode());
            setting.setCheckNodeType(PlanNodeSettingScopeEnum.NON.getCode());
            setting2.setRuleConfigs(itemCmd.getRuleConfigs());
            setting2.setRequired(itemCmd.getRequired());
            setting2.setIotSceneName(itemCmd.getIotSceneName());
            setting2.setIotScene(itemCmd.getIotScene());
            setting2.setDetectSourceType(itemCmd.getDetectSourceType());
            setting2.setItemExtInfos(itemCmd.getItemExtInfos());
            setting.setRuleConfig(JsonUtil.toJson(setting2));
            setting.setAchieveParty(itemCmd.getAchieveParty());
        }
        setting.setPlanNodeName(planNodeSettingName);
        setting.setDeleteFlag(YesOrNo._0.getCode());
        sleuthCheckPlanNodeSettingService.insert(setting);

        logger.info("添加配置节点planNodeSettingId={}结束", planNodeSettingId);
        return setting;
    }

    @Override
    @Transactional
    public Integer delete(Long planNodeSettingId, Integer nodeLevel, Integer globalLock) {
        SleuthCheckPlanNodeSetting setting = sleuthCheckPlanNodeSettingService.oneBySettingId(planNodeSettingId);
        if (setting == null) {
            String funcPrefixKey = "";
            if (nodeLevel == PlanNodeLevelEnum.LEVEL_1.getLevel()) {
                funcPrefixKey = RedisKeyEnum.PLAN_NODE_MODEL_SETTING.getFuncPrefixKey();
            } else {
                funcPrefixKey = RedisKeyEnum.PLAN_NODE_ITEM_SETTING.getFuncPrefixKey();
            }
            String key = String.format(funcPrefixKey, planNodeSettingId);
            CacheUtils.del(key);
            return globalLock;
        }

        SleuthCheckPlan sleuthCheckPlan = sleuthCheckPlanService.oneByPlanId(setting.getPlanId());
        if (sleuthCheckPlan == null || sleuthCheckPlan.getState() != PlanStateEnum.PRE_VALID.getCode()) {
            return globalLock;
        }
        sleuthCheckPlanNodeSettingService.delete(planNodeSettingId, setting.getPlanNodeId());

        if (sleuthCheckPlanService.updateGlobalLock(setting.getPlanId(), globalLock) <= 0) {
            throw new ServiceException("已经被别人修改了请刷新");
        }
        return globalLock + 1;
    }

    @Override
    public Long tempSettingRedis(SleuthCheckPlanNodeSetting setting) {

        PlanNodeSettingCmd cmd = build(setting);
        cmd.setPlanNodeSettingId(snowflakeHandler.nextId());
        String funcPrefixKey = "";
        if (cmd instanceof PlanNodeSettingModelCmd) {
            funcPrefixKey = RedisKeyEnum.PLAN_NODE_MODEL_SETTING.getFuncPrefixKey();
        } else {
            funcPrefixKey = RedisKeyEnum.PLAN_NODE_ITEM_SETTING.getFuncPrefixKey();
        }
        String key = String.format(funcPrefixKey, cmd.getPlanNodeSettingId());
        CacheUtils.set(key, JsonUtil.toJson(cmd), 6 * 60 * 60 * 1000);
        return cmd.getPlanNodeSettingId();
    }

    private PlanNodeSettingCmd build(SleuthCheckPlanNodeSetting setting) {

        if (setting.getNodeLevel() == PlanNodeLevelEnum.LEVEL_1.getLevel()) {
            PlanNodeSettingModelCmd planNodeSettingModelCmd = BeanMapperUtils.copyProperties(setting, PlanNodeSettingModelCmd.class);
            PlanNode1Setting setting1 = JsonUtil.toBean(setting.getRuleConfig(), PlanNode1Setting.class);
            planNodeSettingModelCmd.setAchieveParty(setting.getAchieveParty());
            return planNodeSettingModelCmd;
        } else {
            PlanNodeSettingItemCmd planNodeSettingItemCmd = BeanMapperUtils.copyProperties(setting, PlanNodeSettingItemCmd.class);
            PlanNode2Setting setting2 = JsonUtil.toBean(setting.getRuleConfig(), PlanNode2Setting.class);
            //获取最新标准项并返回
            List<ItemRuleConfig> ruleConfigs = getRuleConfigs(setting2);
            planNodeSettingItemCmd.setRuleConfigs(ruleConfigs);
            planNodeSettingItemCmd.setDetectSourceType(setting2.getDetectSourceType());
            planNodeSettingItemCmd.setIotScene(setting2.getIotScene());
            planNodeSettingItemCmd.setIotSceneName(setting2.getIotSceneName());
            planNodeSettingItemCmd.setRequired(setting2.getRequired());
            planNodeSettingItemCmd.setAchieveParty(setting.getAchieveParty());
            planNodeSettingItemCmd.setItemExtInfos(setting2.getItemExtInfos());
            return planNodeSettingItemCmd;
        }
    }

    private List<ItemRuleConfig> getRuleConfigs(PlanNode2Setting setting2) {
        List<String> standardItemUniqueCodeList = setting2.getRuleConfigs().stream().filter(a -> a.getStandardItemUniqueCode() != null).map(ItemRuleConfig::getStandardItemUniqueCode).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(standardItemUniqueCodeList)) {
            List<SleuthPlatformStandardItem> standardItemList = standardItemService.selectNewItemList(standardItemUniqueCodeList);
            Map<String, SleuthPlatformStandardItem> itemMap = standardItemList.stream().collect(Collectors.toMap(SleuthPlatformStandardItem::getItemUniqueCode, a -> a));
            setting2.getRuleConfigs().forEach(x -> {
                SleuthPlatformStandardItem item = itemMap.get(x.getStandardItemUniqueCode());
                if (Objects.nonNull(item)) {
                    x.setStandardItemName(item.getItemName());
                    x.setStandardItemId(item.getPlatformStandardItemId());
                    List<String> itemGroups = new ArrayList<>();
                    itemGroups.add(item.getItemGroup());
                    itemGroups.add(item.getItemUniqueCode());
                    x.setItemGroup(itemGroups);
                }
            });
        }
        return setting2.getRuleConfigs();
    }


    private PlanNodeSettingCmd getRedisSettingInfo(Long planNodeSettingId, Integer nodeLevel) {
        String funcPrefixKey = "";
        Object keyStr = null;
        if (nodeLevel == 1) {
            funcPrefixKey = RedisKeyEnum.PLAN_NODE_MODEL_SETTING.getFuncPrefixKey();
            String key = String.format(funcPrefixKey, planNodeSettingId);
            if ((keyStr = CacheUtils.get(key)) == null) {
                return null;
            }
            return JsonUtil.toBean(keyStr.toString(), PlanNodeSettingModelCmd.class);
        } else {
            funcPrefixKey = RedisKeyEnum.PLAN_NODE_ITEM_SETTING.getFuncPrefixKey();
            String key = String.format(funcPrefixKey, planNodeSettingId);
            if ((keyStr = CacheUtils.get(key)) == null) {
                return null;
            }
            return JsonUtil.toBean(keyStr.toString(), PlanNodeSettingItemCmd.class);
        }
    }



    @Override
    public PlanItemNodeInfoBo planSecondItemInfo(Long itemNodeSettingId, Long modelNodeSettingId){
        PlanNodeSettingCmd view = this.view(modelNodeSettingId, PlanNodeLevelEnum.LEVEL_1.getLevel());
        PlanNodeSettingModelBo planNodeSettingModelBo = BeanMapperUtils.copyProperties(view, PlanNodeSettingModelBo.class);
        PlanNodeAchievePartyEnum partyEnum = PlanNodeAchievePartyEnum.parseCode(planNodeSettingModelBo.getAchieveParty());
        planNodeSettingModelBo.setAchievePartyName(partyEnum==null?"":partyEnum.getDesc());
        //项详情
        PlanNodeSettingItemBo planNodeSettingItemBo = null;
        if(itemNodeSettingId!=null&&itemNodeSettingId>0L){
            PlanNodeSettingCmd itemView = this.view(itemNodeSettingId, PlanNodeLevelEnum.LEVEL_2.getLevel());
            planNodeSettingItemBo = BeanMapperUtils.copyProperties(itemView, PlanNodeSettingItemBo.class);
        }

        PlanItemNodeInfoBo planNodeInfoBo = new PlanItemNodeInfoBo();
        planNodeInfoBo.setPlanNodeSettingItemBo(planNodeSettingItemBo);
        planNodeInfoBo.setPlanNodeSettingModelBo(planNodeSettingModelBo);
        return planNodeInfoBo;
    }


}