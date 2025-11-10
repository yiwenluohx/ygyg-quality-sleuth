package cn.ygyg.quality.sleuth.application.task.service.impl;

import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.MailHandler;
import cn.ygyg.quality.sleuth.application.handler.SmsHandler;
import cn.ygyg.quality.sleuth.application.model.UserInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.task.dto.*;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.MessageErrorUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import com.alibaba.fastjson.JSONPath;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class EventTaskServiceImpl implements EventTaskService {

    private final static Logger logger = LoggerFactory.getLogger(EventTaskServiceImpl.class);

    @Autowired
    private BrainCheckMessageService brainCheckMessageService;

    @Autowired
    private Map<String, AbstractTaskService> absTaskServiceMap;

    @Autowired
    private SnowflakeHandler snowflakeHandler;


    @Autowired
    private SleuthCheckWarningConfigService warningConfigService;

    @Autowired //防止事务失效
    private EventTaskService eventTaskService;

    @Autowired
    private SmsHandler smsHandler;

    @Autowired
    private MailHandler mailHandler;

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Autowired
    private SleuthCheckProjectService projectService;


    @Autowired
    private BrainCheckMessageService messageService;
    @Resource
    private AbstractTaskService ennCodeTaskService;

    @Autowired
    private BrainCheckItemTaskDetailService itemTaskDetailService;

    @Autowired
    private BrainCheckItemTaskService itemTaskService;

    @Autowired
    private OperateCheckMessageService operateCheckMessageService;



    @Override
    public void createTask(IotCheckDataMsg iotCheckDataMsg) {
        logger.info("开始创建任务:{}", JsonUtil.toJson(iotCheckDataMsg));
        Throwable e1 = null;
        LogInfo log = null;
        CheckKeyTypeEnum checkKeyTypeEnum = CheckKeyTypeEnum.ofCode(iotCheckDataMsg.getCheckKeyType());
        try {
            //截取域名
            if (CheckKeyTypeEnum.ennCodeList.contains(checkKeyTypeEnum.getCode())) {
                iotCheckDataMsg.setCheckKeyValue(StringUtil.replaceEnnCode(iotCheckDataMsg.getCheckKeyValue()));
            }
            List<ItemTaskInfo> task = absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).createTask(iotCheckDataMsg);
            log = eventTaskService.buildLogInfo(task);
            absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).intoDb(task, log.getIntoDbDto(), checkKeyTypeEnum);
            notify(task, checkKeyTypeEnum);

        } catch (Exception e) {
            logger.error("创建任务_执行失败", e);
            e1 = e;
        }
        log(iotCheckDataMsg, e1, log);
    }


    public void createNotIotTask(ProductionBatchDataMsg productionBatchDataMsg) {
        logger.info("开始notIot创建任务:{}", JsonUtil.toJson(productionBatchDataMsg));
        try {
            List<ItemTaskInfo> task = absTaskServiceMap.get(CheckKeyTypeEnum.NOT_IOT_PRODUCTION_BATCH.getDoServiceName()).createTask(productionBatchDataMsg);
            LogInfo logInfo = eventTaskService.buildLogInfo(task);
            absTaskServiceMap.get(CheckKeyTypeEnum.NOT_IOT_PRODUCTION_BATCH.getDoServiceName()).intoDb(task, logInfo.getIntoDbDto(), CheckKeyTypeEnum.NOT_IOT_PRODUCTION_BATCH);
            notify(task, CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER);
        } catch (Exception e) {
            logger.error("创建任务_iot执行失败", e);
        }

    }

    @Override
    public void createOperateTask(OperateCheckDataMsg operateCheckDataMsg) {
        logger.info("开始运营数据创建任务:{}", JsonUtil.toJson(operateCheckDataMsg));
        Throwable e1 = null;
        LogInfo logInfo = null;
        try {
            if (!CollectionUtils.isEmpty(operateCheckDataMsg.getCheckPointData())) {
                operateCheckDataMsg.setCheckKeyType(CheckKeyTypeEnum.OPERATE_BODY.getCode());
            }
            if (StringUtils.isEmpty(operateCheckDataMsg.getUuid())) {
                operateCheckDataMsg.setUuid(snowflakeHandler.nextId() + "");
            }
            CheckKeyTypeEnum checkKeyTypeEnum = CheckKeyTypeEnum.ofCode(operateCheckDataMsg.getCheckKeyType());
            List<ItemTaskInfo> task = absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).createTask(operateCheckDataMsg);
            logInfo = eventTaskService.buildLogInfo(task);
            absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).intoDb(task, logInfo.getIntoDbDto(), checkKeyTypeEnum);
            notify(task, CheckKeyTypeEnum.ENN_CODE);
        } catch (Exception e) {
            if(e instanceof ServiceException){
                logger.warn("创建运营数据执行失败", e);
            }else {
                logger.error("创建运营数据执行失败", e);
            }
            e1 = e;
        }
        logMongo(operateCheckDataMsg, e1, logInfo, false);
    }

    @Override
    public void createOperateTaskTest(OperateCheckDataMsg operateCheckDataMsg, boolean del) {

        logger.info("开始运营数据创建任务测试:{}", JsonUtil.toJson(operateCheckDataMsg));
        //先删除 uuid
        if (del) {
            operateCheckMessageService.deleteTask(operateCheckDataMsg.getUuid());
        }
        Throwable e1 = null;
        LogInfo logInfo = null;
        try {
            if (!CollectionUtils.isEmpty(operateCheckDataMsg.getCheckPointData())) {
                operateCheckDataMsg.setCheckKeyType(CheckKeyTypeEnum.OPERATE_BODY.getCode());
            }
            CheckKeyTypeEnum checkKeyTypeEnum = CheckKeyTypeEnum.ofCode(operateCheckDataMsg.getCheckKeyType());
            List<ItemTaskInfo> task = absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).createTask(operateCheckDataMsg);
            logInfo = eventTaskService.buildLogInfo(task);
            absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).intoDb(task, logInfo.getIntoDbDto(), checkKeyTypeEnum);
            notify(task, CheckKeyTypeEnum.ENN_CODE);
        } catch (Exception e) {
            logger.error("创建运营数据执行失败测试", e);
            e1 = e;
        }
        logMongo(operateCheckDataMsg, e1, logInfo, true);
    }

    private void logMongo(OperateCheckDataMsg operateCheckDataMsg, Throwable e, LogInfo log, Boolean testFlag) {
        OperateCheckMessage message = new OperateCheckMessage();
        message.setCheckMessageId(snowflakeHandler.nextId());
        message.setCategoryUniqueCode(operateCheckDataMsg.getCategoryCode());
        message.setEnterpriseId(operateCheckDataMsg.getEnterpriseId());
        message.setCompanyName(operateCheckDataMsg.getCompanyName());
        message.setCheckKeyValue(operateCheckDataMsg.getCheckKeyValue());
        message.setCheckKeyType(operateCheckDataMsg.getCheckKeyType());
        message.setMsgEnterpriseId(operateCheckDataMsg.getMsgEnterpriseId());
        message.setSuccessFlag(SuccessFlagEnum.SUCCESS.getCode());
        if (!CollectionUtils.isEmpty(operateCheckDataMsg.getCheckPointData())) {
            message.setMessage(JsonUtil.toJson(operateCheckDataMsg));
        }
        message.setUuid(operateCheckDataMsg.getUuid());
        message.setJobCount(0);
        if (e != null) {
            message.setErrorMsg(MessageErrorUtil.cutStackInfo(e, 5000));
            message.setSuccessFlag(SuccessFlagEnum.FAIL_ERROR.getCode());
            if (e instanceof EventException) {
                if (((EventException) e).getErrorCode().equals(EventException.code_not_setting)) {
                    message.setSuccessFlag(SuccessFlagEnum.FAIL_SETTING.getCode());
                } else if (((EventException) e).getErrorCode().equals(EventException.not_enn_code)) {
                    message.setSuccessFlag(SuccessFlagEnum.FAIL_ENNCODE.getCode());
                }

            }
        } else {
            message.setErrorMsg(JsonUtil.toJson(log));
            if (CollectionUtils.isEmpty(log.getSuccessTaskId())) {
                message.setSuccessFlag(SuccessFlagEnum.FAIL_ITEM.getCode());
            }
        }
        if (testFlag) {
            message.setDeleteFlag(YesOrNo._1.getCode());
        } else {
            message.setDeleteFlag(YesOrNo._0.getCode());
        }
        operateCheckMessageService.insert(message);
    }

    @Override
    public void repairTask(BrainCheckMessage message) {
        message.setErrorMsg(null);
        logger.info("补偿创建任务:{}", JsonUtil.toJson(message));
        IotCheckDataMsg msg = new IotCheckDataMsg();
        msg.setCategoryCode(message.getCategoryUniqueCode());
        msg.setCheckKeyType(message.getCheckKeyType());
        msg.setCheckKeyValue(message.getCheckKeyValue());
        msg.setCompanyName(message.getCompanyName());
        msg.setEnterpriseId(message.getEnterpriseId());
        msg.setUuid(message.getUuid());
        Throwable e1 = null;
        LogInfo log = null;
        try {
            CheckKeyTypeEnum checkKeyTypeEnum = CheckKeyTypeEnum.ofCode(msg.getCheckKeyType());
            List<ItemTaskInfo> task = absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).createTask(msg);
            log = eventTaskService.buildLogInfo(task);
            absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).intoDb(task, log.getIntoDbDto(), checkKeyTypeEnum);
            notify(task, checkKeyTypeEnum);
        } catch (Exception e) {
            if(e instanceof ServiceException){
                logger.warn("补偿任务_执行失败", e);
            }else {
                logger.error("补偿任务_执行失败", e);
            }
            e1 = e;
        }
        repairLog(msg, e1, log, message);
    }

    private void notify(List<ItemTaskInfo> task, CheckKeyTypeEnum checkKeyTypeEnum) {

        List<BrainCheckItemTask> tasks = task.stream()
                .filter(it -> it.getThrowable() == null
                        && it.getTask().getResultCode() == ItemResultCodeEnum.UNQUALIFIED.getCode())
                .map(it -> it.getTask())
                .collect(Collectors.toList());
        if (tasks.isEmpty()) {
            return;
        }

        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(tasks.get(0).getCategoryUniqueCode());
        String categoryName = categoryBaseBo == null ? "" : categoryBaseBo.getCategoryName();
        Map<Long, List<BrainCheckItemTask>> collect = tasks.stream().collect(Collectors.groupingBy(it -> it.getProjectId()));

        collect.forEach((k, v) -> {
            notifyByProject(v, checkKeyTypeEnum, categoryName);
        });

    }

    @Override
    public void createTaskTest(IotCheckDataMsg iotCheckDataMsg) {
        logger.info("开始创建任务:{}", JsonUtil.toJson(iotCheckDataMsg));
        Throwable e1 = null;
        LogInfo log = null;
        try {
            CheckKeyTypeEnum checkKeyTypeEnum = CheckKeyTypeEnum.ofCode(iotCheckDataMsg.getCheckKeyType());
            List<ItemTaskInfo> task = absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).createTask(iotCheckDataMsg);
            log = eventTaskService.buildLogInfo(task);
            absTaskServiceMap.get(checkKeyTypeEnum.getDoServiceName()).intoDb(task, log.getIntoDbDto(), checkKeyTypeEnum);
        } catch (Exception e) {
            logger.error("创建任务_执行失败", e);
            e1 = e;
        }
        log(iotCheckDataMsg, e1, log, true, null);
    }

    @Override
    public void repairInvalid(Long productionBatchId) {

        //1.先查询 无效 sc vs jh 值数据
        List<BrainCheckItemTaskDetail> taskDetails = itemTaskDetailService.findRepairInvalid(productionBatchId);
        Map<String, List<String>> cache = Maps.newHashMap();

        Map<String, List<BrainCheckItemTaskDetail>> collect = taskDetails.stream().collect(Collectors.groupingBy(it -> it.getMessageUuid()));

        ArrayList<String> delMessages = Lists.newArrayList();

        for (String key : collect.keySet()) {
            List<BrainCheckItemTaskDetail> details = collect.get(key);
            int flag = 0;
            logger.info("repairInvalid-{}", details.stream().map(it -> it.getItemTaskDetailId()).collect(Collectors.toList()));
            for (BrainCheckItemTaskDetail detail : details) {
                try {
                    if (StringUtils.isNotEmpty(detail.getActualValue()) && StringUtils.isEmpty(detail.getPlanValue()) && flag == 0) {
                        String jhValueCode = JSONPath.read(detail.getRuleConfig(), "$.jhValueCode", String.class);
                        List<String> strings = ennCodeTaskService.productionPlanInfo(productionBatchId, jhValueCode, cache);
                        String strs = org.apache.commons.lang.StringUtils.join(strings, ",");
                        String jhValue = strs == null ? "" : strs;
                        if (StringUtils.isEmpty(jhValue)) {
                            return;
                        }
                        delMessages.add(detail.getMessageUuid());
                        flag = 1;
                    }
                } catch (Exception e) {
                    logger.error("repairInvalid-error-{}", productionBatchId, e);
                }
            }
        }
        logger.info("repairInvalid-delMessages-{}", JsonUtil.toJson(delMessages));
        if (delMessages.size() == 0) {
            return;
        }
        itemTaskService.deleteLogicBatchTaskByUUId(delMessages);
        itemTaskDetailService.deleteLogicBatchTaskByUUId(delMessages);
        for (String uuid : delMessages) {
            BrainCheckMessage param = new BrainCheckMessage();
            param.setUuid(uuid);
            param.setDeleteFlag(YesOrNo._0.getCode());
            BrainCheckMessage message = messageService.selectOne(param);
            eventTaskService.repairTask(message);
        }

    }


    @Override
    public LogInfo buildLogInfo(List<ItemTaskInfo> tasks) {
        LogInfo logInfo = new LogInfo();
        List<Long> successTaskIds = Lists.newArrayList();
        List<LogInfo.ErrorInfo> errorInfo = Lists.newArrayList();

        IntoDbDto intoDbDto = new IntoDbDto();

        logInfo.setSuccessTaskId(successTaskIds);
        logInfo.setErrorInfo(errorInfo);
        logInfo.setIntoDbDto(intoDbDto);

        List<BrainCheckItemTask> intoTask = Lists.newArrayList();
        intoDbDto.setIntoTask(intoTask);

        Map<Long, Map<String, String>> taskExt = Maps.newHashMap();
        intoDbDto.setTaskExt(taskExt);

        List<BrainCheckItemTaskDetail> intoTaskDetail = Lists.newArrayList();
        intoDbDto.setIntoTaskDetail(intoTaskDetail);

        List<Long> deleteTask = Lists.newArrayList();
        intoDbDto.setDeleteTask(deleteTask);

        Set<String> recheckCodeUpdateLatest = Sets.newHashSet();
        intoDbDto.setRecheckCodeUpdateLatest(recheckCodeUpdateLatest);

        for (ItemTaskInfo itemTaskInfo : tasks) {
            if (itemTaskInfo.getThrowable() != null) {
                errorInfo.add(buildErrorLog(itemTaskInfo));
            } else {
                intoTask.add(itemTaskInfo.getTask());
                if (itemTaskInfo.getTaskExt() != null) {
                    taskExt.put(itemTaskInfo.getTask().getItemTaskId(), itemTaskInfo.getTaskExt());
                }
                intoTaskDetail.addAll(itemTaskInfo.getTaskDetails());
                successTaskIds.add(itemTaskInfo.getTask().getItemTaskId());
                if (itemTaskInfo.getDeleteTaskIds() != null) {
                    deleteTask.addAll(itemTaskInfo.getDeleteTaskIds());
                }
                recheckCodeUpdateLatest.addAll(itemTaskInfo.getRecheckCodeUpdateLatest());
            }
        }
        return logInfo;
    }

    LogInfo.ErrorInfo buildErrorLog(ItemTaskInfo itemTaskInfo) {
        LogInfo.ErrorInfo info = new LogInfo.ErrorInfo();
        info.setError(MessageErrorUtil.cutStackInfo(itemTaskInfo.getThrowable(), 200));
        info.setProductionBatchId(itemTaskInfo.getTask().getProductionBatchId());
        info.setProjectId(itemTaskInfo.getTask().getProjectId());
        info.setProjectNodeSettingId(itemTaskInfo.getTask().getProjectNodeSettingId());
        return info;
    }

    void log(IotCheckDataMsg iotCheckDataMsg, Throwable e, LogInfo log) {
        log(iotCheckDataMsg, e, log, false, null);
    }

    void repairLog(IotCheckDataMsg iotCheckDataMsg, Throwable e, LogInfo log, BrainCheckMessage brainCheckMessage) {
        log(iotCheckDataMsg, e, log, false, brainCheckMessage);
    }

    void log(IotCheckDataMsg iotCheckDataMsg, Throwable e, LogInfo log, boolean testFlag, BrainCheckMessage brainCheckMessage) {
        BrainCheckMessage message = new BrainCheckMessage();
        message.setBrainCheckMessageId(snowflakeHandler.nextId());
        message.setCategoryUniqueCode(iotCheckDataMsg.getCategoryCode());
        message.setEnterpriseId(iotCheckDataMsg.getEnterpriseId() == null ? -2L : iotCheckDataMsg.getEnterpriseId());
        message.setCompanyName(iotCheckDataMsg.getCompanyName());
        message.setCheckKeyValue(iotCheckDataMsg.getCheckKeyValue());
        message.setCheckKeyType(iotCheckDataMsg.getCheckKeyType());
        message.setUuid(iotCheckDataMsg.getUuid());
        message.setSuccessFlag(SuccessFlagEnum.SUCCESS.getCode());
        message.setJobCount(0);

        if (e != null) {
            message.setErrorMsg(MessageErrorUtil.cutStackInfo(e, 5000));
            message.setSuccessFlag(SuccessFlagEnum.FAIL_ERROR.getCode());
            if (e instanceof EventException) {
                if (((EventException) e).getErrorCode().equals(EventException.code_not_setting)) {
                    message.setSuccessFlag(SuccessFlagEnum.FAIL_SETTING.getCode());
                } else if (((EventException) e).getErrorCode().equals(EventException.not_enn_code)) {
                    message.setSuccessFlag(SuccessFlagEnum.FAIL_ENNCODE.getCode());
                }

            }
        } else {
            message.setErrorMsg(JsonUtil.toJson(log));
            if (CollectionUtils.isEmpty(log.getSuccessTaskId())) {
                message.setSuccessFlag(SuccessFlagEnum.FAIL_ITEM.getCode());
            }
        }
        if (testFlag) {
            message.setDeleteFlag(YesOrNo._1.getCode());
        } else {
            message.setDeleteFlag(YesOrNo._0.getCode());
        }
        message.setCreateByEnterpriseId(0L);
        message.setCreateByUserId(0L);
        message.setUpdateByEnterpriseId(0L);
        message.setUpdateByUserId(0L);
        if (brainCheckMessage != null) {
            message.setBrainCheckMessageId(brainCheckMessage.getBrainCheckMessageId());
            message.setJobCount(brainCheckMessage.getJobCount() + 1);
            brainCheckMessageService.update(message);
            return;
        }
        brainCheckMessageService.insert(message);
    }


    private void notifyByProject(List<BrainCheckItemTask> tasks, CheckKeyTypeEnum checkKeyTypeEnum, String categoryName) {

        Map<String, List<BrainCheckItemTask>> taskGroup = tasks.stream().collect(Collectors.groupingBy(it -> it.getItemName()));
        SleuthCheckProject byProjectId = projectService.findByProjectId(tasks.get(0).getProjectId());
        SleuthCheckWarningConfig config = new SleuthCheckWarningConfig();
        config.setPlanUniqueCode(byProjectId.getPlanUniqueCode());
        config.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckWarningConfig> sleuthCheckWarningConfigs = warningConfigService.selectList(config);
        if (sleuthCheckWarningConfigs.isEmpty()) {
            return;
        }

        List<SleuthCheckWarningConfig> warningConfigs = sleuthCheckWarningConfigs
                .stream()
                .filter(it -> StringUtils.isNotBlank(it.getWarningWays())
                        && StringUtils.isNotBlank(it.getWarningItemNames())
                        && StringUtils.isNotBlank(it.getWarningObjects()))
                .collect(Collectors.toList());

        for (SleuthCheckWarningConfig checkWarningConfig : warningConfigs) {
            for (String itemName : taskGroup.keySet()) {
                if (checkWarningConfig.getWarningItemNames().contains(itemName)) {
                    List<BrainCheckItemTask> itemTasks = taskGroup.get(itemName);
                    List<UserInfoModel> userInfoModels = JsonUtil.toList(checkWarningConfig.getWarningObjects(), UserInfoModel.class);
                    Map<String, String> stringStringMap = ofParamsMap(checkKeyTypeEnum, itemTasks.get(0), itemName, checkWarningConfig, categoryName);

                    sendNotify(checkKeyTypeEnum, checkWarningConfig.getWarningWays(), userInfoModels, stringStringMap);
                }

            }
        }

    }


    private Map<String, String> ofParamsMap(CheckKeyTypeEnum checkKeyTypeEnum,
                                            BrainCheckItemTask task,
                                            String itemName,
                                            SleuthCheckWarningConfig checkWarningConfig, String categoryName) {
        Map<String, String> paramsMap = Maps.newHashMap();

        if (CheckKeyTypeEnum.ENN_CODE == checkKeyTypeEnum || CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER == checkKeyTypeEnum) {
            paramsMap.put("supplierName", task.getEnterpriseName());
            paramsMap.put("categoryName", categoryName);
            paramsMap.put("batchNo", task.getBatchNo());
            paramsMap.put("itemName", itemName);
            paramsMap.put("resultMessage", WarningLevelEnum.WARNINGLEVEL_MAP.get(checkWarningConfig.getWarningLevel()));
        } else {
            paramsMap.put("supplierName", task.getEnterpriseName());
            paramsMap.put("categoryName", categoryName);
            paramsMap.put("batchNo", task.getRawMaterialBatchNo());
            paramsMap.put("itemName", itemName);
            paramsMap.put("resultMessage", WarningLevelEnum.WARNINGLEVEL_MAP.get(checkWarningConfig.getWarningLevel()));
        }
        return paramsMap;

    }

    private void sendNotify(CheckKeyTypeEnum checkKeyTypeEnum, String warningWays, List<UserInfoModel> userInfoModels, Map<String, String> stringStringMap) {
        List<Long> userIds = userInfoModels.stream().map(it -> it.getUserId()).collect(Collectors.toList());
        if (CheckKeyTypeEnum.ENN_CODE == checkKeyTypeEnum || CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER == checkKeyTypeEnum) {
            if (warningWays.contains(WarningWaysEnum.sms.getWay())) {
                smsHandler.sendSmsByUserIds(SmsTemplateEnum.WARNING_NOTICE_OPERATING, userIds, stringStringMap);
            }
            if (warningWays.contains(WarningWaysEnum.email.getWay())) {
                mailHandler.sendMailByUserIds(MailTemplateEnum.WARNING_NOTICE_OPERATING, userIds, stringStringMap);
            }
        } else {
            if (warningWays.contains(WarningWaysEnum.sms.getWay())) {
                smsHandler.sendSmsByUserIds(SmsTemplateEnum.WARNING_NOTICE_OPERATING_MATERIALS, userIds, stringStringMap);
            }
            if (warningWays.contains(WarningWaysEnum.email.getWay())) {
                mailHandler.sendMailByUserIds(MailTemplateEnum.WARNING_NOTICE_OPERATING_MATERIALS, userIds, stringStringMap);
            }
        }
        logger.info("发送消息的项有:{}", JsonUtil.toJson(stringStringMap));
    }

}
