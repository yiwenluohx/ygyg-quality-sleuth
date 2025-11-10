package cn.ygyg.quality.sleuth.application.service.impl;

import cn.hutool.core.date.DateTime;
import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.utils.DateUtils;
import cn.quality.framework.mybatis.utils.PageConverter;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.bo.ItemErrorDetailBo;
import cn.ygyg.quality.sleuth.application.service.api.SupplierItemStaticAppService;
import cn.ygyg.quality.sleuth.common.enums.QualityProblemEnum;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ServiceType;
import cn.ygyg.quality.sleuth.common.util.DateUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckItemErrorBaseCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.DayItemStatisticsCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndexItemCountCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ItemErrorPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainCheckItemTaskService;
import cn.ygyg.quality.sleuth.core.domain.service.api.BrainOperateCheckItemTaskDetailService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckItemStatisticsService;
import com.github.pagehelper.Page;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 处理供应商指标分析
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2023/5/16 11:11
 */
@Service
public class SupplierItemStaticAppServiceImpl implements SupplierItemStaticAppService {

    @Autowired
    SleuthCheckItemStatisticsService checkItemStatisticsService;

    @Autowired
    BrainCheckItemTaskService itemTaskService;

    @Autowired
    BrainOperateCheckItemTaskDetailService brainOperateCheckItemTaskDetailService;


    @Override
    public List<CheckItemErrorCountBo> selectByParam(IndexItemCountCmd countCmd) {
        if(CollectionUtils.isEmpty(countCmd.getItemNameList())||CollectionUtils.isEmpty(countCmd.getCategoryUniqueCodes())){
            return Lists.newArrayList();
        }
        List<CheckItemErrorCountBo> itemStatistics = checkItemStatisticsService.selectListByCmd(countCmd);
        if (CollectionUtils.isEmpty(itemStatistics)) {
            return Lists.newArrayList();
        }
        itemStatistics.forEach(item -> {
            BigDecimal falseBigDecimal = new BigDecimal(item.getFalseNum());
            BigDecimal totalBigDecimal = new BigDecimal(item.getTotalNum());
            DecimalFormat decimalFormat = new DecimalFormat("#.##%");
            String value = decimalFormat.format(falseBigDecimal.divide(totalBigDecimal, 5, BigDecimal.ROUND_HALF_UP));
            item.setErrorRate(value);
        });
        return itemStatistics;
    }


    @Override
    public List<CheckItemMonitorBo> selectItemMonitorList(DayItemStatisticsCmd baseCmd){
        if(StringUtils.isBlank(baseCmd.getItemName())){
            return Lists.newArrayList();
        }
        return checkItemStatisticsService.selectSleuthDayItem(baseCmd);
    }

    @Override
    public List<ErrorReasonCountBo> selectErrorReason(CheckItemErrorBaseCmd baseCmd){
        if(CollectionUtils.isEmpty(baseCmd.getItemNameList())||CollectionUtils.isEmpty(baseCmd.getCategoryUniqueCodes())){
            return Lists.newArrayList();
        }
        List<ErrorReasonCountBo> countBos = checkItemStatisticsService.countErrorReason(baseCmd);
        countBos.forEach(item->{
            item.setDisposeResultDesc(QualityProblemEnum.parseDesc(item.getDisposeResultType()));
        });
        return countBos;
    }

    /**
     * 查询运营的异常检测明细
     * @param pageCmd
     * @return
     */
    private PagedResultVo<ItemErrorDetailBo> queryOperateData(ItemErrorPageCmd pageCmd) {
        Page<OperationItemDetailBo> pagedVo = brainOperateCheckItemTaskDetailService.selectItemDetail(pageCmd);
        List<ItemErrorDetailBo> detailBos = Lists.newArrayList();
        if(CollectionUtils.isEmpty(pagedVo.getResult())){
            return PageConverter.pagedResult(detailBos,pageCmd.getPageNum(),pageCmd.getPageSize());
        }
        detailBos = pagedVo.getResult()
                    .stream().map(itemEntry -> {
                        ItemErrorDetailBo itemErrorDetailBo = BeanMapperUtils.copyProperties(itemEntry, ItemErrorDetailBo.class);
                        itemErrorDetailBo.setDisposeResultDesc(QualityProblemEnum.parseDesc(itemErrorDetailBo.getDisposeResultType()));
                        ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(itemEntry.getRuleConfig(), ProjectItemRuleConfig.class);
                        String standardItemName = Objects.isNull(projectItemRuleConfig) ? "" : projectItemRuleConfig.getStandardItemSetting().getStandardItemName();
                        itemErrorDetailBo.setCheckItemName(standardItemName);
                        itemErrorDetailBo.setWarning(projectItemRuleConfig.getWarning());
                        return itemErrorDetailBo;
                    }).collect(Collectors.toList());

        return PageConverter.pagedResult(detailBos, pagedVo.getTotal(), pagedVo.getPageNum(), pagedVo.getPageSize());
    }


    /**
     * 查询成品的异常检测明细
     * @param pageCmd
     * @return
     */
    private PagedResultVo<ItemErrorDetailBo> queryItemTask(ItemErrorPageCmd pageCmd){
        Page<ItemDetailErrorInfo> page = itemTaskService.selectByErrorInfo(pageCmd);
        List<ItemErrorDetailBo> boList = page.getResult().stream()
                .map(item->{
                    ItemErrorDetailBo detailBo = new ItemErrorDetailBo();
                    detailBo.setItemName(item.getItemName());
                    ProjectItemRuleConfig projectItemRuleConfig = JsonUtil.toBean(item.getRuleConfig(), ProjectItemRuleConfig.class);
                    detailBo.setCheckItemName(projectItemRuleConfig.getName());
                    detailBo.setWarning(projectItemRuleConfig.getWarning());
                    detailBo.setDisposeResultType(item.getDisposeResultType());
                    detailBo.setDisposeResultDesc(QualityProblemEnum.parseDesc(item.getDisposeResultType()));
                    detailBo.setBatchNo(item.getBatchNo());
                    detailBo.setEnnCode(item.getEnnCode());
                    String timeString = DateUtil.format(item.getCheckTime(),DateUtils.FMT_DEFAULT_DATATIME);
                    detailBo.setCheckTime(timeString);
                    return detailBo;
                }).collect(Collectors.toList());
        return PageConverter.pagedResult(boList,page.getTotal(),page.getPageNum(),page.getPageSize());
    }


    @Override
    public PagedResultVo<ItemErrorDetailBo> selectByErrorDetailList(ItemErrorPageCmd baseCmd){
        if(StringUtils.isBlank(baseCmd.getItemName())){
            return new PagedResultVo<>(Lists.newArrayList());
        }
        // 根据type区分查询
        String dateString = DateUtil.format(DateUtil.addDay(DateUtil.parseToDate(baseCmd.getEndDate(),DateUtils.FMT_DEFAULT_DATA),1),DateUtils.FMT_DEFAULT_DATA);
        baseCmd.setEndDate(dateString);
        if(baseCmd.getSceneType()!=null && SceneTypeEnum.FINISHED_PRODUCT.getCode() == baseCmd.getSceneType()){
            //成品
            return queryItemTask(baseCmd);
        }else if (baseCmd.getSceneType()!=null && SceneTypeEnum.OPERATION.getCode() == baseCmd.getSceneType()){
            //运营
            return queryOperateData(baseCmd);
        }
        return new PagedResultVo<>(Lists.newArrayList());
    }

}
