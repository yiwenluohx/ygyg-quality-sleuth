package cn.ygyg.quality.sleuth.application.task.service.impl;

import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsDto;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.service.api.BlockChainAppService;
import cn.ygyg.quality.sleuth.application.service.api.CheckStatisticsAppService;
import cn.ygyg.quality.sleuth.application.task.dto.*;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.task.rule.ItemRuleClient;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsAttr;
import cn.ygyg.quality.sleuth.core.domain.model.GoodsBatch;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ParamValueCode;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import cn.ygyg.quality.sleuth.core.domain.utils.RedisLock;
import com.google.common.collect.Maps;
import org.apache.commons.compress.utils.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/11 下午6:43
 * @menu
 */
public abstract class AbstractTaskService {


    protected final static Logger logger = LoggerFactory.getLogger(AbstractTaskService.class);


    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;

    @Autowired
    protected QualityTraceHandler qualityTraceHandler;

    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;

    @Autowired
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;

    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private ItemRuleClient itemRuleClient;

    @Autowired
    private SnowflakeHandler snowflakeHandler;

    @Autowired
    private cn.ygyg.quality.sleuth.application.handler.SmsHandler smsHandler;

    @Autowired
    private BrainCheckItemTaskDetailService itemTaskDetailService;

    @Autowired
    private RedisLock redisLock;

    @Autowired
    private BrainCheckItemTaskService itemTaskService;

    @Autowired
    private BlockChainAppService blockChainAppService;

    @Autowired
    private CheckStatisticsAppService checkStatisticsAppService;

    /**
     * 获取实例规则配置
     *
     * @param iotCheckDataMsg 物联网消息数据
     * @return {@link ConfigInfo}
     */
    protected abstract ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg);

    /**
     * 通过过程数据 构建出任务数据
     *
     * @param config        实例规则与检测数据
     * @param doRuleContext 执行规则上下文
     * @param task          任务
     * @param details       任务详情
     * @return
     */
    protected abstract ItemTaskInfo build(ConfigInfo config, DoRuleContext doRuleContext, BrainCheckItemTask task, List<ItemExecuteRuleDetail> details);

    /**
     * 每个子类对应的 各个场景环节
     *
     * @return
     */
    protected abstract CheckNodeTypeEnum getCheckNodeTypeEnumService();


    /**
     * 处理创建任务
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected void processTaskInfos(List<ItemTaskInfo> itemTaskInfos) {

    }


    /**
     * 创建任务主流程
     *
     * @param iotCheckDataMsg
     * @return
     */
    public List<ItemTaskInfo> createTask(DataMsg iotCheckDataMsg) {
        /******* 创建规则与数据信息 ***/
        ConfigInfo config = getItemRuleConfig(iotCheckDataMsg);
        config.setIotCheckDataMsg(iotCheckDataMsg);
        /******* 创建任务 ***/
        List<ItemTaskInfo> task = createTask(config);
        /******* 任务后处理 ***/
        processTaskInfos(task);
        return task;
    }

    /**
     * 插入持久层逻辑
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Transactional
    public void intoDb(List<ItemTaskInfo> taskInfos, IntoDbDto intoDbDto, CheckKeyTypeEnum checkKeyTypeEnum) {
        Set<String> recheckCodeUpdateLatest = intoDbDto.getRecheckCodeUpdateLatest();

        if (recheckCodeUpdateLatest.size() > 0) {
            itemTaskService.updateRecheckCodeUpdateLatest(recheckCodeUpdateLatest);
        }

        List<BrainCheckItemTask> intoTask = intoDbDto.getIntoTask();
        List<BrainCheckItemTaskDetail> intoTaskDetail = intoDbDto.getIntoTaskDetail();
        /******* 插入消息 ***/
        if (intoTask.size() != 0) {
            logger.warn("creat_task_info={}", JsonUtil.toJson(intoTask));
            logger.warn("creat_task_detail_info={}", JsonUtil.toJson(intoTaskDetail));
            logger.warn("delete_info={}", JsonUtil.toJson(intoTaskDetail));
            itemTaskService.insertList(intoTask);
            itemTaskDetailService.insertList(intoTaskDetail);
        }
        /******* 删除 ***/
        List<Long> deleteTask = intoDbDto.getDeleteTask();
        if (deleteTask.size() > 0) {
            itemTaskService.deleteLogicBatchTask(deleteTask);
            itemTaskDetailService.deleteLogicBatchTask(deleteTask);
        }
        /******* 上链 ***/
        blockChainAppService.handleBlockChains(taskInfos);

        /**完整度统计*/
        if (intoTask.size() > 0) {
            Map<Long, List<BrainCheckItemTask>> data = intoTask.stream().collect(Collectors.groupingBy(BrainCheckItemTask::getProjectId));
            data.forEach((Long projectId,List<BrainCheckItemTask> brainCheckItemTasks)->{
                CheckStatisticsDto checkStatisticsDto = new CheckStatisticsDto();
                checkStatisticsDto.setBatchNo(brainCheckItemTasks.get(0).getBatchNo());
                checkStatisticsDto.setEnterpriseId(brainCheckItemTasks.get(0).getEnterpriseId());
                checkStatisticsDto.setCategoryUniqueCode(brainCheckItemTasks.get(0).getCategoryUniqueCode());
                checkStatisticsDto.setTaskList(brainCheckItemTasks);
                checkStatisticsDto.setProjectId(projectId);
                checkStatisticsAppService.handleCheckStatistics(checkStatisticsDto);
            });
        }
    }


    /**
     * 具体创建任务实现方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected final List<ItemTaskInfo> createTask(ConfigInfo config) {
        /******* 消息 ***/
        IotCheckDataMsg iotCheckDataMsg = (IotCheckDataMsg) config.getIotCheckDataMsg();
        /******* 实例配置 ***/
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = config.getProjectGroup();
       // logger.info("list_ql_express13_{}",JsonUtil.toJson(projectGroup));
        /******* 检测值 ***/
        Map<String, List<IotCheckResult>> checkCodeValueDic = config.getCheckCodeValueDic();
        /******* 计划本地缓存 ***/
        Map<String, List<String>> cacheJhCodeValueDic = Maps.newHashMap();
        /******* 商品本地缓存 ***/
        Map<String, GoodsAttr> cacheGoodAttrDic = Maps.newHashMap();
        /******* 执行规则上下文 ***/
        DoRuleContext doRuleContext = DoRuleContext.build(getCheckNodeTypeEnumService(), config.getIotCheckDataMsg(), checkCodeValueDic, (t) -> findGoodsAttr(t, cacheGoodAttrDic), (s, t) -> productionPlanInfo(s, t, cacheJhCodeValueDic));
        ArrayList<ItemTaskInfo> tasks = Lists.newArrayList();
        for (Long projectId : projectGroup.keySet()) {
            //多个检测项
            List<ProductionProjectItemRuleBo> itemCheckRules = projectGroup.get(projectId);
            //质检项维度
            Map<String, List<ProductionProjectItemRuleBo>> itemGroup = itemCheckRules.stream().collect(Collectors.groupingBy(it -> it.getProductionBatchId() + "|" + it.getProjectNodeSettingId()));

            /**一个项 是外层循环**/
            for (List<ProductionProjectItemRuleBo> rules : itemGroup.values()) {
              //  logger.info("list_ql_express14_{}",JsonUtil.toJson(rules));
                List<ItemExecuteRuleDetail> details = Lists.newArrayList();
                for (ProductionProjectItemRuleBo itemRule : rules) {
                    try {
                        /******* 执行规则 ***/
                        details.add(doRule(itemRule, doRuleContext));
                    } catch (Exception e) {
                        logger.warn("执行项规则失败,projectId={},ruleId={},", projectId, itemRule.getProjectItemRuleId(), e);
                        ItemTaskInfo taskInfo = new ItemTaskInfo();
                        taskInfo.setTask(createTaskBaseInfo(rules.get(0), iotCheckDataMsg));
                        taskInfo.setThrowable(e);
                        tasks.add(taskInfo);
                        break;
                    }
                }
                /******* 数量一致认为检测完毕 ***/
                if (details.size() == rules.size()) {
                    tasks.add(build(config, doRuleContext, createTaskBaseInfo(rules.get(0), iotCheckDataMsg), details));
                }
            }
        }
        return tasks;
    }

    /**
     * 任务状态构建统一方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected void buildStatus(List<ItemExecuteRuleDetail> details, BrainCheckItemTask task) {
        task.setResultCode(ItemResultCodeEnum.compute(details.stream().map(it -> it.getResultCode()).collect(Collectors.toList())).getCode());
        if (task.getResultCode() == ItemResultCodeEnum.UNQUALIFIED.getCode() || task.getResultCode() == ItemResultCodeEnum.INVALID.getCode()) {
            task.setDisposeCode(DisposeStateEnum.NOT_HANDLE.getCode());
        }
    }

    /**
     * 构建扩展信息结果方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected void buildExtInfo(ConfigInfo configInfo, BrainCheckItemTask task) {
        Map<Long, List<ItemExtInfo>> extDic = configInfo.getExtDic();
        Map<String, List<IotCheckResult>> checkCodeExtValueDic = configInfo.getCheckCodeExtValueDic();
        Map<String, List<IotCheckResult>> checkCodeValueDic = configInfo.getCheckCodeValueDic();
        if (!extDic.isEmpty()) {
            List<ItemExtInfo> itemExtInfos = extDic.get(task.getProjectNodeSettingId());
            if (!CollectionUtils.isEmpty(itemExtInfos)) {
                for (ItemExtInfo itemExtInfo : itemExtInfos) {
                    for (ItemExtInfo.ItemInfo itemInfo : itemExtInfo.getItemInfos()) {
                        List<IotCheckResult> iotExtCheckResults = checkCodeExtValueDic.get(itemInfo.getqCode());
                        if (!CollectionUtils.isEmpty(iotExtCheckResults)) {
                            itemInfo.setValue(iotExtCheckResults.get(0).getValue());
                        } else {
                            List<IotCheckResult> iotCheckResults = checkCodeValueDic.get(itemInfo.getqCode());
                            if (!CollectionUtils.isEmpty(iotCheckResults)) {
                                itemInfo.setValue(iotCheckResults.get(0).getValue());
                            }
                        }
                    }
                }
                task.setExtInfo(JsonUtil.toJson(itemExtInfos));
            }
        }
    }


    /**
     * 构建ext信息
     *
     * @param configInfo 配置信息
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected void buildExtInfo(ConfigInfo configInfo) {
        IotCheckDataMsg iotCheckDataMsg = (IotCheckDataMsg) configInfo.getIotCheckDataMsg();
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = configInfo.getProjectGroup();
        List<Long> projectNodeSettingId = projectGroup.values().stream().flatMap(Collection::stream).map(it -> it.getProjectNodeSettingId()).distinct().collect(Collectors.toList());

        Map<Long, List<ItemExtInfo>> result = projectNodeSettingService.getItemExtInfoBySettingIds(projectNodeSettingId);
        if (result.isEmpty()) {
            logger.warn("createOperateEvent_未查询到附检信息{}", iotCheckDataMsg.getCheckKeyValue());
            return;
        }
        configInfo.setExtDic(result);
        List<String> extQCode = result.values().stream().flatMap(Collection::stream).map(it -> it.getItemInfos()).flatMap(Collection::stream).map(it -> it.getqCode()).distinct().collect(Collectors.toList());
        List<IotCheckResult> iotCheckResults = bigDataSleuthHandler.queryCheckResult(iotCheckDataMsg.getCategoryCode(), extQCode, iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCheckKeyType(), iotCheckDataMsg.getCheckKeyValue(), iotCheckDataMsg.getUuid());
        if (CollectionUtils.isEmpty(iotCheckResults)) {
            configInfo.setCheckCodeExtValueDic(new HashMap());
        } else {
            Map<String, List<IotCheckResult>> checkCodeValueDic = iotCheckResults.stream().collect(Collectors.groupingBy(it -> it.getCheckCode()));
            configInfo.setCheckCodeExtValueDic(checkCodeValueDic);
        }
    }


    /**
     * 获取执行规则相关信息
     *
     * @param iotCheckDataMsg
     * @param goodsBatches
     * @return
     */
    protected ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg, List<GoodsBatch> goodsBatches, Integer checkNodeType) {

        //通过实例 企业 类目 过滤出 执行项 规则
        logger.info("goodsBatches={}", JsonUtil.toJson(goodsBatches));
        List<ProductionProjectItemRuleBo> checkProjectItemRules = projectItemRuleService.findExecuteRule(iotCheckDataMsg.getEnterpriseId(),
                goodsBatches, iotCheckDataMsg.getCategoryCode(),
                CheckKeyTypeEnum.ofNodeSettingScopes(iotCheckDataMsg.getCheckKeyType()), PlanNodeItemRuleConditionEnum.scCondition, null, checkNodeType);
        //logger.info("list_ql_express11_{}",JsonUtil.toJson(checkProjectItemRules));

        if (CollectionUtils.isEmpty(checkProjectItemRules)) {
            logger.warn("未找到配置信息,batchNos={}", JsonUtil.toJson(goodsBatches));
            String key = String.format(RedisKeyEnum.WARNING_CHECK_LOCK.getFuncPrefixKey(), iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCategoryCode());
            redisLock.syncWaitHandle(key, () -> {
                sendWarning(iotCheckDataMsg);
                return 1;
            }, "发送短信等待");

            throw new EventException(EventException.code_not_setting, String.format("未找到配置信息,batchNos=%s", JsonUtil.toJson(goodsBatches)));
        }
        ConfigInfo configInfo = buildCheckValueData(checkProjectItemRules, iotCheckDataMsg);
        return configInfo;
    }

    /**
     * 构建检测值数据
     *
     * @param checkProjectItemRules 检查项目项规则
     * @param iotCheckDataMsg       物联网检查数据
     * @return {@link ConfigInfo}
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected ConfigInfo buildCheckValueData(List<ProductionProjectItemRuleBo> checkProjectItemRules, DataMsg iotCheckDataMsg) {
        ConfigInfo configInfo = new ConfigInfo();
        configInfo.setIotCheckDataMsg(iotCheckDataMsg);
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = checkProjectItemRules.stream().collect(Collectors.groupingBy(it -> it.getProjectId()));
        List<String> allBigDataValueCodes = findAllBigDataValueCode(checkProjectItemRules);


        List<IotCheckResult> iotCheckResults = bigDataSleuthHandler.queryCheckResult(iotCheckDataMsg.getCategoryCode(), allBigDataValueCodes, iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCheckKeyType(), iotCheckDataMsg.getCheckKeyValue(), iotCheckDataMsg.getUuid());
        if (CollectionUtils.isEmpty(iotCheckResults)) {
            configInfo.setCheckCodeValueDic(new HashMap());
            configInfo.setProjectGroup(projectGroup);
            return configInfo;
        }

        /******* 通过uuid过滤重复已检测项 ***/
        List<String> useUUId = findUseUUId(iotCheckResults);
        List<IotCheckResult> notUseIotCheckResults = iotCheckResults.stream().filter(it -> !useUUId.contains(it.getId())).collect(Collectors.toList());
        Map<String, List<IotCheckResult>> checkCodeValueDic = notUseIotCheckResults.stream().collect(Collectors.groupingBy(it -> it.getCheckCode()));
        logger.info("过滤data_ID:{}", useUUId);
        configInfo.setCheckCodeValueDic(checkCodeValueDic);

        //logger.info("list_ql_express12_{}",JsonUtil.toJson(projectGroup));

        configInfo.setProjectGroup(projectGroup);
        buildExtInfo(configInfo);
        return configInfo;
    }

    /**
     * 通过uuid过滤重复已检测项
     *
     * @param iotCheckResults 物联网检查结果
     * @return {@link List}<{@link String}>
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected List<String> findUseUUId(List<IotCheckResult> iotCheckResults) {
        //查询已经使用过的数据
        List<BrainCheckItemTaskDetail> taskDetails = itemTaskDetailService.listByDataUUIds(iotCheckResults.stream().map(it -> it.getId()).distinct().collect(Collectors.toList()));
        List<String> useUUId = taskDetails.stream().map(it -> it.getDataUuid()).collect(Collectors.toList());
        return useUUId;
    }


    /**
     * 没有实例 发送提醒
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    private void sendWarning(DataMsg iotCheckDataMsg) {
        if (CollectionUtils.isEmpty(StringUtil.getWarningPhones())) {
            return;
        }
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(iotCheckDataMsg.getCategoryCode());
        String categoryName = categoryBaseBo.getCategoryName();
        String warning = String.format("%s,类目:%s,数据未匹配到相关的实例数据,数据uuid为%s", iotCheckDataMsg.getCompanyName(), categoryName, iotCheckDataMsg.getUuid());
        String key = String.format(RedisKeyEnum.WARNING_CHECK.getFuncPrefixKey(), iotCheckDataMsg.getEnterpriseId(), iotCheckDataMsg.getCategoryCode());
        if (CacheUtils.get(key) != null) {
            return;
        }

        CacheUtils.set(key, 1, 1 * 1000 * 60 * 60 * 12);
        smsHandler.sendSmsMessageDirect(StringUtil.getWarningPhones(), warning);
    }

    /**
     * 执行规则
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected ItemExecuteRuleDetail doRule(ProductionProjectItemRuleBo itemRule, DoRuleContext doRuleContext) {
        doRuleContext.setItemRule(itemRule);
        //logger.info("list_ql_express15_{}",JsonUtil.toJson(itemRule));
        doRuleContext.setTraceInfo(new ItemExecuteRuleDetail());
        doRuleContext.getTraceInfo().setMessageUuId(doRuleContext.getIotCheckDataMsg().getUuid());
        itemRuleClient.doRule(doRuleContext);
        return doRuleContext.getTraceInfo();
    }


    /**
     * 构建检测项详情信息
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected BrainCheckItemTaskDetail createTaskDetailBaseInfo(BrainCheckItemTask task, ItemExecuteRuleDetail detail) {
        BrainCheckItemTaskDetail taskDetail = new BrainCheckItemTaskDetail();
        taskDetail.setItemTaskId(task.getItemTaskId());
        taskDetail.setItemTaskDetailId(snowflakeHandler.nextId());
        taskDetail.setProjectItemRuleId(detail.getProjectItemRuleId());
        taskDetail.setDataUuid(detail.getDataUuid());
        taskDetail.setMessageUuid(task.getMessageUuid());
        taskDetail.setExecuteExpress(detail.getExecuteExpress());
        taskDetail.setRuleConfig(detail.getRuleConfig());
        taskDetail.setActualValue(detail.getActualValue());
        taskDetail.setPlanValue(detail.getPlanValue());
        taskDetail.setItemRuleName(detail.getItemRuleName());
        taskDetail.setBizCode(detail.getqCode());
        taskDetail.setIpAddress(detail.getIpAddress());
        taskDetail.setMacCode(detail.getMacCode());
        taskDetail.setResultCode(detail.getResultCode().getCode());
        taskDetail.setIotCheckTime(detail.getIotCheckTime());
        taskDetail.setItemRuleCondition(detail.getRuleConditionCode());
        taskDetail.setDetectSourceType(detail.getDetectSourceType());
        taskDetail.setDeleteFlag(YesOrNo._0.getCode());
        taskDetail.setCreateByUserId(0L);
        taskDetail.setUpdateByUserId(0L);
        taskDetail.setCreateByEnterpriseId(0L);
        taskDetail.setUpdateByEnterpriseId(0L);
        return taskDetail;
    }

    /**
     * 构建质检项信息
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected BrainCheckItemTask createTaskBaseInfo(ProductionProjectItemRuleBo itemRule, IotCheckDataMsg iotCheckDataMsg) {
        BrainCheckItemTask task = new BrainCheckItemTask();
        task.setItemTaskId(snowflakeHandler.nextId());
        task.setProjectId(itemRule.getProjectId());
        task.setProductionBatchId(itemRule.getProductionBatchId());
        task.setProjectNodeSettingId(itemRule.getProjectNodeSettingId());
        task.setCategoryUniqueCode(itemRule.getCategoryUniqueCode());
        task.setScopeType(itemRule.getNodeScope());
        task.setItemName(itemRule.getItemName());
        task.setParentNoteNames(itemRule.getParentNoteNames());
        task.setEnterpriseId(iotCheckDataMsg.getEnterpriseId());
        task.setEnterpriseName(iotCheckDataMsg.getCompanyName());
        task.setMessageUuid(iotCheckDataMsg.getUuid());
        task.setDisposeCode(0);
        task.setReadFlag(0);
        task.setBatchNo(itemRule.getBatchNo());
        task.setGoodsName(itemRule.getGoodsName());
        task.setGoodsCode(itemRule.getGoodsCode());
        task.setDeleteFlag(YesOrNo._0.getCode());
        task.setCreateByUserId(0L);
        task.setUpdateByUserId(0L);
        task.setCreateByEnterpriseId(0L);
        task.setUpdateByEnterpriseId(0L);
        task.setDisposeInfoId(0L);
        task.setDisposeResultType(-1);
        task.setDisposeResult(-1);
        /**都在下层实现*/
      /*  task.setGoodsCode();
        task.setGoodsName();
        task.setEnnCode();
        task.setSnCode();
        task.setBatchNo();
        task.setRawMaterialBatchNo();
        task.setRecheckCount();
        task.setIotCheckTime();
        task.setResultCode();*/

        return task;
    }


    /**
     * 查询商品主数据信息
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected GoodsAttr findGoodsAttr(String goodsCode, Map<String, GoodsAttr> cacheGoodAttrDic) {
        GoodsAttr goodsAttrCache = cacheGoodAttrDic.get(goodsCode);
        if (goodsAttrCache != null) {
            return goodsAttrCache;
        }
        GoodsAttr goodsAttr = new GoodsAttr();
        try {
            //2.商品查询
            goodsAttr = goodsDataHandler.selectMainAttrList(goodsCode);
            if (goodsAttr == null) {
                logger.error("createEvent_查询不到商品属性值信息goodsCode={}", goodsCode);
                goodsAttr = new GoodsAttr();
            }
        } catch (Exception e) {
            logger.error("createEvent_查询不到商品属性值信息goodsCode={}", goodsCode, e);
        }
        cacheGoodAttrDic.put(goodsCode, goodsAttr);
        return goodsAttr;
    }

    /**
     * 查询实例中心所有检测项Code
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected List<String> findAllBigDataValueCode(List<ProductionProjectItemRuleBo> checkProjectItemRules) {
        return checkProjectItemRules.stream().filter(it -> PlanNodeItemRuleConditionEnum.scCondition.contains(it.getItemRuleCondition()))
                .map(it -> JsonUtil.toBean(it.getRuleConfig(), ParamValueCode.class).getSzValueCode())
                .distinct().collect(Collectors.toList());
    }


    /**
     * 查询生产计划信息
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    protected List<String> productionPlanInfo(Long batchId, String optCode, Map<String, List<String>> cache) {
        List<String> results = cache.get(batchId + "|" + optCode);
        if (results != null) {
            return results;
        }

        List<String> strings = qualityTraceHandler.productionPlanInfo(batchId, optCode);
        cache.put(batchId + "|" + optCode, strings == null ? Lists.newArrayList() : strings);
        return strings;
    }


}
