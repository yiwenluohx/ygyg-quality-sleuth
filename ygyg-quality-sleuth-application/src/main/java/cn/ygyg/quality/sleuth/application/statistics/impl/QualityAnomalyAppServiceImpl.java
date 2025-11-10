package cn.ygyg.quality.sleuth.application.statistics.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.Assert;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.data.platform.dcm.client.dto.vo.EngineeringVo;
import cn.ygyg.data.platform.dcm.client.dto.vo.ProductionVo;
import cn.ygyg.data.platform.dcm.client.dto.vo.TraceCodeCirculationVo;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.framework.snowflake.SnowflakeGenerator;
import cn.ygyg.goods.data.client.dto.GoodsDetailDubboDto;
import cn.ygyg.quality.sleuth.application.handler.*;
import cn.ygyg.quality.sleuth.application.model.AttachmentModel;
import cn.ygyg.quality.sleuth.application.model.GoodsDetailDto;
import cn.ygyg.quality.sleuth.application.model.QualityExceptionInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.*;
import cn.ygyg.quality.sleuth.application.statistics.api.ItemStatisticsAppService;
import cn.ygyg.quality.sleuth.application.statistics.api.QualityAnomalyAppService;
import cn.ygyg.quality.sleuth.common.enums.*;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.common.util.StringUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.*;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.StandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.mongo.repository.MongoTransfer;
import cn.ygyg.quality.sleuth.core.domain.mongo.repository.OperateCheckItemTaskRepository;
import cn.ygyg.quality.sleuth.core.domain.service.api.*;
import cn.ygyg.quality.trace.client.dto.TracePackSumOfBatchExtDto;
import cn.ygyg.user.client.dto.enterprise.vo.EnterpriseIdNameDubboVO;
import cn.ygyg.user.client.dto.userinfo.vo.UserInfoDubboVO;
import com.alibaba.fastjson.JSONPath;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import javafx.util.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 质量异常协同信息相关接口实现类
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2023/5/16 13:45
 * @menu 质量异常协同信息相关接口实现类
 */
@Service
public class QualityAnomalyAppServiceImpl implements QualityAnomalyAppService {


    private static final String HANDLE_AFFECT_KEYS = "handle_affect_keys";


    private static final Logger log = LoggerFactory.getLogger(QualityAnomalyAppServiceImpl.class);

    @Autowired
    private SnowflakeGenerator snowflakeGenerator;
    @Autowired
    private SleuthCheckDisposeInfoService sleuthCheckDisposeInfoService;
    @Autowired
    private BrainCheckItemTaskService brainCheckItemTaskService;
    @Autowired
    private BrainCheckItemTaskDetailService brainCheckItemTaskDetailService;
    @Autowired
    private SleuthCheckItemStatisticsService sleuthCheckItemStatisticsService;
    @Autowired
    private OperateCheckItemTaskRepository operateCheckItemTaskRepository;
    @Autowired
    private BrainOperateCheckItemTaskDetailService operateTaskDetailService;
    @Autowired
    private ItemStatisticsAppService itemStatisticsAppService;
    @Autowired
    private UserInfoHandler userInfoHandler;
    @Autowired
    private EnterpriseHandler enterpriseHandler;

    @Autowired
    private QualityAnomalyAppService qualityAnomalyAppService;
    @Autowired
    private SleuthCheckDisposeInfoLogService sleuthCheckDisposeInfoLogService;

    @Autowired
    private MongoTransfer mongoTransfer;
    @Autowired
    private BigDataSleuthHandler bigDataSleuthHandler;

    @Autowired
    private QualityTraceHandler qualityTraceHandler;

    @Autowired
    private CustomerHandler customerHandler;

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Value("${trace.qrcode.url}")
    private String preUrl;

    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private BrainOperateCheckItemTaskService operateCheckItemTaskService;

    @Override
    public Long submitAnomalyHandleInfo(AbnormalHandlingCmd cmd) {
        SleuthCheckDisposeInfo sleuthCheckDisposeInfo = BeanMapperUtils.copyProperties(cmd, SleuthCheckDisposeInfo.class);
        //意见类别为‘处理结论’时进行枚举选项判空
        if (OpinionCategoryEnum.CONCLUSION.getCode().equals(cmd.getDisposeType()) && (null == cmd.getDisposeResult() || null == cmd.getDisposeResultType())) {
            Assert.throwException("处理结论不能为空");
        }
        //附件处理
        if (!CollectionUtils.isEmpty(cmd.getFileInfo())) {
            sleuthCheckDisposeInfo.setAttachment(JsonUtil.toJson(cmd.getFileInfo()));
        }
        //批次号处理 分离批次号
        cmd.setBatchNoList(cmd.getModuleCategoryVoList().stream().map(GetScopeOfInfluenceCmd::getBatchNo).collect(Collectors.toList()));
        //验证没有被处理的批次号
        List<String> processedBatchNoList = this.queryProcessedBatchList(cmd);
        for (int i = cmd.getModuleCategoryVoList().size() - 1; i >= 0; i--) {
            if (!processedBatchNoList.contains(cmd.getModuleCategoryVoList().get(i).getBatchNo())) {
                cmd.getModuleCategoryVoList().remove(i);
            }
        }
        if (CollectionUtils.isEmpty(cmd.getModuleCategoryVoList())) {
            Assert.throwException("该批次已处理，请刷新页面");
        }
        //主键
        Long index = snowflakeGenerator.nextId();
        sleuthCheckDisposeInfo.setDisposeInfoId(index);
        //计算这些批次的异常范围和异常概述
        QualityExceptionInfoModel qualityExceptionInfoModel = this.exceptionInfoModelInfo(cmd);
        //保存异常信息的异常影响范围和异常概述
        sleuthCheckDisposeInfo.setInfoExt(JsonUtil.toJson(qualityExceptionInfoModel));
        sleuthCheckDisposeInfo.setDeleteFlag(YesOrNo._0.getCode());
        sleuthCheckDisposeInfo.setCreateByEnterpriseId(LocalContext.getEid());
        sleuthCheckDisposeInfo.setCreateByUserId(LocalContext.getUserId());
        sleuthCheckDisposeInfo.setUpdateByEnterpriseId(LocalContext.getEid());
        sleuthCheckDisposeInfo.setUpdateByUserId(LocalContext.getUserId());
        //插入新数据 更新数据
        qualityAnomalyAppService.updateInfo(sleuthCheckDisposeInfo, cmd);
        return index;

    }

    /**
     * 更新数据库操作
     *
     * @param sleuthCheckDisposeInfo
     * @param cmd
     */
    @Transactional
    @Override
    public void updateInfo(SleuthCheckDisposeInfo sleuthCheckDisposeInfo, AbnormalHandlingCmd cmd) {
        //插入异常处理信息
        sleuthCheckDisposeInfoService.insert(sleuthCheckDisposeInfo);
        //意见类别为 处理结论时 异常数据改为已处理
        if (OpinionCategoryEnum.CONCLUSION.getCode().equals(cmd.getDisposeType())) {
            UpdateStatisticsDisposeCmd param = BeanMapperUtils.copyProperties(cmd, UpdateStatisticsDisposeCmd.class);
            //查询品类下唯一类目编码集合
            param.setCategoryUniqueCodes(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType())));
            param.setDisposeInfoId(sleuthCheckDisposeInfo.getDisposeInfoId());
            param.setDisposeResultType(sleuthCheckDisposeInfo.getDisposeResultType());
            param.setClassType(cmd.getClassType());
            param.setDisposeResult(QualityProblemEnum.parseCode(sleuthCheckDisposeInfo.getDisposeResultType()).getType());
            //查询当前最大统计时间
            param.setDate(sleuthCheckItemStatisticsService.maxTime(param));
            log.info("目前统计表最大统计时间为:{}", DateUtil.format(param.getDate(), DateUtils.FMT_DEFAULT_DATATIME));


            //判断该批数据是否被处理过
//          Assert.isNotTrue(sleuthCheckItemStatisticsService.queryRepeatSubmit(param) == 0, "包含已处理异常，请刷新页面");
            //更新Statistics表
            Integer tag = sleuthCheckItemStatisticsService.updateDisposeStatistics(param);
            log.info("质控异常协同处理-该次提交更新了{}条sleuthCheckItemStatistics的数据", tag);
            Assert.isNotTrue(tag == 0, "此异常已被处理，请刷新页面");

            //如果阶段为成品阶段
            if (cmd.getSceneType() == SceneTypeEnum.FINISHED_PRODUCT.getCode()) {
                //更新成品阶段异常数据
                int sum = brainCheckItemTaskService.updateAbnormalDisposeInfo(param);
                log.info("task表更新了{}条数据", sum);
                //反查task表查询 被处理的任务信息主键  目前只考虑成品阶段
                List<Long> taskIdList = brainCheckItemTaskService.queryTaskIdsByDisposeInfoId(sleuthCheckDisposeInfo.getDisposeInfoId());
                log.info("该次处理的ID集合:{}", JsonUtil.toJson(taskIdList));
                //如果返回的taskId列表为空,返回异常信息
                if(CollectionUtils.isEmpty(taskIdList)){
                    Assert.throwException("当前处理的异常商品存在复检数据正在处理中，请您10分钟后再试。若复检数据合格，将消除复检数据对应商品的异常记录。");
                }
                //存redis
                redisTemplate.opsForList().rightPushAll(RedisKeyEnum.PROCESSED_TASK_IDS.getFuncPrefixKey(), taskIdList);
            }

            //阶段为运营阶段
            if (cmd.getSceneType() == SceneTypeEnum.OPERATION.getCode()) {
                //更新运营阶段异常数据
                int sum = operateCheckItemTaskService.updateTaskInfo(param);
                log.info("运营阶段task表更新了{}条数据", sum);
            }
        }
    }

    /**
     * 验证该些批次下是否存在已处理的批次
     *
     * @param cmd
     * @return
     */
    private List<String> queryProcessedBatchList(AbnormalHandlingCmd cmd) {
        UpdateStatisticsDisposeCmd param = BeanMapperUtils.copyProperties(cmd, UpdateStatisticsDisposeCmd.class);
        param.setBatchNoList(cmd.getBatchNoList());
        param.setEnterpriseId(cmd.getEnterpriseId());
        param.setSceneType(cmd.getSceneType());
        param.setItemName(cmd.getItemName());
        param.setClassType(cmd.getClassType());
        return sleuthCheckItemStatisticsService.queryDisposedBatchList(param);
    }


    /**
     * 组装扩展信息
     *
     * @param cmd
     * @return
     */
    private QualityExceptionInfoModel exceptionInfoModelInfo(AbnormalHandlingCmd cmd) {
        QualityExceptionInfoModel qualityExceptionInfoModel = new QualityExceptionInfoModel();
        //查询该次异常处理中批次的异常概述
        //设置参数
        QueryAbnormalCountCmd param = new QueryAbnormalCountCmd();
        param.setItemName(cmd.getItemName());
        param.setEnterpriseId(cmd.getEnterpriseId());
        param.setSceneType(cmd.getSceneType());
        param.setScopeType(cmd.getScopeType());
        param.setBatchNoList(cmd.getBatchNoList());
        param.setCategoryUniqueCodeList(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType())));
        //返回 异常概述数量
        List<ExceptionSurveyBo> exceptionSurveyBos = this.queryCount(param);
        qualityExceptionInfoModel.setExceptionSurveyList(exceptionSurveyBos);


        // 获取影响范围
        InfluenceRangeCmd influenceRangeCmd = new InfluenceRangeCmd();
        influenceRangeCmd.setClassType(cmd.getClassType());
        influenceRangeCmd.setItemName(cmd.getItemName());
        influenceRangeCmd.setSceneType(cmd.getSceneType());
        influenceRangeCmd.setEnterpriseId(cmd.getEnterpriseId());
        influenceRangeCmd.setNodeScope(cmd.getScopeType());
        influenceRangeCmd.setModuleCategoryVoList(Lists.newArrayList());

        //影响范围入参 转换处理
        cmd.getModuleCategoryVoList().forEach(x -> {
            String[] split = x.getGoodsCode().split(",");
            for (int i = 0; i < split.length; i++) {
                AbnormalModuleCategoryBo categoryBo = new AbnormalModuleCategoryBo();
                categoryBo.setBatchNo(x.getBatchNo());
                categoryBo.setGoodsCode(split[i]);
                influenceRangeCmd.getModuleCategoryVoList().add(categoryBo);
            }
        });
        InfluenceRangeBo influenceRangeBo = new InfluenceRangeBo();
        try {
            log.info("查询异常项影响范围各项数据setExceptionInfluence(),入参为:{}", JsonUtil.toJson(influenceRangeCmd));
            influenceRangeBo = itemStatisticsAppService.influenceRangeQuery(influenceRangeCmd);
        } catch (Exception e) {
            log.info("查询异常影响范围接口'influenceRangeQuery'报错,异常信息为:{}", e.getMessage());
        }
        influenceRangeBo.setBatchNumber((long) cmd.getModuleCategoryVoList().size());
        qualityExceptionInfoModel.setExceptionInfluence(influenceRangeBo);
        return qualityExceptionInfoModel;
    }


    @Override
    public List<AbnormalHandlingBo> queryProcessedList(ProcessedListCmd cmd) {
        SleuthCheckDisposeInfo param = new SleuthCheckDisposeInfo();
        param.setItemName(cmd.getItemName());
        param.setEnterpriseId(cmd.getEnterpriseId());
        param.setSceneType(cmd.getSceneType());
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setClassType(cmd.getClassType());
        //筛选意见类别为 处理结论的
        param.setDisposeType(OpinionCategoryEnum.CONCLUSION.getCode());
        //
        List<SleuthCheckDisposeInfo> infoList = sleuthCheckDisposeInfoService.selectList(param, "create_time desc");
        if (CollectionUtils.isEmpty(infoList)) {
            return Lists.newArrayList();
        }
//        //按时间倒叙输出
//        infoList = infoList.stream().sorted(Comparator.comparing(SleuthCheckDisposeInfo::getCreateTime).reversed()).collect(Collectors.toList());
        //查询记录数量
        Map<Long, CheckDisposeInfoExtBo> map = this.queryUpdateLogCount(infoList);
        //查询人员信息
        Map<Long, UserInfoDubboVO> userInfoMap = queryUserInfo(infoList);
        //获取企业信息
        Map<Long, String> enterpriseMap = queryEnterpriseName(infoList);


        List<AbnormalHandlingBo> abnormalHandlingBos = new ArrayList<>();
        infoList.forEach(x -> {
            //设置已处理异常的相关信息
            AbnormalHandlingBo abnormalHandlingBo = setHandlerInfo(x, userInfoMap, enterpriseMap);
            //设置质量异常信息
            abnormalHandlingBo.setQualityExceptionInfoModel(JsonUtil.toBean(x.getInfoExt(), QualityExceptionInfoModel.class));
            //设置记录数量
            if (map.containsKey(abnormalHandlingBo.getDisposeInfoId())) {
                abnormalHandlingBo.setUpdateLogCount(map.get(abnormalHandlingBo.getDisposeInfoId()).getUpdateLogCount());
            }
            abnormalHandlingBos.add(abnormalHandlingBo);
        });

        return abnormalHandlingBos;
    }

    /**
     * 设置已处理异常信息
     *
     * @param x
     * @param userInfoMap
     * @param enterpriseMap
     * @return
     */
    private AbnormalHandlingBo setHandlerInfo(SleuthCheckDisposeInfo x, Map<Long, UserInfoDubboVO> userInfoMap, Map<Long, String> enterpriseMap) {
        AbnormalHandlingBo abnormalHandlingBo = new AbnormalHandlingBo();
        abnormalHandlingBo.setDisposeInfoId(x.getDisposeInfoId());
        abnormalHandlingBo.setDisposeReason(x.getDisposeReason());
        abnormalHandlingBo.setFileInfo(JsonUtil.toList(x.getAttachment(), AttachmentModel.class));
        abnormalHandlingBo.setProcessingDate(DateUtils.getFormatDate(x.getCreateTime(), DateUtils.FMT_DEFAULT_DATATIME));
        abnormalHandlingBo.setPlatformPlanType(x.getPlatformPlanType());
        abnormalHandlingBo.setDisposeResult(x.getDisposeResult());
        abnormalHandlingBo.setDisposeResultType(x.getDisposeResultType());
        //如果处理结论是处理结论，则进行处理结论的配置 否则该字段为空
        if (x.getDisposeType() == OpinionCategoryEnum.CONCLUSION.getCode()) {
            //设置处理结论
            if (HandleConclusionEnum.QUALITY_PROBLEM.getCode().equals(x.getDisposeResult())) {
                abnormalHandlingBo.setConclusion(HandleConclusionEnum.parseDesc(x.getDisposeResult()) + "-" + QualityProblemEnum.parseDesc(x.getDisposeResultType()));
            }
            if (HandleConclusionEnum.NOT_QUALITY_PROBLEM.getCode().equals(x.getDisposeResult())) {
                abnormalHandlingBo.setConclusion(HandleConclusionEnum.parseDesc(x.getDisposeResult()) + "-" + QualityProblemEnum.parseDesc(x.getDisposeResultType()));
            }
        }


        //平台优化
        if (!StringUtils.isEmpty(x.getPlatformPlan())) {
            abnormalHandlingBo.setPlatformPlan(x.getPlatformPlan());
        }
        //供应商优化
        if (!StringUtils.isEmpty(x.getSupplierPlan())) {
            abnormalHandlingBo.setSupplierPlan(x.getSupplierPlan());
        }

        //设置操作人信息
        AbnormalHandlingBo.HandlerInfo handlerInfo = new AbnormalHandlingBo.HandlerInfo();
        handlerInfo.setName(userInfoMap.get(x.getUpdateByUserId()).getRealUserName());
        handlerInfo.setPhone(userInfoMap.get(x.getUpdateByUserId()).getPhoneNumber());
        handlerInfo.seteName(enterpriseMap.get(x.getUpdateByEnterpriseId()));
        handlerInfo.setLogoUrl(userInfoMap.get(x.getUpdateByUserId()).getLogoUrl());
        abnormalHandlingBo.setUserInfo(handlerInfo);

        return abnormalHandlingBo;
    }

    /**
     * 查询人员信息
     *
     * @param infoList
     * @return
     */
    private Map<Long, UserInfoDubboVO> queryUserInfo(List<SleuthCheckDisposeInfo> infoList) {
        //获取操作人员信息
        try {
            List<Long> userIds = infoList.stream().map(SleuthCheckDisposeInfo::getUpdateByUserId).distinct().collect(Collectors.toList());
            List<UserInfoDubboVO> userInfos = userInfoHandler.getUserInfoByIds(userIds);
            return userInfos.stream().collect(Collectors.toMap(UserInfoDubboVO::getUserId, Function.identity()));
        } catch (Exception e) {
            Assert.throwException("调用查询人员信息接口userInfoHandler.getUserInfoByIds()异常:" + e.getMessage());
        }
        return Maps.newHashMap();
    }

    /**
     * 查询企业名称
     *
     * @param infoList
     * @return
     */
    private Map<Long, String> queryEnterpriseName(List<SleuthCheckDisposeInfo> infoList) {
        try {
            List<Long> eids = infoList.stream().map(SleuthCheckDisposeInfo::getUpdateByEnterpriseId).distinct().collect(Collectors.toList());
            List<EnterpriseIdNameDubboVO> enterpriseIdNameVoS = enterpriseHandler.queryEnterpriseInfoByIds(eids);
            return enterpriseIdNameVoS.stream().collect(Collectors.toMap(EnterpriseIdNameDubboVO::getEnterpriseId, EnterpriseIdNameDubboVO::getEnterpriseName));
        } catch (Exception e) {
            Assert.throwException("调用查询公司信息接口异常enterpriseHandler.queryEnterpriseInfoByIds()异常:" + e.getMessage());
        }
        return Maps.newHashMap();
    }

    /**
     * 查询更新记录数
     *
     * @param infos
     * @return
     */
    private Map<Long, CheckDisposeInfoExtBo> queryUpdateLogCount(List<SleuthCheckDisposeInfo> infos) {
        List<Long> disposeInfoIds = infos.stream().map(SleuthCheckDisposeInfo::getDisposeInfoId).collect(Collectors.toList());
        List<CheckDisposeInfoExtBo> checkDisposeInfoExtBos = sleuthCheckDisposeInfoLogService.queryUpdateCount(disposeInfoIds);
        Map<Long, CheckDisposeInfoExtBo> map = checkDisposeInfoExtBos.stream().collect(Collectors.toMap(x -> x.getDisposeInfoId(), x -> x));
        return map;
    }


    @Override
    public PagedResultVo<AbnormalHandlingBo> querySyncOpinionList(ProcessedSyncListCmd cmd) {
        Page<SleuthCheckDisposeInfo> infos = sleuthCheckDisposeInfoService.querySyncOpinionList(cmd);
        if (CollectionUtils.isEmpty(infos.getResult())) {
            return new PagedResultVo<>();
        }

        List<SleuthCheckDisposeInfo> sleuthCheckDisposeInfos = infos.getResult();
        //查询修改记录数量
        Map<Long, CheckDisposeInfoExtBo> map = this.queryUpdateLogCount(sleuthCheckDisposeInfos);
        //查询人员信息
        Map<Long, UserInfoDubboVO> userInfoMap = queryUserInfo(sleuthCheckDisposeInfos);
        //获取企业信息
        Map<Long, String> enterpriseMap = queryEnterpriseName(sleuthCheckDisposeInfos);

        List<AbnormalHandlingBo> abnormalHandlingBos = new ArrayList<>();
        sleuthCheckDisposeInfos.forEach(x -> {
            //设置已处理异常相关信息
            AbnormalHandlingBo abnormalHandlingBo = setHandlerInfo(x, userInfoMap, enterpriseMap);
            if (map.containsKey(abnormalHandlingBo.getDisposeInfoId())) {
                abnormalHandlingBo.setUpdateLogCount(map.get(abnormalHandlingBo.getDisposeInfoId()).getUpdateLogCount());
            }
            abnormalHandlingBos.add(abnormalHandlingBo);
        });
        return PageConverter.pagedResult(abnormalHandlingBos, infos.getTotal(), infos.getPageNum(), infos.getPageSize());
    }

    @Override
    public List<ExceptionSurveyBo> queryAnomalyGoodsCount(ProcessedListCmd cmd) {
        QueryAbnormalCountCmd queryAbnormalCountCmd = BeanMapperUtils.copyProperties(cmd, QueryAbnormalCountCmd.class);
        //通过品类获取类目
        queryAbnormalCountCmd.setCategoryUniqueCodeList(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType())));

        return this.queryCount(queryAbnormalCountCmd);
    }

    private List<ExceptionSurveyBo> queryCount(QueryAbnormalCountCmd param) {
        //根据 场景类型为成品 区分去mysql查 还是去mongDb查
        List<ExceptionSurveyBo> exceptionSurveyBos = Lists.newArrayList();
        if (SceneTypeEnum.FINISHED_PRODUCT.getCode() == param.getSceneType()) {
            exceptionSurveyBos = brainCheckItemTaskService.queryGoodsAnomalyCount(param);
        }

        //场景类型为 运营阶段 查MongoDb
        if (SceneTypeEnum.OPERATION.getCode() == param.getSceneType()) {
            exceptionSurveyBos = operateTaskDetailService.queryGoodsAnomalyCount(param);
        }

        return exceptionSurveyBos;
    }

    @Override
    public List<AnomalyCountByTimeBo> queryAnomalyCountTime(ProcessedListCmd cmd) {
        SleuthCheckItemStatistics param = new SleuthCheckItemStatistics();
        List<SleuthCheckItemStatistics> statistics = Lists.newArrayList();
        if (Objects.isNull(cmd.getDisposeInfoId())) {
            param.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
            param.setItemName(cmd.getItemName());
            param.setEnterpriseId(cmd.getEnterpriseId());
            param.setDeleteFlag(YesOrNo._0.getCode());
            param.setSceneType(cmd.getSceneType());
            param.setClassType(cmd.getClassType());
        } else {  //如果带异常处理id 直接通过异常处理id查
            param.setDisposeInfoId(cmd.getDisposeInfoId());
            param.setDeleteFlag(YesOrNo._0.getCode());
        }
        //成品
        statistics = sleuthCheckItemStatisticsService.selectList(param);
        if (CollectionUtils.isEmpty(statistics)) {
            return Lists.newArrayList();
        }

        Map<String, Long> map = new HashMap<>();
        //设置返回给前端的数据
        statistics.forEach(x -> {
            String date = x.getStatisticsTime();
            if (map.containsKey(date)) {
                map.put(date, map.get(date) + x.getFalseNum());
            } else {
                map.put(date, x.getFalseNum());
            }
        });
        List<AnomalyCountByTimeBo> byTimeBos = Lists.newArrayList();
        map.forEach((k, v) -> {
            AnomalyCountByTimeBo anomalyCountByTimeBo = new AnomalyCountByTimeBo();
            anomalyCountByTimeBo.setDateTime(k);
            anomalyCountByTimeBo.setCount(v);
            byTimeBos.add(anomalyCountByTimeBo);
        });
        List<AnomalyCountByTimeBo> sortTimeBos = byTimeBos.stream()
                .sorted(Comparator.comparing(AnomalyCountByTimeBo::getDateTime))
                .collect(Collectors.toList());
        return sortTimeBos;

    }

    @Override
    public GoodsCirculationBo getCirculationInfo(GoodsFlowCmd cmd) {
        GoodsCirculationBo circulationBo = new GoodsCirculationBo();
        //完善查询大数据服务入参信息
        this.buildGoodsFollowInfo(cmd, circulationBo);
        //查询组装流通信息
        TraceCodeCirculationVo bigDataVo = bigDataSleuthHandler.circulationInfo(cmd.getTraceCode(), cmd.getEid().toString(), cmd.getGoodsCode(), cmd.getBatchNo());
        if (bigDataVo == null || bigDataVo.getSelectType() == null) return circulationBo;
        if (!bigDataVo.getSelectType().equals(1) && !StringUtils.isEmpty(cmd.getTraceCode())) {
            circulationBo.setCirculationInfoVoList(Lists.newArrayList());
            return circulationBo;
        }
        //合并发货/收货信息
        List<TraceCodeCirculationVo.SendGoods> sendInfos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(bigDataVo.getSupplierSend()))
            sendInfos.addAll(bigDataVo.getSupplierSend());
        if (!CollectionUtils.isEmpty(bigDataVo.getWarehouseSend()))
            sendInfos.addAll(bigDataVo.getWarehouseSend());
        List<TraceCodeCirculationVo.ReceivingGoods> receiveInfos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(bigDataVo.getBuyerReceiving()))
            receiveInfos.addAll(bigDataVo.getBuyerReceiving());
        if (!CollectionUtils.isEmpty(bigDataVo.getWarehouseReceiving()))
            receiveInfos.addAll(bigDataVo.getWarehouseReceiving());
        // 判断供应商发货
        List<GoodsCirculationBo.CirculationInfoBo> circulationBos = Lists.newArrayList();
        circulationBos.addAll(this.getGoodsCirculationBo(sendInfos, receiveInfos, CirculationInfoTemplateTypeEnum.UNKNOWN.getType()));
        circulationBo.setCirculationInfoVoList(circulationBos);
        return circulationBo;
    }

    @Override
    public List<GoodsCheckInfoBo> getWarehousingCheckInfo(GoodsFlowCmd cmd) {
        //完善查询大数据服务入参信息
        this.buildGoodsFollowInfo(cmd, null);
        //查询组装入库质检信息
        List<GoodsCheckInfoBo> checkInfoBos = Lists.newArrayList();
        Optional<ProductionVo> optionalVo = bigDataSleuthHandler.getProductionQualityControl(cmd.getTraceCode(), cmd.getEid().toString(), cmd.getGoodsCode(), cmd.getBatchNo());
        if (!optionalVo.isPresent() || optionalVo.get().getBytes() == null) return checkInfoBos;
        ProductionVo bigDataVo = optionalVo.get();
        if (CollectionUtils.isEmpty(bigDataVo.getProductionQualityVos())) return checkInfoBos;
        bigDataVo.getProductionQualityVos().forEach(k -> {
            GoodsCheckInfoBo checkInfoBo = new GoodsCheckInfoBo();
            checkInfoBo.setBillNo(k.getTaskNo());
            checkInfoBo.setWarehouseName(k.getWarehouseName());
            checkInfoBo.setCheckFinishTime(k.getCreateTime());
            checkInfoBo.setArrivalNum(k.getArrivalTotalCount());
            checkInfoBo.setSampleCount(k.getSampleCount());
            checkInfoBo.setQualifyCount(StringUtils.isEmpty(k.getQualifiedCount()) ? "0" : k.getQualifiedCount());
            checkInfoBo.setUnQualifyCount(this.getUnQualifyCount(k.getSampleCount(), k.getQualifiedCount()));
            //不合格项集合, 本期不做，暂时返回空集合
            checkInfoBo.setUnQualifyList(Lists.newArrayList());
            checkInfoBos.add(checkInfoBo);
        });
        return checkInfoBos;
    }

    /**
     * 获取不合格数量
     *
     * @param sampleCount    样品数
     * @param qualifiedCount 合格数量
     * @return {@link Integer}
     */
    private String getUnQualifyCount(String sampleCount, String qualifiedCount) {
        Integer unQualifyCount = 0;
        try {
            Integer sampleNum = StringUtils.isEmpty(sampleCount) ? 0 : Integer.valueOf(sampleCount);
            Integer qualifiedNum = StringUtils.isEmpty(qualifiedCount) ? 0 : Integer.valueOf(qualifiedCount);
            unQualifyCount = sampleNum > qualifiedNum ? sampleNum - qualifiedNum : 0;
        } catch (Exception ex) {
            log.error("getUnQualifyCount获取不合格数量发生异常, 入参sampleCount=" + sampleCount + ", qualifiedCount=" + qualifiedCount + "，异常信息如下：", ex);
        }
        return unQualifyCount.toString();
    }

    /**
     * 获得商品流通信息bo
     *
     * @param sendInfos      发送信息
     * @param receivingInfos 接收信息
     * @param templateType   模板类型
     * @return {@link List}<{@link GoodsCirculationBo.CirculationInfoBo}>
     */
    private List<GoodsCirculationBo.CirculationInfoBo> getGoodsCirculationBo
    (List<TraceCodeCirculationVo.SendGoods> sendInfos, List<TraceCodeCirculationVo.ReceivingGoods> receivingInfos, Integer
            templateType) {
        List<GoodsCirculationBo.CirculationInfoBo> circulationBos = Lists.newArrayList();
        if (!CollectionUtils.isEmpty(sendInfos)) {
            sendInfos.forEach(k -> {
                GoodsCirculationBo.CirculationInfoBo circulationBo = new GoodsCirculationBo.CirculationInfoBo();
                circulationBo.setTemplateType(templateType);
                circulationBo.setPurchaserOrWarehouseName(k.getPurchaserName());
                circulationBo.setDeliveryAddress(k.getReceiveAddress());
                circulationBo.setOrderNo(k.getOrderNo());
                circulationBo.setPlaceOrderTime(k.getPlaceTime());
                circulationBo.setPlaceOrderMan(k.getPlaceUserName());
                circulationBo.setPlaceOrderNum(k.getGoodsNum());
                //组装收发货信息
                Map<Integer, GoodsCirculationBo.CirculationInfoBo.ReceiptSend> receiptSendMap = new HashMap<>();
                receiptSendMap.put(ReceiptSendTypeEnum.SEND.getType(), this.buildReceiptSend(k.getDeliverNo(), k.getCompleteTime(), k.getDeliverName(), k.getDeliverNum()));
                //查找对应的收货信息
                GoodsCirculationBo.CirculationInfoBo.ReceiptSend receiptInfo = new GoodsCirculationBo.CirculationInfoBo.ReceiptSend();
                if (!CollectionUtils.isEmpty(receivingInfos)) {
                    //判断对应的收货信息
                    List<TraceCodeCirculationVo.ReceivingGoods> receivingGoods = receivingInfos.stream().filter(j -> k.getDeliverNo().equals(j.getDeliverNo())).collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(receivingGoods)) {
                        TraceCodeCirculationVo.ReceivingGoods rg = receivingGoods.get(0);
                        receiptInfo = this.buildReceiptSend(rg.getReceiveNo(), rg.getReceiveCompleteTime(), k.getReceiveName(), rg.getReceiveNum());
                    }
                }
                receiptSendMap.put(ReceiptSendTypeEnum.RECEIVE.getType(), receiptInfo);
                circulationBo.setReceiptSendMap(receiptSendMap);
                circulationBo.setStatus(k.getDeliverStatus());
                circulationBos.add(circulationBo);
            });
        }
        return circulationBos;
    }

    /**
     * 构建收发货信息
     *
     * @param receiptSendNo   收据发送没有
     * @param receiptSendTime 收据发送时间
     * @param receiptSendMan  收据发送人
     * @param receiptSendNum  收据发送num
     * @return {@link GoodsCirculationBo.CirculationInfoBo.ReceiptSend}
     */
    private GoodsCirculationBo.CirculationInfoBo.ReceiptSend buildReceiptSend(String receiptSendNo, String receiptSendTime, String
            receiptSendMan, String receiptSendNum) {
        GoodsCirculationBo.CirculationInfoBo.ReceiptSend sendInfo = new GoodsCirculationBo.CirculationInfoBo.ReceiptSend();
        sendInfo.setSendOrReceiptNo(receiptSendNo);
        sendInfo.setSendOrReceiptTime(receiptSendTime);
        sendInfo.setSendOrReceiptMan(receiptSendMan);
        sendInfo.setSendOrReceiptNum(receiptSendNum);
        return sendInfo;
    }


    /**
     * 构建商品流向查询大数据入参信息
     *
     * @param cmd           cmd
     * @param circulationBo 流通信息
     */
    private void buildGoodsFollowInfo(GoodsFlowCmd cmd, GoodsCirculationBo circulationBo) {
        if (!StringUtils.isEmpty(cmd.getTraceCode())) {
            cmd.setTraceCode(cmd.getTraceCode().replace(preUrl, ""));
            TraceCodeInfoBo codeInfo = qualityTraceHandler.getTraceCodeInfo(cmd.getTraceCode());
            if (codeInfo == null) throw new ServiceException("该追溯码不存在");
            if (!cmd.getEid().equals(codeInfo.getEnterpriseId()))
                throw new ServiceException("该追溯码不属于所传企业");
            cmd.setBatchNo(codeInfo.getBatchNo());
            cmd.setGoodsCode(codeInfo.getGoodsCode());
        } else {
            if (StringUtils.isEmpty(cmd.getBatchNo()) || StringUtils.isEmpty(cmd.getGoodsCode()))
                throw new ServiceException("批次查询时，批次编号和商品编码必传");
        }
        if (circulationBo != null) {
            circulationBo.setBatchNo(cmd.getBatchNo());
            //获取商品名称
            GoodsDetailDubboDto goodsInfo = goodsDataHandler.getGoodsInfo(cmd.getGoodsCode());
            circulationBo.setGoodsName(goodsInfo == null ? "" : goodsInfo.getGoodsName());
        }
    }

    @Override
    public List<BatchNoGoodsCodeBo> queryAnomalyDetail(DataDetailCmd cmd) {
        SleuthCheckItemStatistics sleuthCheckItemStatistics = new SleuthCheckItemStatistics();
        sleuthCheckItemStatistics.setDeleteFlag(YesOrNo._0.getCode());
        sleuthCheckItemStatistics.setSceneType(cmd.getSceneType());
        sleuthCheckItemStatistics.setNodeScope(cmd.getScopeType());
        sleuthCheckItemStatistics.setItemName(cmd.getItemName());
        sleuthCheckItemStatistics.setEnterpriseId(cmd.getEnterpriseId());
        sleuthCheckItemStatistics.setClassType(cmd.getClassType());
        if (null == cmd.getDisposeInfoId()) {
            sleuthCheckItemStatistics.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
        } else {
            sleuthCheckItemStatistics.setDisposeInfoId(cmd.getDisposeInfoId());
        }
        List<SleuthCheckItemStatistics> selectList = sleuthCheckItemStatisticsService.selectList(sleuthCheckItemStatistics, "create_time DESC");
        if (CollectionUtils.isEmpty(selectList)) {
            return Lists.newArrayList();
        }
//        selectList = selectList.stream().sorted(Comparator.comparing(SleuthCheckItemStatistics::getStatisticsTime).reversed()).collect(Collectors.collectingAndThen(Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(o -> o.getBatchNo() + "#" + o.getGoodsCode()))), ArrayList::new));
        List<BatchNoGoodsCodeBo> batchList = BeanMapperUtils.copyProperties(selectList, BatchNoGoodsCodeBo.class);
        //商品总量
        Map<String, Integer> GoodsCountMap = getGoodsCount(cmd, batchList);
        //异常商品总量
        Map<String, Long> abnormalCountMap = getAbnormalGoodsCount(cmd, batchList, GoodsCountMap);

        //一个批次对应多个商品的情况处理，商品code处理用字符串拼接返回
        Map<String, String> batchGoodsMap = new HashMap<>();
        batchList.forEach(x -> {
            if (batchGoodsMap.containsKey(x.getBatchNo())) {
                batchGoodsMap.put(x.getBatchNo(), batchGoodsMap.get(x.getBatchNo()) + "," + x.getGoodsCode());
            } else {
                batchGoodsMap.put(x.getBatchNo(), x.getGoodsCode());
            }
        });

        List<BatchNoGoodsCodeBo> boList = Lists.newArrayList();
        batchGoodsMap.forEach((k, v) -> {
            BatchNoGoodsCodeBo bo = new BatchNoGoodsCodeBo();
            bo.setBatchNo(k);
            bo.setGoodsCode(v);
            bo.setGoodsCount(GoodsCountMap.get(k) == null ? 0l : GoodsCountMap.get(k).longValue());
            bo.setAbnormalGoodsCount(abnormalCountMap.get(k) == null ? 0l : abnormalCountMap.get(k));
            boList.add(bo);
        });
        return boList;
    }

    @Override
    public PagedResultVo<AnomalyDetailsBo> queryAnomalyDetails(AnomalyDataBatchCmd cmd) {
        Page<AnomalyDetailsBo> detailsBos = new Page<>();
        cmd.setCategoryUniqueCodes(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType())));
        cmd.setDisposeState(DisposeStateEnum.HANDLED.getCode());
        //根据是否有传 明细处理主键 判断异常处理状态
        if (Objects.isNull(cmd.getDisposeInfoId())) {
            cmd.setDisposeState(DisposeStateEnum.NOT_HANDLE.getCode());
        }

        //运营阶段
        if (SceneTypeEnum.OPERATION.getCode() == cmd.getSceneType()) {
            detailsBos = operateTaskDetailService.queryAnomalyDetailsBoList(cmd);

        }
        //成品阶段
        if (SceneTypeEnum.FINISHED_PRODUCT.getCode() == cmd.getSceneType()) {
            detailsBos = brainCheckItemTaskDetailService.queryAnomalyDetailsBoList(cmd);
        }
        return PageConverter.pagedResult(this.queryGoodsName(detailsBos.getResult()), detailsBos.getTotal(), detailsBos.getPageNum(), detailsBos.getPageSize());
    }

    /**
     * 查询商品名称
     *
     * @param params
     * @return
     */
    private List<AnomalyDetailsBo> queryGoodsName(List<AnomalyDetailsBo> params) {
        List<String> goodsCodes = params.stream().map(AnomalyDetailsBo::getGoodsCode).distinct().collect(Collectors.toList());
        List<GoodsDetailDto> goodsDetailDtos = goodsDataHandler.selectGoodsInfoByCodes(goodsCodes);
        Map<String, String> goodsCodeNameMap = goodsDetailDtos.stream().collect(Collectors.toMap(GoodsDetailDto::getGoodsCode, GoodsDetailDto::getGoodsName));
        params.forEach(x -> {
            x.setGoodsName(goodsCodeNameMap.get(x.getGoodsCode()));
        });
        return params;
    }

    @Override
    public StaticStandardSetting queryStandardSettingInfo(QueryStandardInfoCmd cmd) {
        StandardItemSetting standardSettingBo = new StandardItemSetting();
        //成品阶段
        if (cmd.getSceneType().equals(SceneTypeEnum.FINISHED_PRODUCT.getCode())) {
            BrainCheckItemTaskDetail brainCheckItemTaskDetail = brainCheckItemTaskDetailService.selectById(cmd.getItemTaskDetailId());
            standardSettingBo = JsonUtil.toBean(brainCheckItemTaskDetail.getRuleConfig(), ProjectItemRuleConfig.class).getStandardItemSetting();
        }
        //运营阶段
        if (cmd.getSceneType().equals(SceneTypeEnum.OPERATION.getCode())) {
            BrainOperateCheckItemTaskDetail operateCheckItemTaskDetail = operateTaskDetailService.selectById(cmd.getItemTaskDetailId());
            standardSettingBo = JsonUtil.toBean(operateCheckItemTaskDetail.getRuleConfig(), ProjectItemRuleConfig.class).getStandardItemSetting();
        }
        //获取detail信息
        String detail = standardSettingBo.getStandardItemDetail();

        //信息处理
        StaticStandardSetting staticStandardSetting = new StaticStandardSetting();
        staticStandardSetting.setStandardType(standardSettingBo.getStandardType());
        staticStandardSetting.setComputeType(standardSettingBo.getComputeType());
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.RATION.getType())) {
            //值域类型为'通用标准'时
            if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(detail, StandardRationSetting.class);
                staticStandardSetting.setStandardRationSetting(standardRationSetting);
            }
            //值域类型为'属性'时
            if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.ATTR.getCode())) {
                //设置类目路径名称
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(detail, AttrSetRationSetting.class);
                staticStandardSetting.setAttrSetRationSetting(attrSetRationSetting);
            }
        }
        //标准值为定性时
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.PROPERTY.getType())) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(detail, QualitativeSetting.class);
            staticStandardSetting.setQualitativeSetting(qualitativeSetting);
        }
        //标准值为枚举时
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.ENUMS.getType())) {
            EnumsSetting enumsSetting = JsonUtil.toBean(detail, EnumsSetting.class);
            staticStandardSetting.setEnumsSetting(enumsSetting);
        }
        //标准值为判断时
        if (standardSettingBo.getStandardType().equals(StandardTypeEnum.YES_NO.getType())) {
            JudgeSetting judgeSetting = JsonUtil.toBean(detail, JudgeSetting.class);
            staticStandardSetting.setJudgeSetting(judgeSetting);
        }

        return staticStandardSetting;
    }

    @Override
    public IndexDistributionBo queryIndexDistribution(ItemIndexDistributionCmd cmd) {
        List<ItemIndexDistributionBo> bos = Lists.newArrayList();
        //成品阶段
        if (SceneTypeEnum.FINISHED_PRODUCT.getCode() == cmd.getSceneType()) {
            bos = brainCheckItemTaskService.queryDistributionBo(cmd);
        }
        //运营阶段
        if (SceneTypeEnum.OPERATION.getCode() == cmd.getSceneType()) {
            bos = operateCheckItemTaskService.queryDistributionBo(cmd);
        }
        //判空
        if (CollectionUtils.isEmpty(bos)) {
            return new IndexDistributionBo();
        }

        //仅对数值型的展示该部分图表
        StandardItemSetting standardSettingBo = JsonUtil.toBean(bos.get(bos.size() - 1).getRuleConfig(), ProjectItemRuleConfig.class).getStandardItemSetting();
        if (ObjectUtils.isEmpty(standardSettingBo) || !standardSettingBo.getStandardType().equals(StandardTypeEnum.RATION.getType())) {
            return new IndexDistributionBo();
        }
        IndexDistributionBo indexDistributionBo = new IndexDistributionBo();
        //获取标准值（红线上的值）
        if (ComputeTypeEnum.STANDARD.getCode() == standardSettingBo.getComputeType()) {
            StandardRationSetting standardRationSetting = JsonUtil.toBean(standardSettingBo.getStandardItemDetail(), StandardRationSetting.class);
            RationRuleSetting setting = standardRationSetting.getSetting();
            indexDistributionBo.setMax(setting.getMax());
            indexDistributionBo.setMin(setting.getMin());
        }
        if (ComputeTypeEnum.ATTR.getCode() == standardSettingBo.getComputeType()) {
            AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(standardSettingBo.getStandardItemDetail(), AttrSetRationSetting.class);
            RationRuleSetting setting = attrSetRationSetting.getRationRuleSetting().get(0).getSetting();
            indexDistributionBo.setMax(setting.getMax());
            indexDistributionBo.setMin(setting.getMin());
        }

        //设置返回值

        List<IndexDistributionBo.EnnCodeActualValue> ennCodeActualValues = BeanMapperUtils.copyProperties(bos, IndexDistributionBo.EnnCodeActualValue.class);
        indexDistributionBo.setDataUnit(JSONPath.read(standardSettingBo.getStandardItemDetail(), "$.dataUnitName", String.class));
        indexDistributionBo.setValues(ennCodeActualValues);

        return indexDistributionBo;
    }

    @Override
    public PagedResultVo<PeApplyInfoBo> queryPeApplyList(PeApplyInfoCmd cmd) {
        // 参数转换
        List<EngineeringVo> peApplyList = Lists.newArrayList();
        // 调用大数据接口获取
        // 按照追溯码查询
        if (!CollectionUtils.isEmpty(cmd.getTraceCodeList())) {
            List<String> traceCodes = cmd.getTraceCodeList().stream().map(x -> x.replace(preUrl, "")).collect(Collectors.toList());
            peApplyList = this.bigDataSleuthHandler.peApplyListByTraceCode(cmd.getEnterpriseId(), traceCodes);
        } else if (!CollectionUtils.isEmpty(cmd.getGoodsAndBatchList())) {
            // 按照批次查询
            List<Pair<String, String>> goodsCodeAndBatchNoList =
                    cmd.getGoodsAndBatchList().stream().map(x -> {
                        Pair<String, String> pair = new Pair(x.getGoodsCode(), x.getBatchNo());
                        return pair;
                    }).collect(Collectors.toList());
            peApplyList = this.bigDataSleuthHandler.peApplyListByBatch(cmd.getEnterpriseId(), goodsCodeAndBatchNoList);
        }

        // 为空则直接返回
        if (CollectionUtils.isEmpty(peApplyList)) return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize());
        // 按照项目进行分组
        Map<String, List<EngineeringVo>> groupByProject = peApplyList.stream().collect(Collectors.groupingBy(EngineeringVo::getProjectCode));
        // 进行计算
        List<PeApplyInfoBo> allList = groupByProject.values().stream().map(project -> {
            PeApplyInfoBo bo = new PeApplyInfoBo();
            if (project.size() == 1) {
                EngineeringVo data = project.get(0);
                bo.setProjectName(data.getProjectName());
                bo.setProjectCode(data.getProjectCode());
                String dateStr = DateUtils.format(data.getCreateTime(), DateUtils.FMT_DEFAULT_DATA);
                bo.setPutToUseMinDate(dateStr);
                bo.setPutToUseMaxDate(dateStr);
                bo.setAllCount(1);
                bo.setGoodsList(Lists.newArrayList(new PeApplyInfoBo.Goods(data.getGoodsName(), data.getBatchNo(), 1)));
                return bo;
            }
            // 获取最大最小
            EngineeringVo min = project.stream().min(Comparator.comparing(EngineeringVo::getCreateTime)).get();
            EngineeringVo max = project.stream().max(Comparator.comparing(EngineeringVo::getCreateTime)).get();
            bo.setProjectName(min.getProjectName());
            bo.setProjectCode(min.getProjectCode());
            bo.setPutToUseMinDate(DateUtils.format(min.getCreateTime(), DateUtils.FMT_DEFAULT_DATA));
            bo.setPutToUseMaxDate(DateUtils.format(max.getCreateTime(), DateUtils.FMT_DEFAULT_DATA));
            bo.setAllCount(project.size());
            // 按照商品进行分组
            List<PeApplyInfoBo.Goods> goodsList = project.stream().collect(Collectors.groupingBy(g -> g.getGoodsCode() + "@" + g.getBatchNo()))
                    .values()
                    .stream()
                    .map(gbList -> gbList.stream().findFirst().map(first -> new PeApplyInfoBo.Goods(first.getGoodsName(), first.getBatchNo(), gbList.size())).get())
                    .collect(Collectors.toList());
            bo.setGoodsList(goodsList);
            return bo;
        }).collect(Collectors.toList());
        // 进行分页计算
        List<PeApplyInfoBo> pageList = allList.stream().skip((cmd.getPageNum() - 1) * cmd.getPageSize()).limit(cmd.getPageSize()).collect(Collectors.toList());
        // 返回
        return PageConverter.pagedResult(pageList, (long) allList.size(), cmd.getPageNum(), cmd.getPageSize());
    }

    @Override
    @Transactional
    public void updateDisposeInfo(AbnormalHandlingUpdateCmd cmd) {
        //获取老数据
        SleuthCheckDisposeInfo sleuthCheckDisposeInfo = sleuthCheckDisposeInfoService.selectById(cmd.getDisposeInfoId());
        // 阶段
        Integer sceneType = sleuthCheckDisposeInfo.getSceneType();
        //先把老数据存进修改日志
        SleuthCheckDisposeInfoLog sleuthCheckDisposeInfoLog = this.convertDisposeInfo(sleuthCheckDisposeInfo);
        sleuthCheckDisposeInfoLogService.insert(sleuthCheckDisposeInfoLog);

        //再修改老数据
        sleuthCheckDisposeInfo = BeanMapperUtils.copyProperties(cmd, SleuthCheckDisposeInfo.class);
        if (!CollectionUtils.isEmpty(cmd.getFileInfo())) {
            sleuthCheckDisposeInfo.setAttachment(JsonUtil.toJson(cmd.getFileInfo()));
        }
        //修改人信息
        sleuthCheckDisposeInfo.setUpdateByUserId(LocalContext.getUserId());
        sleuthCheckDisposeInfo.setUpdateByEnterpriseId(LocalContext.getEid());

        sleuthCheckDisposeInfoService.updateDisposeInfo(sleuthCheckDisposeInfo);

        Integer disposeResult = QualityProblemEnum.parseCode(cmd.getDisposeResultType()).getType();
        //成品阶段
        if (sceneType == SceneTypeEnum.FINISHED_PRODUCT.getCode()) {
            //获取质量问题还是非质量问题
            brainCheckItemTaskService.updateByDisposeInfoId(cmd.getDisposeResultType(), disposeResult, cmd.getDisposeInfoId());

            //如果由质量问题变成非质量问题则将变更的taskId插入到Redis
            if (!disposeResult.equals(sleuthCheckDisposeInfoLog.getDisposeResult())) {
                //反查task表查询 被处理的任务信息主键  目前只考虑成品阶段
                List<Long> taskIdList = brainCheckItemTaskService.queryTaskIdsByDisposeInfoId(sleuthCheckDisposeInfo.getDisposeInfoId());
                log.info("该次更新处理的task表ID集合:{}", JsonUtil.toJson(taskIdList));
                //存redis
                redisTemplate.opsForList().rightPushAll(RedisKeyEnum.PROCESSED_TASK_IDS.getFuncPrefixKey(), taskIdList);
            }
        }
        //运营阶段
        if (sceneType == SceneTypeEnum.OPERATION.getCode()) {
            //事务
            operateCheckItemTaskService.updateTaskByDisposeInfoId(cmd.getDisposeResultType(), disposeResult, cmd.getDisposeInfoId());
        }
    }

    private SleuthCheckDisposeInfoLog convertDisposeInfo(SleuthCheckDisposeInfo sleuthCheckDisposeInfo) {
        SleuthCheckDisposeInfoLog sleuthCheckDisposeInfoLog = BeanMapperUtils.copyProperties(sleuthCheckDisposeInfo, SleuthCheckDisposeInfoLog.class);
        sleuthCheckDisposeInfoLog.setDisposeInfoLogId(snowflakeGenerator.nextId());
        //记录当时创建时间、更新时间
        sleuthCheckDisposeInfoLog.setCurrentCreateTime(sleuthCheckDisposeInfo.getCreateTime());
        sleuthCheckDisposeInfoLog.setCurrentUpdateTime(sleuthCheckDisposeInfo.getUpdateTime());
        return sleuthCheckDisposeInfoLog;
    }

    @Override
    public List<AbnormalHandlingBo> queryUpdateInfoLog(Long disposeInfoId) {
        SleuthCheckDisposeInfoLog sleuthCheckDisposeInfoLog = new SleuthCheckDisposeInfoLog();
        sleuthCheckDisposeInfoLog.setDeleteFlag(YesOrNo._0.getCode());
        sleuthCheckDisposeInfoLog.setDisposeInfoId(disposeInfoId);
        List<SleuthCheckDisposeInfoLog> logs = sleuthCheckDisposeInfoLogService.selectList(sleuthCheckDisposeInfoLog, "create_time DESC");
        //判空
        if (CollectionUtils.isEmpty(logs)) {
            return Lists.newArrayList();
        }
        //数据转化
        List<SleuthCheckDisposeInfo> infoList = Lists.newArrayList();
        logs.forEach(x -> {
            SleuthCheckDisposeInfo disposeInfo = BeanMapperUtils.copyProperties(x, SleuthCheckDisposeInfo.class);
            disposeInfo.setCreateTime(x.getCreateTime());
            disposeInfo.setUpdateTime(x.getUpdateTime());
            infoList.add(disposeInfo);
        });
        //查询人员信息
        Map<Long, UserInfoDubboVO> userInfoMap = queryUserInfo(infoList);
        //获取企业信息
        Map<Long, String> enterpriseMap = queryEnterpriseName(infoList);

        List<AbnormalHandlingBo> abnormalHandlingBos = Lists.newArrayList();
        infoList.forEach(x -> {
            //设置已处理异常的相关信息
            AbnormalHandlingBo abnormalHandlingBo = setHandlerInfo(x, userInfoMap, enterpriseMap);
            //设置质量异常信息 - 原型没画先不转
//            abnormalHandlingBo.setQualityExceptionInfoModel(JsonUtil.toBean(x.getInfoExt(), QualityExceptionInfoModel.class));
            abnormalHandlingBos.add(abnormalHandlingBo);
        });

        return abnormalHandlingBos;
    }

    /**
     * 批次异常商品总量
     *
     * @param cmd
     * @param batchList
     * @param goodsCountMap
     * @return
     */
    private Map<String, Long> getAbnormalGoodsCount(DataDetailCmd cmd, List<BatchNoGoodsCodeBo> batchList, Map<String, Integer> goodsCountMap) {
        Map<String, Long> abnormalCountMap = new HashMap<>();
        List<String> batchNoList = batchList.stream().map(BatchNoGoodsCodeBo::getBatchNo).distinct().collect(Collectors.toList());
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType()));
        if (cmd.getScopeType() == PlanNodeSettingScopeEnum.BATCH.getCode()) {
            Map<String, Long> finalAbnormalCountMap = abnormalCountMap;
            batchNoList.forEach(x -> {
                finalAbnormalCountMap.put(x, goodsCountMap.get(x) == null ? 0 : goodsCountMap.get(x).longValue());
            });
            return abnormalCountMap;
        }
        //成品
        if (cmd.getSceneType() == SceneTypeEnum.FINISHED_PRODUCT.getCode()) {
            QualityIndexQueryCmd goodsCountCmd = BeanMapperUtils.copyProperties(cmd, QualityIndexQueryCmd.class);
            if (cmd.getDisposeInfoId() == null) {
                goodsCountCmd.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
            } else {
                goodsCountCmd.setDisposeStatus(DisposeStateEnum.HANDLED.getCode());
            }
            goodsCountCmd.setBatchList(batchNoList);
            goodsCountCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
            List<AbnormalGoodsCountBo> goodsCountBos = brainCheckItemTaskService.batchGoodsAnomalyCount(goodsCountCmd);
            if (!CollectionUtils.isEmpty(goodsCountBos)) {
                abnormalCountMap = goodsCountBos.stream().collect(Collectors.toMap(a -> a.getBatchNo(), b -> b.getGoodsCount()));
                return abnormalCountMap;
            }

        }
        //运营
        if (cmd.getSceneType() == SceneTypeEnum.OPERATION.getCode()) {
            QualityIndexQueryCmd peGoodsCmd = BeanMapperUtils.copyProperties(cmd, QualityIndexQueryCmd.class);
            peGoodsCmd.setCategoryUniqueCodeList(categoryCodesByClassType);
            peGoodsCmd.setBatchList(batchNoList);
            if (cmd.getDisposeInfoId() == null) {
                peGoodsCmd.setDisposeStatus(DisposeStateEnum.NOT_HANDLE.getCode());
            } else {
                peGoodsCmd.setDisposeStatus(DisposeStateEnum.HANDLED.getCode());
            }
            List<AbnormalGoodsCountBo> goodsCountBos =operateCheckItemTaskService.batchGoodsAnomalyCount(peGoodsCmd);
            if (!CollectionUtils.isEmpty(goodsCountBos)) {
                abnormalCountMap = goodsCountBos.stream().collect(Collectors.toMap(a -> a.getBatchNo(), b -> b.getGoodsCount()));
                return abnormalCountMap;
            }
        }
        return new HashMap<>();
    }


    /**
     * 商品总量
     *
     * @param cmd
     * @param batchList
     * @return
     */
    private Map<String, Integer> getGoodsCount(DataDetailCmd cmd, List<BatchNoGoodsCodeBo> batchList) {
        if (CollectionUtils.isEmpty(batchList)) {
            return null;
        }
        List<Pair<String, String>> goodsCodeAndBatchNoList = new ArrayList<>();
        batchList.stream().forEach(x -> {
            Pair<String, String> pair = new Pair(x.getGoodsCode(), x.getBatchNo());
            goodsCodeAndBatchNoList.add(pair);
        });
        List<String> categoryCodesByClassType = StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType()));
        List<TracePackSumOfBatchExtDto> tracePackSumOfBatchExtDtos = new ArrayList<>();
        try {
            tracePackSumOfBatchExtDtos = qualityTraceHandler.activationCodeSummationOfBatch(cmd.getEnterpriseId(), categoryCodesByClassType, goodsCodeAndBatchNoList);
        } catch (Exception e) {
            log.error("getGoodsCount-error", e);
            return new HashMap<>();
        }
        Map<String, Integer> batchCountMap = tracePackSumOfBatchExtDtos.stream().filter(a -> a.getCountSum() != null).collect(Collectors.groupingBy(o -> o.getBatchNo(), TreeMap::new, Collectors.summingInt(o -> o.getCountSum())));
        return batchCountMap;
    }


    @Override
    public List<String> selectIndexItemName(ProcessedListCmd cmd) {
        QueryAbnormalCountCmd param = BeanMapperUtils.copyProperties(cmd, QueryAbnormalCountCmd.class);
        param.setCategoryUniqueCodeList(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType())));
        List<RuleNameConfigBo> ruleNameConfigBos = new ArrayList<>();
        //成品阶段
        if (SceneTypeEnum.FINISHED_PRODUCT.getCode() == cmd.getSceneType()) {
            ruleNameConfigBos = brainCheckItemTaskDetailService.selectRuleNameConfig(param);
        }
        //运营阶段
        if (SceneTypeEnum.OPERATION.getCode() == cmd.getSceneType()) {
            ruleNameConfigBos = operateTaskDetailService.selectRuleNameConfig(param);
        }
        if (CollectionUtils.isEmpty(ruleNameConfigBos)) {
            return new ArrayList<>();
        }

        //数据处理
        Map<String, List<RuleNameConfigBo>> boMap = ruleNameConfigBos.stream().collect(Collectors.groupingBy(RuleNameConfigBo::getItemRuleName));
        List<String> results = new ArrayList<>(boMap.keySet());

        return results;
    }

    @Override
    public List<CheckItemGoodsNameBo> queryItemGoods(ProcessedListCmd cmd) {
        QueryAbnormalCountCmd param = BeanMapperUtils.copyProperties(cmd, QueryAbnormalCountCmd.class);
        param.setCategoryUniqueCodeList(StringUtil.getCategoryCodesByClassType(ClassTypeEnum.parse(cmd.getClassType())));
        List<CheckItemGoodsNameBo> bos = new ArrayList<>();

        //成品阶段
        if (SceneTypeEnum.FINISHED_PRODUCT.getCode() == cmd.getSceneType()) {
            bos = brainCheckItemTaskDetailService.queryGoodsInfos(param);
        }
        //运营阶段
        if (SceneTypeEnum.OPERATION.getCode() == cmd.getSceneType()) {
            bos = operateTaskDetailService.queryGoodsInfos(param);
        }

        if (CollectionUtils.isEmpty(bos)) {
            return new ArrayList<>();
        }
        return bos;
    }
}
