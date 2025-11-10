package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemInfoBo;
import cn.ygyg.quality.sleuth.application.service.api.BlockChainAppService;
import cn.ygyg.quality.sleuth.application.service.api.ControlCenterAppService;
import cn.ygyg.quality.sleuth.application.task.dto.ItemTaskInfo;
import cn.ygyg.quality.sleuth.common.enums.BlockChainStatusEnum;
import cn.ygyg.quality.sleuth.common.enums.ChainBizTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.blockchain.BlockChainContent;
import cn.ygyg.quality.sleuth.core.domain.model.blockchain.TaskDetailContent;
import cn.ygyg.quality.sleuth.core.domain.service.api.BlockChainService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainProjectProductionBatchRelService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/18 19:40
 */
@Service
public class BlockChainAppServiceImpl implements BlockChainAppService {

    private static Logger logger = LoggerFactory.getLogger(BlockChainAppServiceImpl.class);

    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Autowired
    BrainProjectProductionBatchRelService projectProductionBatchRelService;

    @Autowired
    BlockChainService blockChainService;

    @Autowired
    ControlCenterAppService controlCenterAppService;

    @Autowired
    SleuthCheckProjectService checkProjectService;

    @Autowired
    SleuthCheckPlanService checkPlanService;

    @Autowired
    GoodsDataHandler goodsDataHandler;



    @Override
    @Transactional
    public void handleBlockChain(ItemTaskInfo taskInfo){
        if(Objects.nonNull(taskInfo.getThrowable())){
            logger.info("task create exception result:{}", JsonUtil.toJson(taskInfo));
            return;
        }
        BrainCheckItemTask checkItemTask = taskInfo.getTask();
        BlockChain blockChain = new BlockChain();
        blockChain.setBlockChainId(snowflakeHandler.nextId());
        blockChain.setBizId(checkItemTask.getItemTaskId());
        blockChain.setBizUuid(bizUUid(checkItemTask));
        int bizType = StringUtils.isEmpty(checkItemTask.getEnnCode()) ? ChainBizTypeEnum.BATCHNO.getCode() : ChainBizTypeEnum.ENNCODE.getCode();
        blockChain.setBizType(bizType);
        blockChain.setBlockChainStatus(BlockChainStatusEnum.CHAIN_NOT_LINKED.getCode());
        //扩展信息
        handleChainDetail(checkItemTask.getItemTaskId(),blockChain);
        //上链内容
        handleChainContent(checkItemTask,blockChain);
        blockChain.setDeleteFlag(0);
        blockChain.setRemark("");
        blockChain.setTxId("");
        blockChain.setCreateByUserId(0L);
        blockChain.setCreateByEnterpriseId(0L);
        blockChain.setUpdateByUserId(0L);
        blockChain.setUpdateByEnterpriseId(0L);
        blockChainService.insert(blockChain);
    }

    @Override
    @Transactional
    public void handleBlockChains(List<ItemTaskInfo> taskInfos) {
        taskInfos.stream().forEach(it->handleBlockChain(it));
    }

    private void handleChainDetail(Long itemTaskId,BlockChain blockChain){
        List<ItemInfoBo> itemInfoBos = controlCenterAppService.itemInfo(itemTaskId);
        TaskDetailContent taskDetailContent = new TaskDetailContent();
        List<TaskDetailContent.Detail> detailList = itemInfoBos.stream().map(xbo->{
            TaskDetailContent.Detail detail = BeanMapperUtils.copyProperties(xbo,TaskDetailContent.Detail.class);
            detail.setResult(ItemResultCodeEnum.parseCode(xbo.getResultCode()));
            return detail;
        }).collect(Collectors.toList());
        taskDetailContent.setDetails(detailList);
        String jsonString = JsonUtil.toJson(taskDetailContent);
        blockChain.setExtDetailContent(jsonString);
        String detailHash = String.valueOf(jsonString.hashCode());
        blockChain.setExtDetailHash(detailHash);
    }


    private void handleChainContent(BrainCheckItemTask checkItemTask,BlockChain blockChain){
        String[] sceneNameArray = checkItemTask.getParentNoteNames().split(",");
        BlockChainContent blockChainContent = new BlockChainContent();
        blockChainContent.setTaskId(checkItemTask.getItemTaskId());
        blockChainContent.setItemName(checkItemTask.getItemName());
        blockChainContent.setSceneName(sceneNameArray[0]);
        blockChainContent.setModelName(sceneNameArray[1]);
        SleuthCheckProject checkProject = checkProjectService.findByProjectId(checkItemTask.getProjectId());
        if(Objects.nonNull(checkProject)){
            String projectName = checkProject.getProjectName();
            SleuthCheckPlan sleuthCheckPlan = checkPlanService.oneByPlanId(checkProject.getPlanId());
            String planName = Objects.nonNull(sleuthCheckPlan) ? sleuthCheckPlan.getPlanName() : "";
            blockChainContent.setPlanId(String.valueOf(sleuthCheckPlan.getPlanId()));
            blockChainContent.setPlanName(planName);
            blockChainContent.setProjectName(projectName);
            blockChainContent.setProjectId(String.valueOf(checkItemTask.getProjectId()));
        }

        BrainProjectProductionBatchRel queryRel = query(checkItemTask);
        if(Objects.nonNull(queryRel)){
            blockChainContent.setGoodsCode(queryRel.getGoodsCode());
            blockChainContent.setGoodsName(queryRel.getGoodsName());
            blockChainContent.setCategoryUniqueCode(queryRel.getCategoryUniqueCode());
            blockChainContent.setProductionBatchId(queryRel.getProductionBatchId());
            blockChainContent.setBatchNo(queryRel.getBatchNo());
        }
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(checkItemTask.getCategoryUniqueCode());
        if(Objects.nonNull(categoryBaseBo)){
            blockChainContent.setCategoryName(categoryBaseBo.getCategoryName());
        }
        blockChainContent.setItemId(String.valueOf(checkItemTask.getProjectNodeSettingId()));
        blockChainContent.setEnterpriseId(checkItemTask.getEnterpriseId());
        blockChainContent.setEnterpriseName(checkItemTask.getEnterpriseName());

        blockChainContent.setResult(ItemResultCodeEnum.parseCode(checkItemTask.getResultCode()));
        blockChainContent.setTaskDetailHash(blockChain.getExtDetailHash());
        String contentValue = JsonUtil.toJson(blockChainContent);
        blockChain.setBlockChainContent(contentValue);
        blockChain.setBlockChainHash(String.valueOf(contentValue.hashCode()));
    }


    private BrainProjectProductionBatchRel query(BrainCheckItemTask checkItemTask){
        BrainProjectProductionBatchRel batchRel = new BrainProjectProductionBatchRel();
        batchRel.setProjectId(checkItemTask.getProjectId());
        batchRel.setProductionBatchId(checkItemTask.getProductionBatchId());
        batchRel.setEnterpriseId(checkItemTask.getEnterpriseId());
        batchRel.setCategoryUniqueCode(checkItemTask.getCategoryUniqueCode());
        batchRel.setBatchNo(checkItemTask.getBatchNo());
        batchRel.setDeleteFlag(YesOrNo._0.getCode());
        BrainProjectProductionBatchRel queryRel = projectProductionBatchRelService.selectOne(batchRel);
        return queryRel;
    }



    private String bizUUid(BrainCheckItemTask task){
        if(!StringUtils.isEmpty(task.getEnnCode())){
            return task.getEnnCode();
        }
        BrainProjectProductionBatchRel batchRel = new BrainProjectProductionBatchRel();
        batchRel.setProductionBatchId(task.getProductionBatchId());
        batchRel.setBatchNo(task.getBatchNo());
        batchRel.setEnterpriseId(task.getEnterpriseId());
        batchRel.setCategoryUniqueCode(task.getCategoryUniqueCode());
        batchRel.setProjectId(task.getProjectId());
        BrainProjectProductionBatchRel queryBatchRel = projectProductionBatchRelService.selectOne(batchRel);
        if(Objects.nonNull(queryBatchRel)){
            String stringValue = queryBatchRel.getCategoryUniqueCode()+queryBatchRel.getEnterpriseId()+queryBatchRel.getBatchNo()+queryBatchRel.getGoodsCode();
            return String.valueOf(stringValue.hashCode());
        }
        return "";
    }
}
