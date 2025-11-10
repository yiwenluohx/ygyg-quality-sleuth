package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.HalfCheckItemTaskDetailBo;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.DetailExtInfoCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchDetailSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.RawBatchSearchCmd;
import cn.ygyg.quality.sleuth.application.service.api.RawMaterialAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawBatchDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawProjectItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.RawSnProjectItemResultBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.RawBatchItemQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author chenzhongyu
 * @version 1.0.0
 * @date: 2023/3/15 15:20
 * @menu
 */
@Service
public class RawMaterialAppServiceImpl implements RawMaterialAppService {

    @Autowired
    private BrainHalfCheckItemTaskService halfCheckItemTaskService;
    @Autowired
    private BrainCheckItemTaskService brainCheckItemTaskService;
    @Autowired
    private BrainHalfCheckItemTaskDetailService halfCheckItemTaskDetailService;
    @Autowired
    private BrainOperateCheckItemTaskService operateCheckItemTaskService;
    @Autowired
    private GoodsDataHandler goodsDataHandler;
    @Autowired
    private SleuthCheckProjectService sleuthCheckProjectService;

    @Override
    public PagedResultVo<RawBatchSearchBo> rawBatchSearch(RawBatchSearchCmd rawBatchSearchCmd) {
        RawBatchCmd rawBatchCmd = BeanMapperUtils.copyProperties(rawBatchSearchCmd, RawBatchCmd.class);
        //查询列表
        Page<RawBatchBo> rawBatchBos = halfCheckItemTaskService.rawBatchSearch(rawBatchCmd);
        if (rawBatchBos.isEmpty()) {
            return PageConverter.pagedResult(rawBatchSearchCmd.getPageNum(), rawBatchSearchCmd.getPageSize());
        }
        List<String> rawMaterialBatchNoList = rawBatchBos.getResult().stream().map(RawBatchBo::getRawMaterialBatchNo).collect(Collectors.toList());
        List<String> categoryUniqueCodes = rawBatchBos.getResult().stream().map(RawBatchBo::getCategoryUniqueCode).collect(Collectors.toList());
        //数据统计合格
        List<RawBatchBo> qualifiedCount = halfCheckItemTaskService.selectRawMaterialCount(rawMaterialBatchNoList, ItemResultCodeEnum.QUALIFIED.getCode(),categoryUniqueCodes);
        Map<String, Integer> qualifiedMap = qualifiedCount.stream().collect(Collectors.toMap(a -> a.getRawMaterialBatchNo()+a.getCategoryUniqueCode() + a.getEnterpriseId(), b -> b.getQualifiedCount()));
        //不合格
        List<RawBatchBo> disqualificationCount = halfCheckItemTaskService.selectRawMaterialCount(rawMaterialBatchNoList, ItemResultCodeEnum.UNQUALIFIED.getCode(),categoryUniqueCodes);
        Map<String, Integer> disqualificationMap = disqualificationCount.stream().collect(Collectors.toMap(a -> a.getRawMaterialBatchNo()+a.getCategoryUniqueCode() + a.getEnterpriseId(), b -> b.getQualifiedCount()));
        //无效
        List<RawBatchBo> loseEfficacyCount = halfCheckItemTaskService.selectRawMaterialCount(rawMaterialBatchNoList, ItemResultCodeEnum.INVALID.getCode(),categoryUniqueCodes);
        Map<String, Integer> loseEfficacyMap = loseEfficacyCount.stream().collect(Collectors.toMap(a -> a.getRawMaterialBatchNo()+a.getCategoryUniqueCode() + a.getEnterpriseId(), b -> b.getQualifiedCount()));
        List<String> codes = rawBatchBos.getResult().stream().map(RawBatchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        //组装数据
        rawBatchBos.getResult().stream().forEach(x -> {
            Integer qualified = qualifiedMap.get(x.getRawMaterialBatchNo()+x.getCategoryUniqueCode()  + x.getEnterpriseId());
            x.setQualifiedCount(qualified == null ? 0 : qualified);
            Integer disqualification = disqualificationMap.get(x.getRawMaterialBatchNo()+x.getCategoryUniqueCode() + x.getEnterpriseId());
            x.setDisqualificationCount(disqualification == null ? 0 : disqualification);
            Integer loseEfficacy = loseEfficacyMap.get(x.getRawMaterialBatchNo()+x.getCategoryUniqueCode()  + x.getEnterpriseId());
            x.setLoseEfficacyCount(loseEfficacy == null ? 0 : loseEfficacy);
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();
            if (optFirst.isPresent()) {
                x.setCategoryName(optFirst.get().getCategoryName());
            }
        });
        List<RawBatchSearchBo> rawBatchSearchBos = BeanMapperUtils.copyProperties(rawBatchBos.getResult(), RawBatchSearchBo.class);
        PagedResultVo<RawBatchSearchBo> resultVo = new PagedResultVo<>(rawBatchBos, rawBatchSearchBos);
        resultVo.setTotal(rawBatchBos.getTotal());
        return resultVo;
    }

    @Override
    public List<RawBatchProjectItemBo> rawProjectItemSearch(RawBatchSearchCmd rawBatchSearchCmd) {
        //查询原材料任务的相关信息
        RawBatchCmd rawBatchCmd = BeanMapperUtils.copyProperties(rawBatchSearchCmd, RawBatchCmd.class);
        List<RawProjectItemBo> taskList = halfCheckItemTaskService.rawProjectItemSearch(rawBatchCmd);
        if (CollectionUtils.isEmpty(taskList)) {
            return Lists.newArrayList();
        }
        List<Long> projectIds = taskList.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        Map<Long, SleuthCheckProject> projectIdMapInfo = sleuthCheckProjectService.selectList(projectIds)
                .stream().collect(Collectors.toMap(SleuthCheckProject::getProjectId, x -> x, (k1, k2) -> k1));
        //查询预警数
        List<String> itemNameList = taskList.stream().map(RawProjectItemBo::getItemName).collect(Collectors.toList());
        List<RawProjectItemBo> earlyWarningCountList = halfCheckItemTaskService.selectEarlyWarning(itemNameList, rawBatchSearchCmd.getEnterpriseId(), rawBatchSearchCmd.getRawMaterialBatchNo(), rawBatchSearchCmd.getCategoryUniqueCode());
        Map<String, Integer> earlyWarningMap = earlyWarningCountList.stream().collect(Collectors.toMap(a -> a.getItemName(), b -> b.getNotHandledWarningCount()));

        taskList.stream().forEach(item -> {

            SleuthCheckProject checkProject = projectIdMapInfo.get(item.getProjectId());
            if (Objects.nonNull(checkProject)) {
                item.setProjectName(checkProject.getProjectName());
            }
            String[] nodeArray = item.getParentNoteNames().split(",|，");
            if (nodeArray != null && nodeArray.length >= 2) {
                item.setSceneName(nodeArray[0]);
                item.setModelName(nodeArray[1]);
            }
            item.setNotHandledWarningCount(earlyWarningMap.get(item.getItemName()));
        });
        List<RawBatchProjectItemBo> rawBatchProjectItemBos = BeanMapperUtils.copyProperties(taskList, RawBatchProjectItemBo.class);

        return rawBatchProjectItemBos;
    }

    @Override
    public PagedResultVo<RawBatchTaskSearchBo> rawBatchTaskSearch(RawBatchSearchCmd rawBatchSearchCmd) {
        RawBatchCmd rawBatchCmd = BeanMapperUtils.copyProperties(rawBatchSearchCmd, RawBatchCmd.class);
        //查询列表
        Page<BrainHalfCheckItemTask> rawBatchBos = halfCheckItemTaskService.rawBatchTaskSearch(rawBatchCmd);
        if (rawBatchBos.isEmpty()) {
            return PageConverter.pagedResult(rawBatchSearchCmd.getPageNum(), rawBatchSearchCmd.getPageSize());
        }
        //查询详情信息
        List<Long> taskIds = rawBatchBos.getResult().stream().map(BrainHalfCheckItemTask::getHalfItemTaskId).collect(Collectors.toList());
        List<RawBatchTaskSearchBo> rawBatchTaskSearchBos = new ArrayList<>();
        List<BrainHalfCheckItemTaskDetail> halfCheckItemTaskDetails = halfCheckItemTaskDetailService.selectTaskDetail(taskIds);
        //详情信息根据任务id分组
        Map<Long, List<BrainHalfCheckItemTaskDetail>> taskDetailMap = halfCheckItemTaskDetails.stream().collect(Collectors.groupingBy(BrainHalfCheckItemTaskDetail::getHalfItemTaskId));
        //组装数据
        rawBatchBos.getResult().forEach(x -> {
            RawBatchTaskSearchBo rawBatchTaskSearchBo = new RawBatchTaskSearchBo();
            rawBatchTaskSearchBo.setRawMaterialBatchNo(x.getRawMaterialBatchNo());
            rawBatchTaskSearchBo.setHalfItemTaskId(x.getHalfItemTaskId());
            rawBatchTaskSearchBo.setCheckTime(x.getIotCheckTime() == null ? DateUtil.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            rawBatchTaskSearchBo.setResultCode(x.getResultCode());
            rawBatchTaskSearchBo.setResultCodeName(ItemResultCodeEnum.parseCode(x.getResultCode()));
            //组装项信息
            List<BrainHalfCheckItemTaskDetail> itemTaskDetail = taskDetailMap.get(x.getHalfItemTaskId());
            List<HalfCheckItemTaskDetailBo> halfCheckItemTaskDetailList = getRawItemInfo(itemTaskDetail);

            rawBatchTaskSearchBo.setHalfCheckItemTaskDetails(halfCheckItemTaskDetailList);
            rawBatchTaskSearchBos.add(rawBatchTaskSearchBo);
        });

        PagedResultVo<RawBatchTaskSearchBo> tPagedResultVo = new PagedResultVo<>(rawBatchBos, rawBatchTaskSearchBos);
        tPagedResultVo.setTotal(rawBatchBos.getTotal());
        return tPagedResultVo;
    }

    private List<HalfCheckItemTaskDetailBo> getRawItemInfo(List<BrainHalfCheckItemTaskDetail> itemTaskDetail) {
        List<HalfCheckItemTaskDetailBo> halfCheckItemTaskDetailList = new ArrayList<>();
        itemTaskDetail.forEach(item -> {

            HalfCheckItemTaskDetailBo itemInfoBo = BeanMapperUtils.copyProperties(item, HalfCheckItemTaskDetailBo.class);
            itemInfoBo.setDetectSourceType(DetectSourceTypeEnum.parseName(item.getDetectSourceType()));
            //获取相关配置信息
            StandardItemSetting setting = null;
            if (!StringUtils.isEmpty(item.getRuleConfig())) {
                ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(item.getRuleConfig(), ProjectItemRuleConfig.class);
                setting = projectItemRuleConfig.getStandardItemSetting();
                if (Objects.nonNull(setting)) {
                    itemInfoBo.setComputeType(setting.getComputeType());
                    itemInfoBo.setStandardType(setting.getStandardType());
                }
                //当时计划对比标准时，展示计划值名称
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.JHvsBZ.name())) {
                    itemInfoBo.setItemName(projectItemRuleConfig.getJhValueName());
                    itemInfoBo.setSzValueName(projectItemRuleConfig.getJhValueName());
                } else {
                    itemInfoBo.setSzValueName(projectItemRuleConfig.getSzValueName());
                }
                //当实测对比标准取实测值名称
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.SCvsBZ.name())) {
                    itemInfoBo.setItemName(projectItemRuleConfig.getSzValueName());
                }
                //当实测对比计划时项名称取值
                if (projectItemRuleConfig.getRuleConditionCode().equals(PlanNodeItemRuleConditionEnum.SCvsJH.name())) {
                    itemInfoBo.setItemName(projectItemRuleConfig.getSzValueName());
                }
                itemInfoBo.setRuleConditionName(projectItemRuleConfig.getRuleConditionName());
                itemInfoBo.setRuleConditionCode(projectItemRuleConfig.getRuleConditionCode());
                itemInfoBo.setJhValueName(projectItemRuleConfig.getJhValueName());
                if (item.getResultCode() != ItemResultCodeEnum.QUALIFIED.getCode()) {
                    itemInfoBo.setWarning(projectItemRuleConfig.getWarning());
                }
                String standardSourceType = Objects.equals(projectItemRuleConfig.getRuleConditionCode(), PlanNodeItemRuleConditionEnum.SCvsJH.name()) ? "供应商生产计划" : "产品质量标准";
                itemInfoBo.setStandardSourceType(standardSourceType);
            }

            if (Objects.nonNull(setting)) {
                if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
                    if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                        itemInfoBo.setSetting(standardRationSetting);
                    }
                    if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                        itemInfoBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
                    itemInfoBo.setQualitativeSetting(qualitativeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
                    itemInfoBo.setJudgeSetting(judgeSetting);
                }
                if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
                    itemInfoBo.setEnumsSetting(enumsSetting);
                }
            }
            halfCheckItemTaskDetailList.add(itemInfoBo);
        });

        return halfCheckItemTaskDetailList;
    }

    @Override
    public PagedResultVo<RawBatchSearchBo> rawSnSearch(RawBatchSearchCmd rawBatchSearchCmd) {
        RawBatchCmd rawBatchCmd = BeanMapperUtils.copyProperties(rawBatchSearchCmd, RawBatchCmd.class);
        //查询列表
        Page<RawBatchBo> rawBatchBos = halfCheckItemTaskService.rawSnSearch(rawBatchCmd);
        if (rawBatchBos.isEmpty()) {
            return PageConverter.pagedResult(rawBatchSearchCmd.getPageNum(), rawBatchSearchCmd.getPageSize());
        }
        List<String> snCodeList = rawBatchBos.getResult().stream().map(RawBatchBo::getSnCode).collect(Collectors.toList());
        //数据统计合格
        List<RawBatchBo> qualifiedCount = halfCheckItemTaskService.selectRawMaterialSnCount(snCodeList, ItemResultCodeEnum.QUALIFIED.getCode());
        Map<String, Integer> qualifiedMap = qualifiedCount.stream().collect(Collectors.toMap(a -> a.getSnCode() + a.getEnterpriseId(), b -> b.getQualifiedCount()));
        //不合格
        List<RawBatchBo> disqualificationCount = halfCheckItemTaskService.selectRawMaterialSnCount(snCodeList, ItemResultCodeEnum.UNQUALIFIED.getCode());
        Map<String, Integer> disqualificationMap = disqualificationCount.stream().collect(Collectors.toMap(a -> a.getSnCode() + a.getEnterpriseId(), b -> b.getQualifiedCount()));
        //无效
        List<RawBatchBo> loseEfficacyCount = halfCheckItemTaskService.selectRawMaterialSnCount(snCodeList, ItemResultCodeEnum.INVALID.getCode());
        Map<String, Integer> loseEfficacyMap = loseEfficacyCount.stream().collect(Collectors.toMap(a -> a.getSnCode() + a.getEnterpriseId(), b -> b.getQualifiedCount()));
        List<String> codes = rawBatchBos.getResult().stream().map(RawBatchBo::getCategoryUniqueCode).collect(Collectors.toList());
        List<CategoryBaseBo> categoryBaseBos = goodsDataHandler.selectCategoryByUniqueCodes(codes);
        //组装数据
        rawBatchBos.getResult().stream().forEach(x -> {
            Integer qualified = qualifiedMap.get(x.getSnCode() + x.getEnterpriseId());
            x.setQualifiedCount(qualified == null ? 0 : qualified);
            Integer disqualification = disqualificationMap.get(x.getSnCode() + x.getEnterpriseId());
            x.setDisqualificationCount(disqualification == null ? 0 : disqualification);
            Integer loseEfficacy = loseEfficacyMap.get(x.getSnCode() + x.getEnterpriseId());
            x.setLoseEfficacyCount(loseEfficacy == null ? 0 : loseEfficacy);
            Optional<CategoryBaseBo> optFirst = categoryBaseBos.stream().filter(j -> j.getCategoryUniqueCode().equals(x.getCategoryUniqueCode())).findFirst();
            if (optFirst.isPresent()) {
                x.setCategoryName(optFirst.get().getCategoryName());
            }
        });
        List<RawBatchSearchBo> rawBatchSearchBos = BeanMapperUtils.copyProperties(rawBatchBos.getResult(), RawBatchSearchBo.class);
        PagedResultVo<RawBatchSearchBo> resultVo = new PagedResultVo<>(rawBatchBos, rawBatchSearchBos);
        resultVo.setTotal(rawBatchBos.getTotal());
        return resultVo;
    }

    @Override
    public List<RawSnProjectItemBo> rawSnProjectIteSearch(RawBatchSearchCmd rawBatchSearchCmd) {
        RawBatchCmd rawBatchCmd = BeanMapperUtils.copyProperties(rawBatchSearchCmd, RawBatchCmd.class);
        //查询列表
        List<RawSnProjectItemResultBo> rawBatchBos = halfCheckItemTaskService.rawSnProjectIteSearch(rawBatchCmd);
        if (CollectionUtils.isEmpty(rawBatchBos)) {
            return new ArrayList<>();
        }
        List<Long> projectIds = rawBatchBos.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        Map<Long, SleuthCheckProject> projectIdMapInfo = sleuthCheckProjectService.selectList(projectIds)
                .stream().collect(Collectors.toMap(SleuthCheckProject::getProjectId, x -> x, (k1, k2) -> k1));

        rawBatchBos.stream().forEach(item -> {
            item.setLastCheckTime(item.getIotCheckTime() == null ? DateUtil.format(item.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(item.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            item.setResultCodeName(ItemResultCodeEnum.parseCode(item.getResultCode()));
            SleuthCheckProject checkProject = projectIdMapInfo.get(item.getProjectId());
            if (Objects.nonNull(checkProject)) {
                item.setProjectName(checkProject.getProjectName());
            }
            String[] nodeArray = item.getParentNoteNames().split(",|，");
            if (nodeArray != null && nodeArray.length >= 2) {
                item.setSceneName(nodeArray[0]);
                item.setModelName(nodeArray[1]);
            }
        });
        List<RawSnProjectItemBo> rawSnProjectItemBos = BeanMapperUtils.copyProperties(rawBatchBos, RawSnProjectItemBo.class);

        return rawSnProjectItemBos;
    }

    @Override
    public List<HalfCheckItemTaskDetailBo> rawSnItemQuery(Long taskId) {
        BrainHalfCheckItemTaskDetail param = new BrainHalfCheckItemTaskDetail();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setHalfItemTaskId(taskId);
        List<BrainHalfCheckItemTaskDetail> halfCheckItemTaskDetails = halfCheckItemTaskDetailService.selectList(param, "iot_check_time desc");
        List<HalfCheckItemTaskDetailBo> rawItemInfo = this.getRawItemInfo(halfCheckItemTaskDetails);
        return rawItemInfo;
    }

    @Override
    public PagedResultVo<RawBatchDetailSearchBo> rawBatchDetailSearch(RawBatchDetailSearchCmd rawBatchDetailSearchCmd) {
        RawBatchDetailCmd rawBatchDetailCmd = BeanMapperUtils.copyProperties(rawBatchDetailSearchCmd, RawBatchDetailCmd.class);
        Page<RawBatchDetailBo> rawBatchDetailBos = halfCheckItemTaskService.rawBatchDetailSearch(rawBatchDetailCmd);
        if (rawBatchDetailBos.isEmpty()) {
            throw new ServiceException("没有对应的原材料批次信息");
        }
        List<Long> projectIds = rawBatchDetailBos.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        Map<Long, SleuthCheckProject> projectIdMapInfo = sleuthCheckProjectService.selectList(projectIds)
                .stream().collect(Collectors.toMap(SleuthCheckProject::getProjectId, x -> x, (k1, k2) -> k1));
        //获取批次下的所有结果
        List<Long> settingIds = rawBatchDetailBos.getResult().stream().map(RawBatchDetailBo::getProjectNodeSettingId).collect(Collectors.toList());
        rawBatchDetailCmd.setSetting(settingIds);
        List<BrainHalfCheckItemTask> checkItemTasks = halfCheckItemTaskService.selectAllResultCode(rawBatchDetailCmd);
        Map<Long, List<BrainHalfCheckItemTask>> settingMap = checkItemTasks.stream().collect(Collectors.groupingBy(BrainHalfCheckItemTask::getProjectNodeSettingId));

        rawBatchDetailBos.getResult().stream().forEach(item -> {
            item.setLastCheckTime(item.getIotCheckTime() == null ? DateUtil.format(item.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(item.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            SleuthCheckProject checkProject = projectIdMapInfo.get(item.getProjectId());
            if (Objects.nonNull(checkProject)) {
                item.setProjectName(checkProject.getProjectName());
            }
            List<BrainHalfCheckItemTask> tasksResultCode = settingMap.get(item.getProjectNodeSettingId());
            List<Integer> collect = tasksResultCode.stream().map(BrainHalfCheckItemTask::getResultCode).collect(Collectors.toList());
            item.setResultCode(ItemResultCodeEnum.NOT_CHECK.getCode());
            if (collect.contains(ItemResultCodeEnum.UNQUALIFIED.getCode())) {
                item.setResultCode(ItemResultCodeEnum.UNQUALIFIED.getCode());
            }
            if (!collect.contains(ItemResultCodeEnum.UNQUALIFIED.getCode()) && collect.contains(ItemResultCodeEnum.INVALID.getCode())) {
                item.setResultCode(ItemResultCodeEnum.INVALID.getCode());
            }
            if (!collect.contains(ItemResultCodeEnum.UNQUALIFIED.getCode()) && !collect.contains(ItemResultCodeEnum.INVALID.getCode()) && collect.contains(ItemResultCodeEnum.QUALIFIED.getCode())) {
                item.setResultCode(ItemResultCodeEnum.QUALIFIED.getCode());
            }
            item.setResultCodeName(ItemResultCodeEnum.parseCode(item.getResultCode()));
            String[] nodeArray = item.getParentNoteNames().split(",|，");
            if (nodeArray != null && nodeArray.length >= 2) {
                item.setSceneName(nodeArray[0]);
                item.setModelName(nodeArray[1]);
            }
        });
        List<RawBatchDetailSearchBo> rawBatchDetailSearchBos = BeanMapperUtils.copyProperties(rawBatchDetailBos.getResult(), RawBatchDetailSearchBo.class);
        PagedResultVo<RawBatchDetailSearchBo> resultVo = new PagedResultVo<>(rawBatchDetailBos, rawBatchDetailSearchBos);
        resultVo.setTotal(resultVo.getTotal());
        return resultVo;
    }

    @Override
    public List<HalfCheckItemTaskDetailBo> rawBatchDetailQuery(String recheckCode) {
        List<BrainHalfCheckItemTask> checkItemTasks = halfCheckItemTaskService.rawBatchDetailQuery(recheckCode);

        List<Long> taskIds = checkItemTasks.stream().map(BrainHalfCheckItemTask::getHalfItemTaskId).collect(Collectors.toList());
        List<BrainHalfCheckItemTaskDetail> halfCheckItemTaskDetails = halfCheckItemTaskDetailService.selectTaskDetail(taskIds);
        //详情信息根据任务id分组
        Map<Long, List<BrainHalfCheckItemTaskDetail>> taskDetailMap = halfCheckItemTaskDetails.stream().collect(Collectors.groupingBy(BrainHalfCheckItemTaskDetail::getHalfItemTaskId));
        //组装数据
        List<HalfCheckItemTaskDetailBo> result = new ArrayList<>();
        checkItemTasks.forEach(x -> {
            //组装项信息
            List<BrainHalfCheckItemTaskDetail> itemTaskDetail = taskDetailMap.get(x.getHalfItemTaskId());
            List<HalfCheckItemTaskDetailBo> halfCheckItemTaskDetailList = getRawItemInfo(itemTaskDetail);
            halfCheckItemTaskDetailList.stream().forEach(a -> {
                if (a.getHalfItemTaskId().equals(x.getHalfItemTaskId())) {
                    a.setRecheckCount(x.getRecheckCount());
                    a.setLastCheckTime(x.getIotCheckTime() == null ? DateUtil.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
                }
            });
            result.addAll(halfCheckItemTaskDetailList);
        });
        return result;
    }

    @Override
    public RawDetailInfoBo rawDetailInfo(RawBatchDetailSearchCmd rawBatchDetailSearchCmd) {
        BrainHalfCheckItemTask param = new BrainHalfCheckItemTask();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setRawMaterialBatchNo(rawBatchDetailSearchCmd.getRawMaterialBatchNo());
        param.setSnCode(rawBatchDetailSearchCmd.getSnCode());
        param.setLatestRecheckFlag(YesOrNo._1.getCode());
        param.setCategoryUniqueCode(rawBatchDetailSearchCmd.getCategoryUniqueCode());
        List<BrainHalfCheckItemTask> checkItemTasks = halfCheckItemTaskService.selectList(param);
        if (CollectionUtils.isEmpty(checkItemTasks)) {
            return null;
        }
        RawDetailInfoBo rawDetailInfoBo = BeanMapperUtils.copyProperties(checkItemTasks.get(0), RawDetailInfoBo.class);
        CategoryBaseBo categoryBaseBo = goodsDataHandler.selectCategoryByUniqueCode(rawDetailInfoBo.getCategoryUniqueCode());
        rawDetailInfoBo.setCategoryName(categoryBaseBo.getCategoryName());
        return rawDetailInfoBo;
    }

    @Override
    public List<HalfCheckItemTaskDetailBo> rawBatchItemDetailQuery(RawBatchItemCmd rawBatchItemCmd) {
        RawBatchItemQueryCmd rawBatchItemQueryCmd = BeanMapperUtils.copyProperties(rawBatchItemCmd, RawBatchItemQueryCmd.class);
        List<BrainHalfCheckItemTask> checkItemTasks = halfCheckItemTaskService.rawBatchItemDetailQuery(rawBatchItemQueryCmd);

        List<Long> taskIds = checkItemTasks.stream().map(BrainHalfCheckItemTask::getHalfItemTaskId).collect(Collectors.toList());
        List<BrainHalfCheckItemTaskDetail> halfCheckItemTaskDetails = halfCheckItemTaskDetailService.selectTaskDetail(taskIds);
        //详情信息根据任务id分组
        Map<Long, List<BrainHalfCheckItemTaskDetail>> taskDetailMap = halfCheckItemTaskDetails.stream().collect(Collectors.groupingBy(BrainHalfCheckItemTaskDetail::getHalfItemTaskId));
        //组装数据
        List<HalfCheckItemTaskDetailBo> result = new ArrayList<>();
        Integer count = 0;
        for (BrainHalfCheckItemTask x : checkItemTasks) {
            //组装项信息
            List<BrainHalfCheckItemTaskDetail> itemTaskDetail = taskDetailMap.get(x.getHalfItemTaskId());
            List<HalfCheckItemTaskDetailBo> halfCheckItemTaskDetailList = getRawItemInfo(itemTaskDetail);
            count = count + 1;
            for (HalfCheckItemTaskDetailBo a : halfCheckItemTaskDetailList) {
                if (a.getHalfItemTaskId().equals(x.getHalfItemTaskId())) {
                    a.setRecheckCount(count);
                    a.setLastCheckTime(x.getIotCheckTime() == null ? DateUtil.format(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(x.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
                }
            }

            result.addAll(halfCheckItemTaskDetailList);
        }
        return result;
    }

    @Override
    public PagedResultVo<RawBatchDetailSearchBo> snDetailSearch(RawBatchDetailSearchCmd rawBatchDetailSearchCmd) {
        RawBatchDetailCmd rawBatchDetailCmd = BeanMapperUtils.copyProperties(rawBatchDetailSearchCmd, RawBatchDetailCmd.class);
        Page<RawBatchDetailBo> rawBatchDetailBos = halfCheckItemTaskService.rawSnDetailSearch(rawBatchDetailCmd);
        if (rawBatchDetailBos.isEmpty()) {
            throw new ServiceException("没有对应的原材料批次信息");
        }
        List<Long> projectIds = rawBatchDetailBos.stream().map(x -> x.getProjectId()).collect(Collectors.toList());
        Map<Long, SleuthCheckProject> projectIdMapInfo = sleuthCheckProjectService.selectList(projectIds)
                .stream().collect(Collectors.toMap(SleuthCheckProject::getProjectId, x -> x, (k1, k2) -> k1));

        rawBatchDetailBos.getResult().stream().forEach(item -> {
            item.setLastCheckTime(item.getIotCheckTime() == null ? DateUtil.format(item.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME) : DateUtil.format(item.getIotCheckTime(), DateUtils.FMT_DEFAULT_DATATIME));
            SleuthCheckProject checkProject = projectIdMapInfo.get(item.getProjectId());
            if (Objects.nonNull(checkProject)) {
                item.setProjectName(checkProject.getProjectName());
            }

            item.setResultCodeName(ItemResultCodeEnum.parseCode(item.getResultCode()));
            String[] nodeArray = item.getParentNoteNames().split(",|，");
            if (nodeArray != null && nodeArray.length >= 2) {
                item.setSceneName(nodeArray[0]);
                item.setModelName(nodeArray[1]);
            }
        });
        List<RawBatchDetailSearchBo> rawBatchDetailSearchBos = BeanMapperUtils.copyProperties(rawBatchDetailBos.getResult(), RawBatchDetailSearchBo.class);
        PagedResultVo<RawBatchDetailSearchBo> resultVo = new PagedResultVo<>(rawBatchDetailBos, rawBatchDetailSearchBos);
        resultVo.setTotal(resultVo.getTotal());
        return resultVo;
    }

    @Override
    public List<ExtInfoBo> queryItemExtInfo(DetailExtInfoCmd detailExtInfoCmd) {
        List<ExtInfoBo> itemExtInfoBos = Lists.newArrayList();
        //产前阶段
        if (detailExtInfoCmd.getStageCode().equals(CentreStageEnum.BEFORE_PRODUCTION.getCode())) {
            BrainHalfCheckItemTask brainHalfCheckItemTask = halfCheckItemTaskService.selectById(detailExtInfoCmd.getTaskId());
            if (null == brainHalfCheckItemTask.getExtInfo()) {
                return Lists.newArrayList();
            }
            itemExtInfoBos = JsonUtil.toList(brainHalfCheckItemTask.getExtInfo(), ExtInfoBo.class);
        }
        //生产阶段
        if (detailExtInfoCmd.getStageCode().equals(CentreStageEnum.PRODUCTION.getCode())) {
            BrainCheckItemTask brainCheckItemTask = brainCheckItemTaskService.selectById(detailExtInfoCmd.getTaskId());
            if (null == brainCheckItemTask.getExtInfo()) {
                return Lists.newArrayList();
            }
            itemExtInfoBos = JsonUtil.toList(brainCheckItemTask.getExtInfo(), ExtInfoBo.class);
        }
        //运营阶段
        if (detailExtInfoCmd.getStageCode().equals(CentreStageEnum.MOVE.getCode())) {
            BrainOperateCheckItemTask operateCheckItemTask = operateCheckItemTaskService.selectById(detailExtInfoCmd.getTaskId());
            if (null == operateCheckItemTask.getExtInfo()) {
                return Lists.newArrayList();
            }
            itemExtInfoBos = JsonUtil.toList(operateCheckItemTask.getExtInfo(), ExtInfoBo.class);
        }
        return itemExtInfoBos;
    }

}
