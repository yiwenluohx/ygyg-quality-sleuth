package cn.ygyg.quality.sleuth.application.task.service.impl.operate;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.quality.sleuth.application.handler.BigDataSleuthHandler;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.GoodsDetailDto;
import cn.ygyg.quality.sleuth.application.model.IotCheckResult;
import cn.ygyg.quality.sleuth.application.model.bo.TraceCodeInfoBo;
import cn.ygyg.quality.sleuth.application.task.dto.ConfigInfo;
import cn.ygyg.quality.sleuth.application.task.dto.IntoDbDto;
import cn.ygyg.quality.sleuth.application.task.dto.ItemExecuteRuleDetail;
import cn.ygyg.quality.sleuth.application.task.dto.ItemTaskInfo;
import cn.ygyg.quality.sleuth.application.task.dto.msg.DataMsg;
import cn.ygyg.quality.sleuth.application.task.dto.msg.OperateCheckDataMsg;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.task.service.impl.AbstractTaskService;
import cn.ygyg.quality.sleuth.common.enums.CheckKeyTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.CheckNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ProjectAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.excception.EventException;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ProductionProjectItemRuleBo;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemExtInfo;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectItemRuleService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectNodeSettingService;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2023/4/10 下午6:09
 * @menu
 */
@Service
public class OperateEnnCodeTaskService extends AbstractTaskService {

    @Autowired
    private SleuthCheckProjectItemRuleService projectItemRuleService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;


    @Autowired
    private SleuthCheckProjectNodeSettingService projectNodeSettingService;

    @Autowired
    private CustomerHandler customerHandler;

    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;

    @Autowired
    private BrainOperateCheckItemTaskService brainOperateCheckItemTaskService;


    @Autowired
    private BrainOperateCheckItemTaskDetailService brainOperateCheckItemTaskDetailService;



    @Override
    protected ConfigInfo getItemRuleConfig(DataMsg iotCheckDataMsg) {

        OperateCheckDataMsg msg = (OperateCheckDataMsg) iotCheckDataMsg;

        if (oneMessageUUIds(iotCheckDataMsg.getUuid()) != null) {
            throw new EventException("uuid已检测" + iotCheckDataMsg.getUuid());
        }

        TraceCodeInfoBo traceCodeInfo = qualityTraceHandler.getTraceCodeInfo(iotCheckDataMsg.getCheckKeyValue());
        if (traceCodeInfo == null || traceCodeInfo.getTraceCode() == null) {
            logger.warn("createOperateEvent_查询不到商品ennCode={}", iotCheckDataMsg.getCheckKeyValue());
            throw new EventException(EventException.not_enn_code, "查询不到追溯码ennCode=" + iotCheckDataMsg.getCheckKeyValue());
        }
        List<GoodsDetailDto> goodsDetailDtos = goodsDataHandler.selectGoodsInfoByCodes(Lists.newArrayList(traceCodeInfo.getGoodsCode()));
        msg.setMsgEnterpriseId(msg.getEnterpriseId());
        msg.setEnterpriseId(traceCodeInfo.getEnterpriseId());
        String entName = customerHandler.entName(traceCodeInfo.getEnterpriseId());
        msg.setCompanyName(entName == null ? "" : entName);


        //查询最新实例
        List<SleuthCheckProjectItemRule> executeHalfRule = projectItemRuleService.findExecuteRuleByCategoryCode(iotCheckDataMsg.getCategoryCode(), ProjectAchievePartyEnum.CGS.getCode(), null, CheckNodeTypeEnum.OPERATE);
        if (CollectionUtils.isEmpty(executeHalfRule)) {
            logger.warn("未找到运营配置信息,dataMsg={}", JsonUtil.toJson(msg));
            throw new EventException(EventException.code_not_setting, String.format("未找到运营配置信息,dataMsg=%s", JsonUtil.toJson(msg)));
        }
        List<ProductionProjectItemRuleBo> ruleBos = executeHalfRule.stream().map(it -> {
            ProductionProjectItemRuleBo ruleBo = BeanMapperUtils.copyProperties(it, ProductionProjectItemRuleBo.class);
            ruleBo.setProductionBatchId(-1L);
            ruleBo.setGoodsCode(traceCodeInfo.getGoodsCode());
            ruleBo.setGoodsName(CollectionUtils.isEmpty(goodsDetailDtos) ? "" : goodsDetailDtos.get(0).getGoodsName());
            ruleBo.setBatchNo(traceCodeInfo.getBatchNo());
            return ruleBo;
        }).collect(Collectors.toList());

        ConfigInfo configInfo = buildCheckValueData(ruleBos, iotCheckDataMsg);
        configInfo.setTraceCodeInfo(traceCodeInfo);
        return configInfo;

    }

    protected ConfigInfo buildCheckValueData(List<ProductionProjectItemRuleBo> checkProjectItemRules, DataMsg iotCheckDataMsg) {
        ConfigInfo configInfo = new ConfigInfo();
        configInfo.setIotCheckDataMsg(iotCheckDataMsg);
        //查询 检测项;
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = checkProjectItemRules.stream().collect(Collectors.groupingBy(it -> it.getProjectId()));
        List<String> allBigDataValueCodes = findAllBigDataValueCode(checkProjectItemRules);
        List<IotCheckResult> iotCheckResults = bigDataSleuthHandler.queryCheckResult(iotCheckDataMsg.getCategoryCode(), allBigDataValueCodes, null, iotCheckDataMsg.getCheckKeyType(), iotCheckDataMsg.getCheckKeyValue(), iotCheckDataMsg.getUuid());
        if (CollectionUtils.isEmpty(iotCheckResults)) {
            configInfo.setCheckCodeValueDic(new HashMap());
            configInfo.setProjectGroup(projectGroup);
            return configInfo;
        }
        Map<String, List<IotCheckResult>> checkCodeValueDic = iotCheckResults.stream().collect(Collectors.groupingBy(it -> it.getCheckCode()));
        configInfo.setCheckCodeValueDic(checkCodeValueDic);
        configInfo.setProjectGroup(projectGroup);
        buildExtInfo(configInfo);
        return configInfo;
    }
/*
    protected List<String> findUseUUId(List<IotCheckResult> iotCheckResults) {
        //查询已经使用过的数据
        List<OperateCheckItemTaskDetail> taskDetails = itemTaskDetailRepository.listByDataUUIds(iotCheckResults.stream().map(it -> it.getId()).distinct().collect(Collectors.toList()));
        List<String> useUUId = taskDetails.stream().map(it -> it.getDataUuid()).collect(Collectors.toList());
        return useUUId;
    }*/

    protected void buildExtInfo(ConfigInfo configInfo) {
        OperateCheckDataMsg iotCheckDataMsg = (OperateCheckDataMsg) configInfo.getIotCheckDataMsg();
        Map<Long, List<ProductionProjectItemRuleBo>> projectGroup = configInfo.getProjectGroup();
        List<Long> projectNodeSettingId = projectGroup.values().stream().flatMap(Collection::stream).map(it -> it.getProjectNodeSettingId()).distinct().collect(Collectors.toList());
        Map<Long, List<ItemExtInfo>> result = projectNodeSettingService.getItemExtInfoBySettingIds(projectNodeSettingId);
        if (result.isEmpty()) {
            logger.warn("createOperateEvent_未查询到附检信息{}", iotCheckDataMsg.getCheckKeyValue());
            return;
        }
        Map<String, Object> deviceData = bigDataSleuthHandler.queryDeviceResult(configInfo.getIotCheckDataMsg().getUuid());
        configInfo.setExtDic(result);
        List<String> extQCode = result.values().stream().flatMap(Collection::stream).map(it -> it.getItemInfos()).flatMap(Collection::stream).map(it -> it.getqCode()).distinct().collect(Collectors.toList());

        List<IotCheckResult> iotCheckResults = bigDataSleuthHandler.queryCheckResult(iotCheckDataMsg.getCategoryCode(), extQCode, null, iotCheckDataMsg.getCheckKeyType(), iotCheckDataMsg.getCheckKeyValue(), iotCheckDataMsg.getUuid());

        Map<String, List<IotCheckResult>> checkCodeValueDic = Maps.newHashMap();
        if (!CollectionUtils.isEmpty(iotCheckResults)) {
            checkCodeValueDic = iotCheckResults.stream().collect(Collectors.groupingBy(it -> it.getCheckCode()));
        }
        if (!CollectionUtils.isEmpty(deviceData)) {
            for (String k : deviceData.keySet()) {
                Object v = deviceData.get(k);
                IotCheckResult iotCheckResult = new IotCheckResult();
                iotCheckResult.setCheckCode(k);
                iotCheckResult.setCheckResultValue(v == null ? "" : v.toString());
                checkCodeValueDic.put(k, Lists.newArrayList(iotCheckResult));
            }
        }
        configInfo.setCheckCodeExtValueDic(checkCodeValueDic);
    }


    @Override
    protected ItemTaskInfo build(ConfigInfo config, DoRuleContext doRuleContext, BrainCheckItemTask task, List<ItemExecuteRuleDetail> details) {
        ItemTaskInfo taskInfo = new ItemTaskInfo();
        List<BrainCheckItemTaskDetail> taskDetails = Lists.newArrayList();
        for (ItemExecuteRuleDetail detail : details) {
            taskDetails.add(createTaskDetailBaseInfo(task, detail));
        }
        TraceCodeInfoBo traceCodeInfo = config.getTraceCodeInfo();
        task.setEnnCode(traceCodeInfo.getTraceCode());
        task.setBatchNo(traceCodeInfo.getBatchNo());
        task.setRawMaterialBatchNo("");
        task.setSnCode("");
        task.setLatestRecheckFlag(YesOrNo._1.getCode());


        BrainOperateCheckItemTask recheck = getRecheck(task.getEnnCode(), task.getItemName(), task.getEnterpriseId(), task.getCategoryUniqueCode());
        if (recheck == null) {
            task.setRecheckCount(1);
            task.setRecheckCode(task.getItemTaskId() + "");
        } else {
            task.setRecheckCount(recheck.getRecheckCount() + 1);
            task.setRecheckCode(recheck.getRecheckCode());
            taskInfo.getRecheckCodeUpdateLatest().add(recheck.getRecheckCode());
        }

        task.setIotCheckTime(details.stream().map(it -> it.getIotCheckTime()).filter(it -> it != null).max(Date::compareTo).orElse(new Date()));
        buildStatus(details, task);
        buildExtInfo(config, task);
        taskInfo.setTask(task);
        taskInfo.setTaskDetails(taskDetails);

        Map<String, String> ext = new HashMap<String, String>();
        String data = traceCodeInfo.getProductionDate() != null ? DateUtil.getFormatDate(traceCodeInfo.getProductionDate()) : "";
        ext.put("productionDate", data);
        taskInfo.setTaskExt(ext);

        return taskInfo;
    }

    @Override
    protected CheckNodeTypeEnum getCheckNodeTypeEnumService() {
        return CheckNodeTypeEnum.OPERATE;
    }

    @Transactional
    public void intoDb(List<ItemTaskInfo> taskInfos, IntoDbDto intoDbDto, CheckKeyTypeEnum checkKeyTypeEnum) {

        List<BrainCheckItemTask> intoTask = intoDbDto.getIntoTask();
        List<BrainCheckItemTaskDetail> intoTaskDetail = intoDbDto.getIntoTaskDetail();
        Map<Long, Map<String, String>> taskExt = intoDbDto.getTaskExt();

        if (intoTask.size() != 0) {
            logger.warn("creat_task_info={}", JsonUtil.toJson(intoTask));
            logger.warn("creat_task_detail_info={}", JsonUtil.toJson(intoTaskDetail));
            logger.warn("delete_info={}", JsonUtil.toJson(intoTaskDetail));
            List<BrainOperateCheckItemTask> operateCheckItemTasks = Lists.newArrayList();


            for (BrainCheckItemTask task : intoTask) {
                BrainOperateCheckItemTask operateCheckItemTask = BeanMapperUtils.copyProperties(task, BrainOperateCheckItemTask.class);
                operateCheckItemTask.setOperateItemTaskId(task.getItemTaskId());
                if (taskExt != null && taskExt.get(task.getItemTaskId()) != null) {
                    Map<String, String> stringStringMap = taskExt.get(task.getItemTaskId());
                    operateCheckItemTask.setProductionDate(stringStringMap.get("productionDate"));
                }
                operateCheckItemTasks.add(operateCheckItemTask);
            }

            brainOperateCheckItemTaskService.insertList(operateCheckItemTasks);
            List<BrainOperateCheckItemTaskDetail> operateCheckItemTaskDetails = Lists.newArrayList();
            for (BrainCheckItemTaskDetail taskDetail : intoTaskDetail) {
                BrainOperateCheckItemTaskDetail operateCheckItemTaskDetail = BeanMapperUtils.copyProperties(taskDetail, BrainOperateCheckItemTaskDetail.class);
                operateCheckItemTaskDetail.setOperateItemTaskId(taskDetail.getItemTaskId());
                operateCheckItemTaskDetail.setOperateItemTaskDetailId(taskDetail.getItemTaskDetailId());
                operateCheckItemTaskDetails.add(operateCheckItemTaskDetail);

            }
            brainOperateCheckItemTaskDetailService.insertList(operateCheckItemTaskDetails);
        }

    }

    public BrainOperateCheckItemTask oneMessageUUIds(String uuIds){
        BrainOperateCheckItemTask param = new BrainOperateCheckItemTask();
        param.setMessageUuid(uuIds);
        param.setDeleteFlag(YesOrNo._0.getCode());
        return brainOperateCheckItemTaskService.selectOne(param);
    }


    private BrainOperateCheckItemTask getRecheck(String ennCode, String itemName, Long eid, String categoryCode) {
        BrainOperateCheckItemTask param = new BrainOperateCheckItemTask();
        param.setEnnCode(ennCode);
        param.setItemName(itemName);
        param.setEnterpriseId(eid);
        param.setCategoryUniqueCode(categoryCode);
        param.setDeleteFlag(YesOrNo._0.getCode());
        List<BrainOperateCheckItemTask> brainOperateCheckItemTasks = brainOperateCheckItemTaskService.selectList(param,1,1,"recheck_count desc");
        return brainOperateCheckItemTasks.stream().max((o1, o2) -> o1.getRecheckCount() - o2.getRecheckCount()).orElse(null);
    }


}
