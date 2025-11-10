package cn.ygyg.quality.sleuth.application.service.impl;

import cn.hutool.core.date.DateTime;
import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.CustomerHandler;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.bo.CategoryBaseBo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemInfoBo;
import cn.ygyg.quality.sleuth.application.service.api.ControlCenterAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.bo.GoodsBatchProjectItemBo;
import cn.ygyg.quality.sleuth.application.model.cmd.HandleSampleItemCmd;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainCheckItemTask;
import cn.ygyg.quality.sleuth.core.domain.model.ItemValueModel;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemSampleSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemTaskCountParam;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.TaskItemQueryCmd;
import cn.ygyg.quality.sleuth.application.service.api.QualityCenterAppService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProBatchSearchCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.trace.client.dto.param.ProductionPlanCountParam;
import cn.ygyg.quality.trace.client.dto.vo.ProductionPlanCountVo;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.Collator;
import java.util.*;
import java.util.stream.Collectors;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/12/11 10:27
 */
@Service
public class QualityCenterAppServiceImpl implements QualityCenterAppService {


    @Autowired
    SleuthCheckProjectService sleuthCheckProjectService;

    @Autowired
    GoodsDataHandler goodsDataHandler;

    @Autowired
    BrainProjectProductionBatchRelService brainProjectProductionBatchRelService;

    @Autowired
    BrainCheckItemTaskService checkItemTaskService;

    @Autowired
    SleuthCheckProjectService checkProjectService;

    @Autowired
    BrainCheckItemTaskDetailService checkItemTaskDetailService;

    @Autowired
    EnterpriseHandler enterpriseHandler;

    @Autowired
    ControlCenterAppService controlCenterAppService;

    @Autowired
    QualityTraceHandler qualityTraceHandler;

    @Autowired
    CustomerHandler customerHandler;

    @Autowired
    SleuthCheckStatisticsService sleuthCheckStatisticsService;


    @Override
    public List<CategoryBaseBo> projectCategoryList(Long enterpriseId) {
        List<Integer> stateList = Lists.newArrayList(ProjectStateEnum.VALID.getCode(),ProjectStateEnum.INVALID.getCode());
        List<SleuthCheckProject> projectList = sleuthCheckProjectService.selectByStatesAndEntId(enterpriseId,stateList);
        if (CollectionUtils.isEmpty(projectList)) {
            return Lists.newArrayList();
        }
        List<String> categoryUniqueCodes = projectList.stream()
                .sorted(Comparator.comparing(SleuthCheckProject::getCreateTime))
                .map(x -> x.getCategoryUniqueCode()).distinct().collect(Collectors.toList());
        List<CategoryBaseBo> baseBoList = goodsDataHandler.selectCategoryByUniqueCodes(categoryUniqueCodes);
        Map<String, CategoryBaseBo> uniqueCodeMapInfo = baseBoList.stream().collect(Collectors.toMap(CategoryBaseBo::getCategoryUniqueCode, x -> x, (k1, k2) -> k1));
        return categoryUniqueCodes.stream().map(itemCode -> uniqueCodeMapInfo.get(itemCode))
                .filter(Objects::nonNull).collect(Collectors.toList());
    }

    /**
     * 统计批次不合格的无效的
     * @param batchRels
     * @return
     */
    private Pair<List<EntBatchResultCountBo>,List<BatchCheckedCountBo>> countByEntBatchInfo(List<GoodsBatchInfoBo> batchRels){
        List<Long> entIds = batchRels.stream().map(x -> x.getEnterpriseId()).distinct().collect(Collectors.toList());
        List<Long> proBatchIds = batchRels.stream().map(x -> x.getProductionBatchId()).collect(Collectors.toList());

        List<String> categoryUniqueCodes = batchRels.stream().map(x->x.getCategoryUniqueCode()).distinct().collect(Collectors.toList());
        List<String> batchNos = batchRels.stream().map(x->x.getBatchNo()).distinct().collect(Collectors.toList());
        List<Long> projectIds = batchRels.stream().map(x->x.getProjectId()).distinct().collect(Collectors.toList());
        //批次完检数统计
        List<BatchCheckedCountBo> batchCheckedCountBos = sleuthCheckStatisticsService.queryBatchCheckedCount(batchNos,categoryUniqueCodes,entIds,projectIds);

        ItemTaskCountParam taskCountParam = new ItemTaskCountParam();
        taskCountParam.setEnterpriseIds(entIds);
        taskCountParam.setProductionBatchIds(proBatchIds);
        //不合格和 无效状态
        taskCountParam.setResultCodes(Lists.newArrayList(ItemResultCodeEnum.UNQUALIFIED.getCode(),ItemResultCodeEnum.INVALID.getCode()));
        //异常、无效、不达标统计
        List<EntBatchResultCountBo> countBos = checkItemTaskService.selectByEntIdAndBatchId(taskCountParam);
        return Pair.of(countBos,batchCheckedCountBos);
    }


    /**
     * 查询一码追溯生产数量
     * @param batchRels
     * @return
     */
    private Map<String, ProductionPlanCountVo> queryProductionNum(List<GoodsBatchInfoBo> batchRels){
        List<Long> prodBatchIds = batchRels.stream().map(x->x.getProductionBatchId()).distinct().collect(Collectors.toList());
        Map<String, ProductionPlanCountVo> batchIdGoodsCodeMapCount = qualityTraceHandler.queryProductPlans(Lists.newArrayList(),prodBatchIds).stream()
                .collect(Collectors.toMap(x->String.valueOf(x.getBatchId()),x->x,(k1, k2)->k1));
        return batchIdGoodsCodeMapCount;
    }


    @Override
    public PagedResultVo<GoodsBatchInfoBo> search(ProBatchSearchCmd searchCmd) {
        Page<GoodsBatchInfoBo> batchRelsPage = brainProjectProductionBatchRelService.selectGoodsListByParam(searchCmd);
        if (CollectionUtils.isEmpty(batchRelsPage.getResult())) {
            return new PagedResultVo<>(batchRelsPage,Lists.newArrayList());
        }
        List<GoodsBatchInfoBo> batchRels = batchRelsPage.getResult();
        //统计不合格和无效的数量
        Pair<List<EntBatchResultCountBo>,List<BatchCheckedCountBo>> listPair = countByEntBatchInfo(batchRels);
        //异常、无效、不达标
        List<EntBatchResultCountBo> countBos = listPair.getKey();
        //批次完检数统计
        List<BatchCheckedCountBo> checkedBatchList = listPair.getValue();
        //查询类目信息
        List<String> categoryUniqueCodes = batchRels.stream().map(x -> x.getCategoryUniqueCode()).distinct().collect(Collectors.toList());
        Map<String, CategoryBaseBo> categoryUniqueCodeMapInfo = goodsDataHandler.selectCategoryByUniqueCodes(categoryUniqueCodes)
                .stream().collect(Collectors.toMap(x -> x.getCategoryUniqueCode(), x -> x, (k1, k2) -> k1));
        //批次单品数
        Map<String,Long> batchIdCategoryCodeMapCount = countByProductionInfo(batchRels);

        //查询一码追溯生产数量
        Map<String, ProductionPlanCountVo> batchIdGoodsCodeMapCount = queryProductionNum(batchRels);
        //查询企业名称
        List<Long> entIdLists = batchRels.stream().map(x->x.getEnterpriseId()).distinct().collect(Collectors.toList());
        Map<Long,String> entIdMapName = customerHandler.batchEntName(entIdLists);
        //组装最终结果
        List<GoodsBatchInfoBo> resultList = batchRels.stream().map(goodsDataInfoBo -> {
            CategoryBaseBo categoryBaseBo = categoryUniqueCodeMapInfo.getOrDefault(goodsDataInfoBo.getCategoryUniqueCode(),new CategoryBaseBo());
            goodsDataInfoBo.setCategoryName(categoryBaseBo.getCategoryName());
            goodsDataInfoBo.setCategoryNamePath(categoryBaseBo.getCategoryNamePath());

            //预警数量（不合格的和无效的）
            EntBatchResultCountBo entBatchResultCountBo = countBos.stream()
                    .filter(x -> x.getEnterpriseId().compareTo(goodsDataInfoBo.getEnterpriseId()) == 0)
                    .filter(x -> x.getProductionBatchId().compareTo(goodsDataInfoBo.getProductionBatchId()) == 0).findAny().orElse(null);

            //批次完检数
            BatchCheckedCountBo batchCheckedCountBo = checkedBatchList.stream()
                    .filter(y->Objects.equals(y.getCategoryUniqueCode(),goodsDataInfoBo.getCategoryUniqueCode()))
                    .filter(y->Objects.equals(y.getBatchNo(),goodsDataInfoBo.getBatchNo()))
                    .filter(y->Objects.equals(y.getEnterpriseId(),goodsDataInfoBo.getEnterpriseId()))
                    .filter(y->Objects.equals(y.getProjectId(),goodsDataInfoBo.getProjectId()))
                    .findAny().orElse(null);

            goodsDataInfoBo.setUnQualifiedCount(entBatchResultCountBo == null ? 0 : entBatchResultCountBo.getUnqualifiedNum());//不合格的
            goodsDataInfoBo.setInvalidCount(entBatchResultCountBo == null ? 0 : entBatchResultCountBo.getInvalidNum());//无效的
            goodsDataInfoBo.setNotComplianceNum(entBatchResultCountBo == null ? 0 : entBatchResultCountBo.getNotComplianceNum());//不达标
            Integer countSum = goodsDataInfoBo.getInvalidCount() + goodsDataInfoBo.getUnQualifiedCount();
            goodsDataInfoBo.setNotHandledWarningCount(countSum);
            goodsDataInfoBo.setBatchOverCheckedNum(batchCheckedCountBo==null?0:batchCheckedCountBo.getNum());

            goodsDataInfoBo.setEnterpriseName(entIdMapName.getOrDefault(goodsDataInfoBo.getEnterpriseId(),""));
            goodsDataInfoBo.setUniqueStringCode(UUID.randomUUID().toString());
            //一码追溯生产数量
            ProductionPlanCountVo productionPlanCountVo = batchIdGoodsCodeMapCount.get(String.valueOf(goodsDataInfoBo.getProductionBatchId()));
            Integer productionNum = Objects.isNull(productionPlanCountVo) ? 0 : productionPlanCountVo.getPlanProductCount();
            goodsDataInfoBo.setProductionNum(Long.valueOf(productionNum));
            String dateString = StringUtils.isEmpty(goodsDataInfoBo.getProductionDate()) ?"" : new DateTime(goodsDataInfoBo.getProductionDate()).toString(DateUtil.FMT_DEFAULT_DATA);
            goodsDataInfoBo.setProductionDate(dateString);
            //已生产数量
            String key = goodsDataInfoBo.getProductionBatchId() + "#" + goodsDataInfoBo.getEnterpriseId() + "#" + goodsDataInfoBo.getCategoryUniqueCode();
            Long producedNum = batchIdCategoryCodeMapCount.getOrDefault(key, 0L);
            goodsDataInfoBo.setProducedNum(producedNum);
            return goodsDataInfoBo;
        }).collect(Collectors.toList());

        PagedResultVo pagedResultVo = new PagedResultVo(batchRelsPage, resultList);
        return pagedResultVo;
    }

    /**
     * 批次单品数统计
     *
     * @param batchRels
     * @return
     */
    public Map<String, Long> countByProductionInfo(List<GoodsBatchInfoBo> batchRels) {
        List<Long> proBatchIds = batchRels.stream().map(x -> x.getProductionBatchId()).distinct().collect(Collectors.toList());
        List<Long> entIds = batchRels.stream().map(x -> x.getEnterpriseId()).distinct().collect(Collectors.toList());
        List<String> categoryUniqueCodes = batchRels.stream().map(x -> x.getCategoryUniqueCode()).distinct().collect(Collectors.toList());
        return checkItemTaskService.selectProducedNumByBatchInfo(proBatchIds, entIds, categoryUniqueCodes).stream()
                .collect(Collectors.toMap(x -> x.getProductionBatchId() + "#" + x.getEnterpriseId() + "#" + x.getCategoryUniqueCode(), x -> x.getCodeNum(), (k1, k2) -> k1));
    }


    @Override
    public List<GoodsBatchProjectItemBo> projectItem(TaskItemQueryCmd queryCmd) {
        List<Integer> codeStates = Lists.newArrayList(ItemResultCodeEnum.UNQUALIFIED.getCode(),ItemResultCodeEnum.INVALID.getCode());
        queryCmd.setResultCodes(codeStates);
        List<ProjectItemTaskNodeBo> taskList = checkItemTaskService.selectByBatchIdAndEntId(queryCmd);
        if (CollectionUtils.isEmpty(taskList)) {
            return Lists.newArrayList();
        }
        List<Long> projectIds = taskList.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        Map<Long, SleuthCheckProject> projectIdMapInfo = checkProjectService.selectList(projectIds)
                .stream().collect(Collectors.toMap(SleuthCheckProject::getProjectId, x -> x, (k1, k2) -> k1));

        ItemTaskCountParam taskCountParam = new ItemTaskCountParam();
        taskCountParam.setEnterpriseIds(Lists.newArrayList(queryCmd.getEnterpriseId()));
        taskCountParam.setProductionBatchIds(Lists.newArrayList(queryCmd.getProductionBatchId()));
        //不合格和无效状态
        taskCountParam.setResultCodes(codeStates);
        List<ItemEntBatchCountBo> countBos = checkItemTaskService.itemCountByEntIdAndBatchId(taskCountParam);

        List<GoodsBatchProjectItemBo> itemBos = taskList.stream().map(item -> {
            GoodsBatchProjectItemBo itemBo = new GoodsBatchProjectItemBo();
            itemBo.setItemName(item.getItemName());
            itemBo.setProjectId(item.getProjectId());
            SleuthCheckProject checkProject = projectIdMapInfo.get(item.getProjectId());
            if (Objects.nonNull(checkProject)) {
                itemBo.setProjectName(checkProject.getProjectName());
            }
            String[] nodeArray = item.getParentNoteNames().split(",|，");
            if (nodeArray != null && nodeArray.length >= 2) {
                itemBo.setSceneName(nodeArray[0]);
                itemBo.setModelName(nodeArray[1]);
            }
            itemBo.setProductionBatchId(item.getProductionBatchId());
            itemBo.setUniqueStringCode(UUID.randomUUID().toString());
            itemBo.setScopeType(item.getScopeType());
            itemBo.setScopeTypeDesc(item.getScopeType() == 1 ? "批次" : "单品");
            Integer itemCountValue = countBos.stream()
                    .filter(x->x.getItemName().equals(itemBo.getItemName()))
                    .mapToInt(ItemEntBatchCountBo::getNum).sum();
            itemBo.setNotHandledWarningCount(itemCountValue);
            return itemBo;
        }).collect(Collectors.toList());

        return itemBos;
    }


    @Override
    public PagedResultVo<ItemSampleSearchBo> searchSampleList(ItemSampleSearchCmd searchCmd) {
        /**
         * 查询合格的或者不合格未处理的
         */
        searchCmd.setDisposeCode(DisposeStateEnum.NOT_HANDLE.getCode());
        searchCmd.setResultCodes(Lists.newArrayList(ItemResultCodeEnum.UNQUALIFIED.getCode(),ItemResultCodeEnum.INVALID.getCode()));
        Page<ItemSampleSearchBo> page = checkItemTaskService.searchSampleList(searchCmd);
        List<ItemSampleSearchBo> searchBos = page.getResult();
        searchBos.forEach(item -> {
            List<ItemInfoBo> standardList = controlCenterAppService.itemInfo(item.getItemTaskId());
            List<ItemValueModel> modelList = standardList.stream().map(x -> {
                ItemValueModel itemValueModel = BeanMapperUtils.copyProperties(x, ItemValueModel.class);
                //实测对比计划，检测项名称取计划项名称
                String itemName = Objects.equals(x.getRuleConditionCode(),PlanNodeItemRuleConditionEnum.JHvsBZ.name()) ? x.getJhValueName():x.getSzValueName();
                itemValueModel.setItemName(itemName);
                itemValueModel.setItemTaskId(item.getItemTaskId());
                itemValueModel.setStandardType(x.getStandardType());
                itemValueModel.setComputeType(x.getComputeType());
                //检测数据来源
                itemValueModel.setSourceType(DetectSourceTypeEnum.parseCode(x.getRuleConditionCode()));
                String standardSourceType = Objects.equals(x.getRuleConditionCode(), PlanNodeItemRuleConditionEnum.SCvsJH.name()) ? "供应商生产计划" : "产品质量标准";
                itemValueModel.setStandardSourceType(standardSourceType);
                //检测项的结论
                itemValueModel.setResultCodeDesc(ItemResultCodeEnum.parseCode(x.getResultCode()));
                String warning = x.getResultCode() ==ItemResultCodeEnum.UNQUALIFIED.getCode() ? x.getWarning() :
                        x.getResultCode() == ItemResultCodeEnum.INVALID.getCode() ? "未获取校验内容" : "";
                itemValueModel.setWarning(warning);
                return itemValueModel;
            }).collect(Collectors.toList());
            item.setValueModels(modelList);
            Date checkTime = Objects.isNull(item.getIotCheckTime()) ? item.getCreateTime() : item.getIotCheckTime();
            item.setIotCheckTime(checkTime);
        });
        PagedResultVo pagedResultVo = new PagedResultVo(page, searchBos);
        return pagedResultVo;
    }

    @Override
    public void handle(HandleSampleItemCmd sampleItemCmd) {
        Long itemTaskId = sampleItemCmd.getItemTaskId();
        BrainCheckItemTask brainCheckItemTask = checkItemTaskService.selectById(itemTaskId);
        if (Objects.isNull(brainCheckItemTask)) {
            throw new ServiceException("质检项任务没查到");
        }
        if (brainCheckItemTask.getDisposeCode() == DisposeStateEnum.HANDLED.getCode()) {
            throw new ServiceException("已经处理过了");
        }
        BrainCheckItemTask updateTask = new BrainCheckItemTask();
        updateTask.setItemTaskId(brainCheckItemTask.getItemTaskId());
        updateTask.setDisposeCode(DisposeStateEnum.HANDLED.getCode());
        String jsonString = JsonUtil.toJson(sampleItemCmd);
        updateTask.setDisposeInfo(jsonString);
        checkItemTaskService.update(updateTask);
    }


    @Override
    public List<EnterpriseInfoBo> selectAllEnterprise(String categoryUniqueCode) {
        List<Integer> states = Lists.newArrayList(ProjectStateEnum.VALID.getCode(), ProjectStateEnum.INVALID.getCode());
        List<Long> entIds = checkProjectService.selectValidProject(states,categoryUniqueCode);
        List<EnterpriseInfoBo> list = enterpriseHandler.queryEnterpriseInfoByIds(entIds)
                .stream().map(x -> {
                    EnterpriseInfoBo enterpriseInfoBo = new EnterpriseInfoBo();
                    enterpriseInfoBo.setEnterpriseId(x.getEnterpriseId());
                    enterpriseInfoBo.setEnterpriseName(x.getEnterpriseName());
                    return enterpriseInfoBo;
                })
                .sorted(new Comparator<EnterpriseInfoBo>() {
                    @Override
                    public int compare(EnterpriseInfoBo o1, EnterpriseInfoBo o2) {
                        Comparator comparator = Collator.getInstance(Locale.CHINA);
                        return comparator.compare(o1.getEnterpriseName(),o2.getEnterpriseName());
                    }
                })
                .collect(Collectors.toList());

        return list;
    }

    @Override
    public List<EnterpriseInfoBo> selectAllProjectEnterprise(){
        List<Integer> states = Arrays.stream(ProjectStateEnum.values()).map(x->x.getCode()).collect(Collectors.toList());
        List<Long> entIds = checkProjectService.selectValidProject(states,null);
        List<EnterpriseInfoBo> list = enterpriseHandler.queryEnterpriseInfoByIds(entIds)
                .stream().map(x -> {
                    EnterpriseInfoBo enterpriseInfoBo = new EnterpriseInfoBo();
                    enterpriseInfoBo.setEnterpriseId(x.getEnterpriseId());
                    enterpriseInfoBo.setEnterpriseName(x.getEnterpriseName());
                    return enterpriseInfoBo;
                }).collect(Collectors.toList());
        return list;
    }
}
