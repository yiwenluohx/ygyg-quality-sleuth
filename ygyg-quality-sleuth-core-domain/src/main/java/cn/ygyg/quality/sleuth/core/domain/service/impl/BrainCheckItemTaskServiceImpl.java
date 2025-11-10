package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.QualityProblemEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTaskDetail;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.SleuthCheckItemStatisticsBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.repository.BrainCheckItemTaskMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import io.swagger.models.auth.In;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * brain_check_item_task
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/12/10 16:15
 */
@Service("brainCheckItemTaskService")
public class BrainCheckItemTaskServiceImpl extends BaseService<BrainCheckItemTask, BrainCheckItemTaskMapper> implements BrainCheckItemTaskService {

    @Autowired
    private BrainCheckItemTaskDetailService taskDetailService;

    private final static Logger logger = LoggerFactory.getLogger(BrainCheckItemTaskServiceImpl.class);

    @Override
    public List<ProjectItemTaskNodeBo> selectByBatchIdAndEntId(TaskItemQueryCmd queryCmd) {
        return this.getMapper().selectListByParam(queryCmd);
    }


    @Override
    public List<BrainCheckItemTask> queryCheckWarn(Long eid, Long projectId, List<Long> batchIdList) {
        return this.getMapper().queryCheckWarn(eid, projectId, batchIdList);
    }

    @Override
    public Page<BrainCheckItemTask> batchDetailQuery(BatchDetailQueryCmd query) {
        PageHelper.startPage(query.getPageNum(), query.getPageSize());

        return PageHelper.startPage(query.getPageNum(), query.getPageSize()).doSelectPage(() -> {
            BrainCheckItemTask param = new BrainCheckItemTask();
            param.setDeleteFlag(YesOrNo._0.getCode());
            param.setProjectNodeSettingId(query.getProjectNodeSettingId());
            param.setLatestRecheckFlag(YesOrNo._1.getCode());
            param.setProductionBatchId(query.getProductionBatchId());
            this.selectList(param, "iot_check_time desc");
        });

    }

    @Override
    public Page<SingleAllSearchBo> singleSearch(SingleAllSearchCmd query) {
        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        return this.getMapper().singleSearch(query);
    }

    @Override
    public Page<SingleDetailResultBo> singleDetailQuery(SingleDetailSearchCmd query) {
        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        return this.getMapper().singleDetailQuery(query);
    }

    @Override
    public List<SampleCountInfoBo> selectSampleCount(Long productionBatchId, Long eid) {
        //enncode下不合格数量
        List<SampleCountInfoBo> bo1 = this.getMapper().enncodeBadCount(productionBatchId, eid);
        //批次下不合格数量
        List<SampleCountInfoBo> bo2 = this.getMapper().batchBadCount(productionBatchId, eid);
        //样本总量
        List<SampleCountInfoBo> sampleCountInfoBos = this.getMapper().selectSampleCount(productionBatchId, eid);

        Map<Long, SampleCountInfoBo> infoBoMap = sampleCountInfoBos.stream().collect(Collectors.toMap(x -> x.getProjectNodeSettingId(), x -> x));
        bo1.stream().forEach(x -> {
            SampleCountInfoBo sampleCountInfoBo = infoBoMap.get(x.getProjectNodeSettingId());
            if (null != sampleCountInfoBo) {
                if (null != sampleCountInfoBo.getBadCount()) {
                    sampleCountInfoBo.setBadCount(sampleCountInfoBo.getBadCount() + x.getBadCount());
                } else {
                    sampleCountInfoBo.setBadCount(x.getBadCount());
                }
                infoBoMap.put(x.getProjectNodeSettingId(), sampleCountInfoBo);
            }
        });
        bo2.stream().forEach(x -> {
            SampleCountInfoBo sampleCountInfoBo = infoBoMap.get(x.getProjectNodeSettingId());
            if (null != sampleCountInfoBo) {
                if (null != sampleCountInfoBo.getBadCount()) {
                    sampleCountInfoBo.setBadCount(sampleCountInfoBo.getBadCount() + x.getBadCount());
                } else {
                    sampleCountInfoBo.setBadCount(x.getBadCount());
                }
                infoBoMap.put(x.getProjectNodeSettingId(), sampleCountInfoBo);
            }
        });
        List<SampleCountInfoBo> list = infoBoMap.values().stream().collect(Collectors.toList());
        return list;
    }


    @Override
    public Page<ItemSampleSearchBo> searchSampleList(ItemSampleSearchCmd searchCmd) {
        PageHelper.startPage(searchCmd.getPageNum(), searchCmd.getPageSize());
        return this.getMapper().selectItemSampleList(searchCmd);
    }


    @Override
    public List<EnterpriseInfoBo> selectAllEnterprise() {
        return this.getMapper().selectAllEnterprise();
    }


    @Override
    public List<EntBatchResultCountBo> selectByEntIdAndBatchId(ItemTaskCountParam param) {
        if (CollectionUtils.isEmpty(param.getEnterpriseIds()) || CollectionUtils.isEmpty(param.getProductionBatchIds())) {
            return Lists.newArrayList();
        }
        return this.getMapper().countNotHandledByBatchIdAndEntId(param);
    }


    @Override
    public List<ItemEntBatchCountBo> itemCountByEntIdAndBatchId(ItemTaskCountParam param) {
        if (CollectionUtils.isEmpty(param.getEnterpriseIds()) || CollectionUtils.isEmpty(param.getProductionBatchIds())) {
            return Lists.newArrayList();
        }
        return this.getMapper().countItemNotHandledByBatchIdAndEntId(param);
    }

    @Override
    public ItemRelDataBo relData(Long projectId, List<Long> productionBatchIds, Long eId) {
        BrainCheckItemTask task = this.getMapper().relNotRedData(projectId, productionBatchIds, eId);
        if (task == null) {
            return null;
        }
        Integer readFlag = 1;
        ItemRelDataBo itemRelDataBo = null;
        try {
            List<BrainCheckItemTaskDetail> taskDetails = taskDetailService.listByTaskIds(Lists.newArrayList(task.getItemTaskId()));
            itemRelDataBo = of(task, taskDetails);
        } catch (Exception e) {
            logger.error("relData,task={}", JsonUtil.toJson(task), e);
            readFlag = 2;
        }
        BrainCheckItemTask update = new BrainCheckItemTask();
        update.setItemTaskId(task.getItemTaskId());
        update.setUpdateByUserId(task.getUpdateByUserId() + 1);
        this.getMapper().update(update);
        return itemRelDataBo;
    }

    @Override
    public List<BrainCheckItemTask> selectTasksByBatchIds(List<Long> productionBatchIds) {
        return this.getMapper().selectTasksByBatchIds(productionBatchIds);
    }

    @Override
    public void deleteLogicBatchTask(List<Long> taskIds) {
        this.getMapper().deleteLogicBatchTask(taskIds);
    }

    @Override
    public void deleteLogicBatchTaskByUUId(List<String> uuid) {
        this.getMapper().deleteLogicBatchTaskByUuid(uuid);
    }

    @Override
    public void updateRecheckCodeUpdateLatest(Set<String> recheckCodes) {
        this.getMapper().updateRecheckCodeUpdateLatest(recheckCodes);
    }

    public List<BrainCheckItemTask> wash(int limit) {
        return this.getMapper().wash(limit);
    }

    @Override
    public List<SleuthCheckItemStatisticsBo> queryStatistics(Date startTime, Date endTime) {
        return this.getMapper().queryStatistics(startTime, endTime);
    }

    @Override
    public List<ExceptionSurveyBo> queryGoodsAnomalyCount(QueryAbnormalCountCmd cmd) {
        return this.getMapper().queryExceptionGoodsCount(cmd);
    }

    @Override
    public List<AnomalyCountByTimeBo> queryAnomalyByTime(ProcessedListCmd cmd) {
        return this.getMapper().queryAnomalyCountByTime(cmd.getItemName(), cmd.getEnterpriseId(),cmd.getScopeType());
    }

    @Override
    public Long qualityAbnormalTotal(QualityIndexQueryCmd param) {
        return this.getMapper().qualityAbnormalTotal(param);
    }


    private ItemRelDataBo of(BrainCheckItemTask task, List<BrainCheckItemTaskDetail> taskDetails) {
        ItemRelDataBo itemRelDataBo = BeanMapperUtils.copyProperties(task, ItemRelDataBo.class);
        List<ItemRelDataBo.Detail> objects = Lists.newArrayList();
        for (BrainCheckItemTaskDetail detail : taskDetails) {
            ItemRelDataBo.Detail datDetail = new ItemRelDataBo.Detail();
            ItemRuleConfig ruleConfig = JsonUtil.toBean(detail.getRuleConfig(), ItemRuleConfig.class);
            datDetail.setName(ruleConfig.getSzValueName());
            datDetail.setResultCode(detail.getResultCode());
            datDetail.setScValueCode(detail.getBizCode());
            datDetail.setValue(detail.getActualValue());
            datDetail.setMac(detail.getMacCode());
            datDetail.setIp(detail.getIpAddress());
            objects.add(datDetail);
        }
        itemRelDataBo.setIotMacCondition(objects.stream().map(it -> it.getMac()).distinct().collect(Collectors.toList()));
        itemRelDataBo.setIotIpCondition(objects.stream().map(it -> it.getIp()).distinct().collect(Collectors.toList()));

        itemRelDataBo.setModelCondition(objects.stream().map(it -> it.getScValueCode()).distinct().collect(Collectors.toList()));

        itemRelDataBo.setItemCondition(task.getProjectNodeSettingId() + "");

        itemRelDataBo.setDetails(objects);
        return itemRelDataBo;
    }


    @Override
    public Page<ItemDetailErrorInfo> selectByErrorInfo(ItemErrorPageCmd baseCmd) {
        PageHelper.startPage(baseCmd.getPageNum(), baseCmd.getPageSize());
        return this.getMapper().selectFailItemDetailInfo(baseCmd);
    }

    @Override
    public Integer updateAbnormalDisposeInfo(UpdateStatisticsDisposeCmd cmd) {
        return this.getMapper().updateAbnormalDisposeInfo(cmd);
    }


    @Override
    public List<BrainCheckItemTask> selectSingleTask(Long startId,Long entId,Long endId){
        return this.getMapper().selectSingleData(startId,entId,endId);
    }


    @Override
    public List<BrainCheckItemTask> selectByEnnCodes(List<String> ennCodes) {
        if (CollectionUtils.isEmpty(ennCodes)) {
            return Lists.newArrayList();
        }
        return this.getMapper().selectByEnnCodeList(ennCodes);
    }


    @Override
    public List<ItemIndexDistributionBo> queryDistributionBo(ItemIndexDistributionCmd cmd) {
        return this.getMapper().selectItemIndexDistributionBos(cmd);
    }

    @Override
    public List<AbnormalGoodsCountBo> batchGoodsAnomalyCount(QualityIndexQueryCmd goodsCountCmd) {
        return this.getMapper().batchGoodsAnomalyCount(goodsCountCmd);
    }

    @Override
    public List<Long> queryTaskIdsByDisposeInfoId(Long disposeInfoId) {
        return this.getMapper().selectTaskIdByDisposeInfoId(disposeInfoId);
    }

    @Override
    public List<Long> queryItemNameInfo(Long enterpriseId, String itemName, Date startTime, Date endTime) {
        return this.getMapper().queryItemNameInfo(enterpriseId, itemName, startTime, endTime);
    }

    @Override
    public Date getMaxCheckTimeByItemName(Long enterpriseId, String batchNo, String itemName) {
        return this.getMapper().getMaxCheckTimeByItemName(enterpriseId,batchNo,itemName);
    }

    @Override
    public Integer updateByDisposeInfoId(Integer disposeResultType,Integer disposeResult,Long disposeInfoId) {
        return this.getMapper().updateTaskByDisposeInfoId(disposeResultType,disposeResult,disposeInfoId);
    }


    @Override
    public List<EntBatchProducedCountBo> selectProducedNumByBatchInfo(List<Long> batchIds,List<Long> entIds,List<String> categoryUniqueCodes){
        if(CollectionUtils.isEmpty(batchIds) || CollectionUtils.isEmpty(entIds) || CollectionUtils.isEmpty(categoryUniqueCodes)){
            return Lists.newArrayList();
        }
        return this.getMapper().selectProducedNumByBatchInfo(entIds,batchIds,categoryUniqueCodes);
    }
}
