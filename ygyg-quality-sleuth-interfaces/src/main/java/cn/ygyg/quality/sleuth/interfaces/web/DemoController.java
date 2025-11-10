package cn.ygyg.quality.sleuth.interfaces.web;

import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.core.utils.Resp;
import cn.quality.framework.redis.utils.CacheUtils;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.model.CheckStatisticsDto;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckItemCountCmd;
import cn.ygyg.quality.sleuth.application.service.api.CheckProjectItemRuleAppService;
import cn.ygyg.quality.sleuth.application.service.api.CheckStatisticsAppService;
import cn.ygyg.quality.sleuth.application.service.api.SleuthProjectAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemDetailStatisticsAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.application.task.dto.msg.IotCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import cn.ygyg.quality.sleuth.application.task.kafka.OverOffSetHandler;
import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import cn.ygyg.quality.sleuth.client.param.ProjectProductionParam;
import cn.ygyg.quality.sleuth.client.service.BatchProjectDubboService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.sleuth.core.domain.utils.DistributedLock;
import cn.ygyg.quality.sleuth.interfaces.brain.model.vo.CheckWarnDetailVo;
import cn.ygyg.quality.sleuth.job.*;
import com.google.common.collect.Lists;
import io.swagger.annotations.Api;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.web.bind.annotation.*;
import top.rdfa.framework.biz.ro.RdfaResult;

import javax.annotation.Resource;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/13 上午10:00
 * @menu
 */
@Api(tags = "/test")
@RestController
@RequestMapping("/test")
public class DemoController {

    private final static Logger log = LoggerFactory.getLogger(DemoController.class);

    @Autowired
    private ItemStatisticsAppService itemStatisticsAppService;

    @Autowired
    private ItemDetailStatisticsAppService itemDetailStatisticsAppService;

    @Autowired
    private CheckProjectItemRuleAppService checkProjectItemRuleAppService;

    @Autowired
    private BrainCheckMessageService messageService;

    @Autowired
    private EventTaskService eventTaskService;


    @Autowired
    private BlockChainHandleJob blockChainHandleJob;

    @Autowired
    private EnterpriseHandler enterpriseHandler;
    @Resource
    private BatchProjectDubboService batchProjectDubboService;

    @Autowired
    private BrainProjectProductionBatchRelService batchRelService;

    @Autowired
    private BrainCheckItemTaskService itemTaskService;

    @Autowired
    private SleuthProjectAppService sleuthProjectAppService;

    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private CustomerHandler customerHandler;

    @Autowired
    private Map<String, AbstractStatisticsJob> jobHashMap;

    @Autowired
    BrainCheckItemTaskService brainCheckItemTaskService;

    @Autowired
    CheckStatisticsAppService checkStatisticsAppService;

    @Resource
    CheckItemDetailStatisticsJob checkItemDetailStatisticsJob;

    @Autowired
    private SleuthCheckItemStatisticsService itemStatisticsService;

    @Autowired
    private DistributedLock distributedLock;

    @Autowired
    private OperateCheckMessageService operateCheckMessageService;

    @Resource
    private CheckItemStatisticsJob checkItemStatisticsJob;

    @Autowired
    private SleuthCheckStatisticsService sleuthCheckStatisticsService;

    @Autowired
    private OverOffSetHandler overOffSetHandler;

    @PostMapping("/create/project/rule")
    public RdfaResult create(Long projectId) {
        checkProjectItemRuleAppService.create(projectId);
        return Resp.ok();
    }

    @PostMapping("/create/task")
    //@Transactional
    public RdfaResult createTask(@RequestParam(value = "type", required = true) Integer type,
                                 @RequestParam(value = "salt", required = true) String salt,
                                 String job, String s, Long messageId, Long eid, Integer del, Integer limit, Long projectId, String categoryCode,
                                 String startDate, String endDate, @RequestParam(value = "codes", required = false) List<String> codes, Integer classType,String ennCode, String startId,
                                 Long itemStatisticsId,
                                 Integer disposeResult,
                                 Integer disposeStatus,
                                 Integer disposeResultType,
                                 Long disposeInfoId,
                                 Long productionBatchId,
                                 Long projectNodeSettingId,
                                 Integer update,
                                 Long endId,
                                 @RequestParam(value = "taskIds", required = false)List<Long> taskIds,
                                 @RequestParam(value = "statisticsIds" ,required = false) List<Long> idList
    ) {
        if (type == 1 && "sd".equals(salt)) {
            BrainCheckMessage message = messageService.selectById(messageId);
            IotCheckDataMsg msg = new IotCheckDataMsg();
            msg.setCategoryCode(message.getCategoryUniqueCode());
            msg.setCheckKeyType(message.getCheckKeyType());
            msg.setCheckKeyValue(message.getCheckKeyValue());
            msg.setCompanyName(message.getCompanyName());
            msg.setEnterpriseId(message.getEnterpriseId());
            msg.setUuid(message.getUuid());

            if (CheckKeyTypeEnum.ENN_CODE.getCode().equals(msg.getCheckKeyType())
            ) {
                distributedLock.syncWaitHandle("iot_" + msg.getCheckKeyType(),
                        msg.getCategoryCode() + "_" + msg.getEnterpriseId() + "_" + msg.getCheckKeyValue(),
                        120,
                        () -> {
                            eventTaskService.createTaskTest(msg);
                            return 1;
                        }, "");
            } else {
                eventTaskService.createTaskTest(msg);
            }
        } else if (type == 3 && "sd".equals(salt)) {

            OperateCheckMessage checkMessage = operateCheckMessageService.selectById(messageId);

            String message = checkMessage.getMessage();
            OperateCheckDataMsg checkMessage1 = new OperateCheckDataMsg();
            if (StringUtils.isNotBlank(message)) {
                checkMessage1 = JsonUtil.toBean(message, OperateCheckDataMsg.class);
            } else {
                checkMessage1.setEnterpriseId(checkMessage.getEnterpriseId());
                checkMessage1.setCompanyName(checkMessage.getCompanyName());
                checkMessage1.setCategoryCode(checkMessage.getCategoryUniqueCode());
                checkMessage1.setCheckKeyValue(checkMessage.getCheckKeyValue());
                checkMessage1.setCheckKeyType(checkMessage.getCheckKeyType());
                checkMessage1.setUuid(checkMessage.getUuid());
            }
            eventTaskService.createOperateTaskTest(checkMessage1, del == null ? false : true);
        } else if (type == 4 && "sd".equals(salt)) {
            List<BrainCheckItemTask> itemTasks = itemTaskService.wash(limit);
            for (BrainCheckItemTask itemTask : itemTasks) {
                //触发计划项对比
                ProductionBatchDataMsg msg = new ProductionBatchDataMsg();
                msg.setCategoryCode(itemTask.getCategoryUniqueCode());
                msg.setCheckKeyType(CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER.getCode());
                msg.setCheckKeyValue(itemTask.getBatchNo());
                msg.setEnterpriseId(itemTask.getEnterpriseId());
                msg.setCompanyName(itemTask.getEnterpriseName());
                msg.setGoodsCodes(Lists.newArrayList(itemTask.getGoodsCode()));
                msg.setUuid("");
                msg.setProductionBatchId(itemTask.getProductionBatchId());
                try {
                    eventTaskService.createNotIotTask(msg);
                } catch (Exception e) {
                    log.error("wash-task", e);
                }
            }
        } else if (type == 5 && "sd".equals(salt)) {
            BrainProjectProductionBatchRel updateParam = new BrainProjectProductionBatchRel();
            updateParam.setProjectId(projectId);
            updateParam.setEnterpriseId(eid);
            updateParam.setCategoryUniqueCode(categoryCode);
            batchRelService.updateProjectEid(updateParam);
        } else if (type == 6 && "sd".equals(salt)) {
            AbstractStatisticsJob abstractStatisticsJob = jobHashMap.get(job);
            abstractStatisticsJob.execute(s);
        } else if (type == 11 && "sd".equals(salt)) {
            SleuthCheckItemStatistics param = new SleuthCheckItemStatistics();
            param.setItemStatisticsId(itemStatisticsId);
            if(disposeResult != null){
                param.setDisposeResult(disposeResult);
            }
            if(disposeStatus != null){
                param.setDisposeStatus(disposeStatus);
            }
            if(disposeResultType != null){
                param.setDisposeResultType(disposeResultType);
            }
            if(disposeInfoId != null){
                param.setDisposeInfoId(disposeInfoId);
            }
            if(update != null){
                param.setDeleteFlag(update);
            }
            itemStatisticsService.update(param);
        } else if (type == 99 && "sd".equals(salt)) {
            Date startTime = DateUtil.parseToDate(startDate, DateUtil.FMT_DEFAULT_DATA);
            Date endTime = DateUtil.parseToDate(endDate, DateUtil.FMT_DEFAULT_DATA);
            while (startTime.before(endTime)) {
                Date date = DateUtil.addDay(startTime, 1);
                itemStatisticsAppService.pullProdDataByTime(startTime, date, 0, startTime);
                startTime = date;
            }
        } else if (type == 80 && "sd".equals(salt)) {
            itemStatisticsAppService.processBugDeCrease();
        }else if (type == 21 && "sd".equals(salt)) {
            Date startTime = DateUtil.parseToDate(startDate, DateUtil.FMT_DEFAULT_DATA);
            Date endTime = DateUtil.parseToDate(endDate, DateUtil.FMT_DEFAULT_DATA);
            while (startTime.before(endTime)) {
                Date date = DateUtil.addDay(startTime, 1);
                try {
                    operateCheckMessageService.washMessage(startTime,date);
                }catch (Exception e){
                    log.error("move-message-error_{},{}",startTime,date,e);
                }
                startTime = date;
            }
        }else if (type == 22 && "sd".equals(salt)) {
            Date startTime = DateUtil.parseToDate(startDate, DateUtil.FMT_DEFAULT_DATA);
            Date endTime = DateUtil.parseToDate(endDate, DateUtil.FMT_DEFAULT_DATA);
            while (startTime.before(endTime)) {
                Date date = DateUtil.addDay(startTime, 1);
                try {
                    operateCheckMessageService.washTask(startTime,date);
                }catch (Exception e){
                    log.error("move-task-error_{},{}",startTime,date,e);
                }
                startTime = date;
            }
        }else if (type == 23 && "sd".equals(salt)) {
            Date startTime = DateUtil.parseToDate(startDate, DateUtil.FMT_DEFAULT_DATA);
            Date endTime = DateUtil.parseToDate(endDate, DateUtil.FMT_DEFAULT_DATA);
            while (startTime.before(endTime)) {
                Date date = DateUtil.addDay(startTime, 1);
                try {
                    operateCheckMessageService.washTaskDetail(startTime,date);
                }catch (Exception e){
                    log.error("move-detail-error_{},{}",startTime,date,e);
                }
                startTime = date;
            }
        }else if(type == 55 && "sd".equals(salt)){
            Long overOffSet = overOffSetHandler.getOverOffSet();
            return Resp.ok(overOffSet);
        }else if (type == 98 && "sd".equals(salt)) {
            Date startTime = DateUtil.parseToDate(startDate, DateUtil.FMT_DEFAULT_DATA);
            Date endTime = DateUtil.parseToDate(endDate, DateUtil.FMT_DEFAULT_DATA);
            while (startTime.before(endTime)) {
                Date date = DateUtil.addDay(startTime, 1);
                itemStatisticsAppService.pullOperationDataByTime(startTime, date, 0, startTime);
                startTime = date;
            }
        } else if (type == 97 && "sd".equals(salt)) {
            Date startTime = DateUtil.parseToDate(startDate, DateUtil.FMT_DEFAULT_DATA);
            Date endTime = DateUtil.parseToDate(endDate, DateUtil.FMT_DEFAULT_DATA);
            while (startTime.before(endTime)) {
                Date date = DateUtil.addDay(startTime, 1);
                try {
                    itemDetailStatisticsAppService.pullProdItemDetailStatistics(startTime, date);
                } catch (Exception e) {
                    log.error("pullProdItemDetailStatistics_error_startTime={},date={}", startTime, date, e);
                }
                startTime = date;
            }
        } else if (type == 100 && "qb".equals(salt)) {
            //处理历史数据（成品单品统计）
            return testCheckStatistics(ennCode, startId,eid,taskIds,endId);
        } else if (type == 110 && "qb".equals(salt)) {
            //质检检测项详情统计（历史数据）
            CheckItemCountCmd itemCountCmd = new CheckItemCountCmd();
            itemCountCmd.setStartDate(startDate);
            itemCountCmd.setEndDate(endDate);
            itemCountCmd.setCategoryUniqueCodes(codes);
            itemCountCmd.setClassType(classType);
            checkItemDetailStatisticsJob.doExecute(JsonUtil.toJson(itemCountCmd));
            return Resp.ok();
        } else if (type == 112 && "qb".equals(salt)) {
            //质检项统计（质检历史数据）
            CheckItemCountCmd itemCountCmd = new CheckItemCountCmd();
            itemCountCmd.setStartDate(startDate);
            itemCountCmd.setEndDate(endDate);
            itemCountCmd.setCategoryUniqueCodes(codes);
            checkItemStatisticsJob.execute(JsonUtil.toJson(itemCountCmd));
            return Resp.ok();
        }else if(type==120 && "qb".equals(salt)){
            checkStatisticsAppService.clearProjectCacheData();
            return Resp.ok();
        } else if(type == 119){
            checkStatisticsAppService.removeStatistics(eid);
        } else if(type == 118){
            handleByStatisticsIds(idList);
        }
        log.info("执行洗数完毕");
        return Resp.ok();
    }

    @PostMapping("/create/task/test")
    public RdfaResult createTask(Long messageId, int limit, Integer type, Integer successFlag, Long eid, String time, Long productionBatchId) {

        if (type == 3) {
            eventTaskService.repairInvalid(productionBatchId);
            log.info("test---成功");
            return Resp.ok();
        }
        int resultSize = limit;
        do {
            List<BrainCheckMessage> messages = messageService.dy(messageId, limit, successFlag, eid, DateUtils.parseToDate(time, DateUtils.FMT_Y_M_D_HM_POINT));
            resultSize = messages.size();
            messages.forEach(message -> {
                if (type == 1) {
                    IotCheckDataMsg msg = new IotCheckDataMsg();
                    msg.setCategoryCode(message.getCategoryUniqueCode());
                    msg.setCheckKeyType(message.getCheckKeyType());
                    msg.setCheckKeyValue(message.getCheckKeyValue());
                    msg.setCompanyName(message.getCompanyName());
                    msg.setEnterpriseId(message.getEnterpriseId());
                    msg.setUuid(message.getUuid());
                    eventTaskService.createTaskTest(msg);
                } else if (type == 2) {
                    eventTaskService.repairTask(message);
                }
            });
        } while (resultSize == limit && messageId == null);

        log.info("createTask---成功");
        return Resp.ok();
    }


    @PostMapping("/create/notIotTask")
    public RdfaResult createTask(ProductionBatchDataMsg msg, String goodsCode) {
        msg.setCheckKeyType(CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER.getCode());
        String entName = enterpriseHandler.getEntName(msg.getEnterpriseId());
        msg.setCompanyName(entName);
        msg.setGoodsCodes(Lists.newArrayList(goodsCode));
        msg.setUuid("");
        eventTaskService.createNotIotTask(msg);

        return Resp.ok();
    }


    @PostMapping("/dr")
    public RdfaResult dr(String key) {
        CacheUtils.del(key);
        return Resp.ok();
    }

    @PostMapping("/apollo")
    public RdfaResult createTask() {
        List<String> warningPhones = StringUtil.getWarningPhones();
        String s = StringUtil.replaceEnnCode("123");
        return Resp.ok(warningPhones + s);
    }


    @PostMapping("/chain/job")
    public RdfaResult testChainJob() {
        String chainId = "100607221980727861";
        blockChainHandleJob.execute(chainId);
        return Resp.ok();

    }

    @PostMapping("/iot/task")
    public RdfaResult<CheckWarnDetailVo> test(@Valid @RequestBody ProjectProductionParam param) {
        RdfaResult<Integer> integerRdfaResult = batchProjectDubboService.addProjectProductionBatch(param);
        return Resp.ok(integerRdfaResult);
    }


    @PostMapping("/wash/task")
    public RdfaResult<Integer> washTask(Long enterpriseId, String categoryUniqueCode, Long productionBatchId, Long
            projectId) {
        BrainProjectProductionBatchRel search = new BrainProjectProductionBatchRel();
        search.setDeleteFlag(YesOrNo._0.getCode());
        search.setEnterpriseId(enterpriseId);
        search.setCategoryUniqueCode(categoryUniqueCode);
        search.setProductionBatchId(productionBatchId);
        List<BrainProjectProductionBatchRel> brainProjectProductiobnBatchRels = batchRelService.selectList(search);

        List<BrainProjectProductionBatchRel> collect = brainProjectProductiobnBatchRels.stream().filter(it -> !(it.getProjectId().equals(projectId))).collect(Collectors.toList());

        String entName = enterpriseHandler.getEntName(enterpriseId);
        for (BrainProjectProductionBatchRel projectProductionBatchRel : collect) {
            BrainProjectProductionBatchRel updateParam = new BrainProjectProductionBatchRel();
            updateParam.setProjectId(projectId);
            updateParam.setProjectBatchPlanRelId(projectProductionBatchRel.getProjectBatchPlanRelId());
            batchRelService.update(updateParam);
            //触发计划项对比
            ProductionBatchDataMsg msg = new ProductionBatchDataMsg();
            msg.setCategoryCode(categoryUniqueCode);
            msg.setCheckKeyType(CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER.getCode());
            msg.setCheckKeyValue(projectProductionBatchRel.getBatchNo());
            msg.setEnterpriseId(projectProductionBatchRel.getEnterpriseId());
            msg.setCompanyName(entName);
            msg.setGoodsCodes(Lists.newArrayList(projectProductionBatchRel.getGoodsCode()));
            msg.setUuid("");
            msg.setProductionBatchId(projectProductionBatchRel.getProductionBatchId());
            try {
                eventTaskService.createNotIotTask(msg);
            } catch (Exception e) {
                log.error("wash-task", e);
            }
        }
        return Resp.ok(1);
    }


    public RdfaResult initContractSign(String eidString) {
        if (StringUtils.isBlank(eidString)) {
            return Resp.ok();
        }
        List<Long> eidLists = Arrays.stream(eidString.split(","))
                .distinct().map(Long::valueOf).collect(Collectors.toList());

        List<EnterpriseInfoModel> infoModels = customerHandler.queryEnterpriseIdentityInfo(EnterpriseTypeEnum.SUPPLIER, EnterpriseIdentityEnum.PRODUCER,
                null, null, eidLists, 1, 100).getRecords();
        if (CollectionUtils.isEmpty(infoModels)) {
            return Resp.ok();
        }
        List<Long> failList = Lists.newArrayList();
        infoModels.forEach(item -> {
            try {
                sleuthProjectAppService.enterpriseAuth(item, Boolean.TRUE);
            } catch (Exception e) {
                log.info("handle contractSign error", e);
                failList.add(item.getEnterpriseId());
            }

        });
        return Resp.ok(failList);
    }


    public RdfaResult testCheckStatistics(String ennCode, String startId,Long enterpriseId,List<Long> taskIds,Long endId) {
        if (CollectionUtils.isNotEmpty(taskIds)) {
            List<BrainCheckItemTask> taskList = brainCheckItemTaskService.selectList(taskIds);
            checkStatisticsAppService.handleBatchTask(taskList);
        } else {
            if (StringUtils.isBlank(ennCode)) {
                startId = StringUtils.isBlank(startId) ? "0" : startId;
                checkStatisticsAppService.handleSingleData(Long.valueOf(startId), enterpriseId,endId);
            } else if (StringUtils.isNotBlank(ennCode)) {
                handleItemEnnCode(ennCode);
            }
        }
        return Resp.ok();
    }


    /**
     * 处理单个EnnCode
     * @param ennCode
     */
    private void handleItemEnnCode(String ennCode){
        BrainCheckItemTask task = new BrainCheckItemTask();
        task.setEnnCode(ennCode);
        task.setLatestRecheckFlag(YesOrNo._1.getCode());
        task.setDeleteFlag(YesOrNo._0.getCode());
        List<Integer> statusList = Lists.newArrayList(ItemResultCodeEnum.QUALIFIED.getCode(),
                ItemResultCodeEnum.UNQUALIFIED.getCode(), ItemResultCodeEnum.INVALID.getCode());
        List<BrainCheckItemTask> taskList = brainCheckItemTaskService.selectList(task)
                .stream().filter(x -> statusList.contains(x.getResultCode())).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(taskList)) {
            return ;
        }
       checkStatisticsAppService.handleBatchTask(taskList);
    }

    /**
     * 根据统计表id处理
     * @param idList
     * @return
     */
    private RdfaResult handleByStatisticsIds(List<Long> idList){
        List<String> ennCodes = sleuthCheckStatisticsService.selectList(idList).stream()
                .filter(x->StringUtils.isNotBlank(x.getEnnCode()))
                .map(x->x.getEnnCode()).distinct().collect(Collectors.toList());
        sleuthCheckStatisticsService.deleteByStatisticsIds(idList);
        if(CollectionUtils.isNotEmpty(ennCodes)){
            ennCodes.forEach(itemCode->handleItemEnnCode(itemCode));
        }
        return Resp.ok();
    }


}
