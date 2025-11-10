package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.goods.data.client.dto.EnterpriseGoodsBaseDubboDto;
import cn.ygyg.quality.sleuth.application.eventlocal.event.PlanItemCheckEvent;
import cn.ygyg.quality.sleuth.application.handler.EnterpriseHandler;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.handler.QualityTraceHandler;
import cn.ygyg.quality.sleuth.application.model.GoodsDetailDto;
import cn.ygyg.quality.sleuth.application.model.SupplierGoodsPageDto;
import cn.ygyg.quality.sleuth.application.model.SupplierGoodsResDto;
import cn.ygyg.quality.sleuth.application.model.bo.SupplierScheduleQueryBo;
import cn.ygyg.quality.sleuth.application.model.cmd.SupplierScheduleQueryCmd;
import cn.ygyg.quality.sleuth.application.service.api.ScheduleAppService;
import cn.ygyg.quality.sleuth.application.task.dto.msg.ProductionBatchDataMsg;
import cn.ygyg.quality.sleuth.application.task.service.EventTaskService;
import cn.ygyg.quality.sleuth.client.param.ProjectProductionParam;
import cn.ygyg.quality.sleuth.common.enums.CheckKeyTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ProjectAchievePartyEnum;
import cn.ygyg.quality.sleuth.common.enums.ProjectStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.BrainProjectProductionBatchRel;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProject;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.model.BatchRelProject;
import cn.ygyg.quality.sleuth.core.domain.model.bo.BrainProjectProductionBatchBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.SafeguardProjectRelCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainProjectProductionBatchRelService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectService;
import cn.ygyg.quality.trace.client.dto.param.SchedulePlanQueryParam;
import cn.ygyg.quality.trace.client.dto.vo.SchedulePlanQueryVo;
import com.google.common.collect.Lists;
import javafx.util.Pair;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 质控大脑-排产计划
 *
 * @author luohx
 * @version 1.0.0
 * @date: 2022/12/11 下午4:50
 * @menu 质控大脑-排产计划
 */
@Service
public class ScheduleAppServiceImpl implements ScheduleAppService {

    private static Logger logger = LoggerFactory.getLogger(ScheduleAppServiceImpl.class);

    @Autowired
    private QualityTraceHandler traceHandler;

    @Autowired
    private GoodsDataHandler goodsDataHandler;

    @Autowired
    private BrainProjectProductionBatchRelService batchRelService;

    @Autowired
    private SleuthCheckProjectService checkProjectService;

    @Resource
    private SnowflakeHandler snowflakeHandler;


    @Autowired
    private EventTaskService eventTaskService;

    @Autowired
    private EnterpriseHandler enterpriseHandler;

    @Autowired
    private ApplicationEventPublisher applicationEventPublisher;


    @Override
    public PagedResultVo<SupplierScheduleQueryBo> queryWithPage(SupplierScheduleQueryCmd cmd) {
        // 验证类目和商品编码
        Pair<Boolean, List<String>> handlerCodes = this.handlerSearchGoodsCodes(cmd.getCategoryUniqueCode(), cmd.getGoodsName());
        // 如果不可以继续查询，则返回空
        if (!handlerCodes.getKey()) {
            return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize(), 0);
        }
        // 继续查询
        SchedulePlanQueryParam queryParam = BeanMapperUtils.copyProperties(cmd, SchedulePlanQueryParam.class);
        queryParam.setEid(LocalContext.getEid());
        queryParam.setGoodsCodes(handlerCodes.getValue());

        // 获取排产计划分页列表
        PagedResultVo<SchedulePlanQueryVo> page = traceHandler.schedulePlanQueryWithPage(queryParam);
        // 如果排产计划为空，则直接返回
        if (page.getRecords().isEmpty()) {
            return PageConverter.pagedResult(cmd.getPageNum(), cmd.getPageSize(), 0);
        }
        // 排产数据列表
        List<SchedulePlanQueryVo> pageDataList = page.getRecords();

        //获取商品相关
        List<String> goodsCodeList = pageDataList.stream().map(k -> k.getGoodsCode()).collect(Collectors.toList());
        List<GoodsDetailDto> goodsList = goodsDataHandler.selectGoodsInfoByCodes(goodsCodeList);
        // 商品转换
        Map<String, GoodsDetailDto> goodsMap = Optional.ofNullable(goodsList).orElse(Lists.newArrayList()).stream().collect(Collectors.toMap(GoodsDetailDto::getGoodsCode, v -> v));

        //获取关联实例
        List<Long> batchIds = pageDataList.stream().map(k -> k.getBatchId()).collect(Collectors.toList());
        List<BrainProjectProductionBatchBo> realBatchList = batchRelService.queryRelBrainProject(batchIds, LocalContext.getEid());
        Map<Long, List<BrainProjectProductionBatchBo>> realProjectGroup = Optional.ofNullable(realBatchList).orElse(Lists.newArrayList()).stream().collect(Collectors.groupingBy(BrainProjectProductionBatchBo::getProductionBatchId));


        //组装入参（主要类目、商品名称查询到对应的商品code）
        List<SupplierScheduleQueryBo> dataList = pageDataList.stream().map(data -> {
            SupplierScheduleQueryBo bo = BeanMapperUtils.copyProperties(data, SupplierScheduleQueryBo.class);
            GoodsDetailDto goods = goodsMap.get(data.getGoodsCode());
            if (goods != null) {
                bo.setCategoryUniqueCode(goods.getCategoryUniqueCode());
                bo.setCategoryName(goods.getCategoryName());
                bo.setGoodsName(goods.getGoodsName());
            }
            List<BrainProjectProductionBatchBo> relProjects = realProjectGroup.get(data.getBatchId());
            bo.setQuoteProjects(CollectionUtils.isEmpty(relProjects) ? Lists.newArrayList() : BeanMapperUtils.copyProperties(relProjects, SupplierScheduleQueryBo.QuoteProject.class));
            // 返回
            return bo;
        }).collect(Collectors.toList());

        String[] extData = JsonUtil.toBean(JsonUtil.toJson(page.getExtraData()), String[].class);
        return PageConverter.pagedResult(dataList, page.getTotal(), page.getPageNum(), page.getPageSize(), extData[0]);
    }

    /**
     * 获取类目和商品名称的计算
     * <p>
     * key -> boolean - 是否可以继续查询  true 可以，false 不可以。
     * val -> codes - 商品编码
     *
     * @param categoryUniqueCode 一类独特代码
     * @param goodsName          商品名称
     * @return {@link Pair}<{@link Boolean}, {@link List}<{@link String}>>
     */
    private Pair<Boolean, List<String>> handlerSearchGoodsCodes(String categoryUniqueCode, String goodsName) {
        // 获取类目对应的商品编码list
        List<String> codesByCategory = Lists.newArrayList();
        if (!StringUtils.isEmpty(categoryUniqueCode)) {
            // 获取类目对应的商品
            List<EnterpriseGoodsBaseDubboDto> goodsList = goodsDataHandler.selectEntGoodsList(categoryUniqueCode, LocalContext.getEid());
            if (!CollectionUtils.isEmpty(goodsList)) {
                codesByCategory = goodsList.stream().map(x -> x.getGoodsCode()).distinct().collect(Collectors.toList());
            }
        }
        // 获取商品名称对应商品编码list
        List<String> codesByGoodsName = Lists.newArrayList();
        if (!StringUtils.isEmpty(goodsName)) {
            List<SupplierGoodsResDto> goodsList1 = this.getSupplierGoodsPage(goodsName);
            if (!CollectionUtils.isEmpty(goodsList1)) {
                codesByGoodsName = goodsList1.stream().map(x -> x.getGoodsCode()).distinct().collect(Collectors.toList());
            }
        }
        // 进行计算
        if (!StringUtils.isEmpty(categoryUniqueCode) && !StringUtils.isEmpty(goodsName)) {
            // 如果类目和商品名称都不为空则 取交集
            codesByCategory.retainAll(codesByGoodsName);
            return new Pair<>(!codesByCategory.isEmpty(), codesByCategory);

        } else if (!StringUtils.isEmpty(categoryUniqueCode)) {
            // 如果类目类目不为用，则取类目使用
            return new Pair<>(!codesByCategory.isEmpty(), codesByCategory);

        } else if (!StringUtils.isEmpty(goodsName)) {
            // 如果商品名称不为空，则取商品名称
            return new Pair<>(!codesByGoodsName.isEmpty(), codesByGoodsName);
        }

        return new Pair<>(true, null);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createBatchRelProject(SafeguardProjectRelCmd cmd, Long userId) {
        //1、校验入参
        //1-1、校验提交的批次id是否已关联实例
        List<BrainProjectProductionBatchBo> batchBos = batchRelService.queryRelBrainProject(Lists.newArrayList(cmd.getBatchId()), LocalContext.getEid());
        if (!CollectionUtils.isEmpty(batchBos)) throw new ServiceException("该生产批次已关联实例，不能再次关联");
        //1-2、校验各个实例id是否存在
        List<SleuthCheckProject> checkProjects = checkProjectService.selectList(cmd.getProjectIds());
        if (CollectionUtils.isEmpty(checkProjects) || checkProjects.size() < cmd.getProjectIds().size())
            throw new ServiceException("提交的全部/部分实例不存在, 请刷新页面重新关联");
        List<SleuthCheckProject> filterProjects = checkProjects.stream().filter(k -> YesOrNo._1.getCode().equals(k.getDeleteFlag())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(filterProjects))
            throw new ServiceException("提交的部分实例已经删除, 请刷新页面重新关联");
        //2、组装参数，将实例id集合平铺开
        List<BrainProjectProductionBatchRel> batchRels = this.getBatchRels(cmd, userId);
        Integer res = batchRelService.insertList(batchRels);
        if (res > 0) {
            //调用dubbo服务更改关联标识
            Integer updateRes = traceHandler.updateBatchProjectRel(cmd.getBatchId(), LocalContext.getEid(), userId);
            if (updateRes <= 0) throw new ServiceException("更新生产批次关联标识失败，请稍后再试");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createBatchRelProjectOfAutomatic(Long projectId, String categoryUniqueCode, Long eid, List<BatchRelProject> batchList, boolean isNotifyTrace, Integer rawMaterialRelType) {
        // 如果实例ID为空、0，批次信息列表为空，则直接返回
        if (projectId == null || projectId == 0 || CollectionUtils.isEmpty(batchList)) return;

        // 验证实例是否属于当前企业和类目
        SleuthCheckProject project = this.checkProjectService.selectById(projectId);
        if (project == null
                || !project.getEnterpriseId().equals(eid)
                || !project.getCategoryUniqueCode().equals(categoryUniqueCode)
                || !project.getState().equals(ProjectStateEnum.VALID.getCode())) {
            throw new ServiceException("当前实例无效", Level.INFO);
        }
        if(project.getAchieveParty()== ProjectAchievePartyEnum.CGS.getCode()){
            logger.info("project of CGS not need create batchRelProject projectId:{}",projectId);
            return;
        }
        // 过滤掉已经绑定过的批次
        List<Long> batchIds = batchList.stream().map(x -> x.getBatchId()).collect(Collectors.toList());
        List<BrainProjectProductionBatchBo> relBatchList = batchRelService.queryRelBrainProject(batchIds, eid);
        // 如果查询已经关联的批次ID不为空，则去掉已经关联，如果去取已经关联的，剩余的批次ID集合为空，则直接返回
        if (!CollectionUtils.isEmpty(relBatchList)
                && batchIds.removeAll(relBatchList.stream().map(x -> x.getProductionBatchId()).collect(Collectors.toList()))
                && batchIds.isEmpty()) {
            return;
        }
        // 传入的进行过滤
        List<BatchRelProject> insetBatchList = batchList.stream().filter(x -> batchIds.contains(x.getBatchId())).collect(Collectors.toList());

        // 获取商品名称
        List<String> goodsCodes = insetBatchList.stream().map(x -> x.getGoodsCode()).collect(Collectors.toList());
        List<GoodsDetailDto> goods = this.goodsDataHandler.selectGoodsInfoByCodes(goodsCodes);
        Map<String, String> goodsCodeRelName = goods.stream().collect(Collectors.toMap(k -> k.getGoodsCode(), v -> v.getGoodsName()));

        String entName = enterpriseHandler.getEntName(eid);
        ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();
        // 计算要插入的数据
        List<BrainProjectProductionBatchRel> insetRelList = insetBatchList.stream().map(batch -> {
            // 创建关林
            BrainProjectProductionBatchRel inset = new BrainProjectProductionBatchRel();
            inset.setProjectBatchPlanRelId(this.snowflakeHandler.nextId());
            inset.setProjectId(projectId);
            inset.setProductionBatchId(batch.getBatchId());
            inset.setEnterpriseId(eid);
            inset.setCategoryUniqueCode(categoryUniqueCode);
            inset.setGoodsCode(batch.getGoodsCode());
            inset.setGoodsName(goodsCodeRelName.get(batch.getGoodsCode()));
            inset.setBatchNo(batch.getBatchNo());
            inset.setProductionNum("0");
            inset.setProductionDate(batch.getProductionDate());
            inset.setCreateByEnterpriseId(eid);
            inset.setUpdateByEnterpriseId(eid);
            inset.setCreateByUserId(-1L);
            inset.setUpdateByUserId(-1L);
            inset.setDeleteFlag(YesOrNo._0.getCode());

            // 执行 生产计划 与 标准值的 规则
            if (rawMaterialRelType != null && rawMaterialRelType == ProjectProductionParam.RAWMATERIALRELTYPE_Y) {
                ProductionBatchDataMsg msg = new ProductionBatchDataMsg();
                msg.setCategoryCode(categoryUniqueCode);
                msg.setCheckKeyType(CheckKeyTypeEnum.SCHEDULE_BATCH_NUMBER.getCode());
                msg.setCheckKeyValue(batch.getBatchNo());
                msg.setEnterpriseId(eid);
                msg.setCompanyName(entName);
                msg.setGoodsCodes(Lists.newArrayList(batch.getGoodsCode()));
                msg.setUuid("");
                msg.setProductionBatchId(batch.getBatchId());
                scheduledExecutorService.schedule(() -> {
                    this.applicationEventPublisher.publishEvent(new PlanItemCheckEvent(this, msg));
                }, 1, TimeUnit.MINUTES);
            }

            return inset;
        }).collect(Collectors.toList());
        scheduledExecutorService.shutdown();
        // 插入
        this.batchRelService.insertList(insetRelList);
        // 通知追溯服务
        if (isNotifyTrace) {
            // 通知一码追溯，更新批次已关联
            insetRelList.stream().forEach(x -> {
                //更新批次关联标识
                traceHandler.updateBatchProjectRel(x.getProductionBatchId(), eid, 0L);
            });
        }
    }


    @Override
    public PagedResultVo<SupplierScheduleQueryBo> queryNotSchedule(Long eid, Integer pageNum, Integer pageSize) {
        List<SupplierScheduleQueryBo> resultVo = Lists.newArrayList();
        SchedulePlanQueryParam queryParam = new SchedulePlanQueryParam();
        queryParam.setEid(LocalContext.getEid());
        queryParam.setPageNum(pageNum);
        queryParam.setPageSize(pageSize);
        queryParam.setProjectFlag(YesOrNo._0.getCode());
        PagedResultVo<SchedulePlanQueryVo> queryVo = traceHandler.schedulePlanQueryWithPage(queryParam);
        if (queryVo.getRecords().isEmpty())
            return PageConverter.pagedResult(resultVo, pageNum, pageSize, queryVo.getExtraData());
        resultVo = BeanMapperUtils.copyProperties(queryVo.getRecords(), SupplierScheduleQueryBo.class);
        //获取商品相关
        List<String> goodsCodeList = resultVo.stream().map(k -> k.getGoodsCode()).collect(Collectors.toList());
        List<GoodsDetailDto> goodsDetailDtos = goodsDataHandler.selectGoodsInfoByCodes(goodsCodeList);
        resultVo.forEach(k -> {
            //商品名称，类目名称
            if (!CollectionUtils.isEmpty(goodsDetailDtos)) {
                Optional<GoodsDetailDto> first = goodsDetailDtos.stream().filter(j -> k.getGoodsCode().equals(j.getGoodsCode())).findFirst();
                if (first.isPresent()) {
                    GoodsDetailDto goodsDto = first.get();
                    k.setCategoryUniqueCode(goodsDto.getCategoryUniqueCode());
                    k.setCategoryName(goodsDto.getCategoryName());
                    k.setGoodsName(goodsDto.getGoodsName());
                }
            }
        });
        return PageConverter.pagedResult(resultVo, queryVo.getTotal(), pageNum, pageSize, queryVo.getExtraData());
    }

    /**
     * 根据商品名称模糊查询相关商品
     *
     * @param goodsName
     * @return
     */
    private List<SupplierGoodsResDto> getSupplierGoodsPage(String goodsName) {
        SupplierGoodsPageDto pageDto = new SupplierGoodsPageDto();
        pageDto.setCodeOrName(goodsName);
        pageDto.setEnterpriseId(LocalContext.getEid());
        pageDto.setPageNum(1);
        pageDto.setPageSize(1000);
        return goodsDataHandler.supplierGoodsPageList(pageDto).getRecords();
    }

    /**
     * 组装批次关联实例实体
     *
     * @param cmd
     * @return
     */
    private List<BrainProjectProductionBatchRel> getBatchRels(SafeguardProjectRelCmd cmd, Long userId) {
        List<BrainProjectProductionBatchRel> batchRels = Lists.newArrayList();
        cmd.getProjectIds().forEach(k -> {
            BrainProjectProductionBatchRel rel = BeanMapperUtils.copyProperties(cmd, BrainProjectProductionBatchRel.class);
            rel.setProjectBatchPlanRelId(this.snowflakeHandler.nextId());
            rel.setProjectId(k);
            rel.setProductionBatchId(cmd.getBatchId());
            rel.setEnterpriseId(LocalContext.getEid());
            rel.setCreateByEnterpriseId(LocalContext.getEid());
            rel.setUpdateByEnterpriseId(LocalContext.getEid());
            rel.setCreateByUserId(userId);
            rel.setUpdateByUserId(userId);
            Date dt = new Date();
            rel.setCreateTime(dt);
            rel.setUpdateTime(dt);
            rel.setDeleteFlag(YesOrNo._0.getCode());
            batchRels.add(rel);
        });
        return batchRels;
    }
}
