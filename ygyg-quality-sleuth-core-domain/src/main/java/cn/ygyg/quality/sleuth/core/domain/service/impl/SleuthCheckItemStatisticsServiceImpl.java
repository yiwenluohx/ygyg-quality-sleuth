package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.SceneTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.ServiceType;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckItemStatistics;
import cn.ygyg.quality.sleuth.core.domain.model.bo.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemDetailCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.instorage.ItemErrorCountCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.*;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckItemStatisticsMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckItemStatisticsService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * sleuth_check_item_statistics
 *
 * @author suqingbo
 * @version 1.0.0ValueConfigSettingDetail
 * @date 2023/05/16 10:42
 */
@Service("sleuthCheckItemStatisticsService")
public class SleuthCheckItemStatisticsServiceImpl extends BaseService<SleuthCheckItemStatistics,SleuthCheckItemStatisticsMapper> implements SleuthCheckItemStatisticsService {


    @Override
    public List<CheckItemErrorCountBo> selectListByCmd(IndexItemCountCmd countCmd) {
        return this.getMapper().selectErrorListByParam(countCmd);
    }


    @Override
    public List<CheckItemMonitorBo> selectItemListByParam(CheckItemErrorBaseCmd cmd,String type){
        return this.getMapper().selectErrorCheckItemList(cmd, type);
    }

    @Override
    public List<CheckItemMonitorBo> selectSleuthDayItem(DayItemStatisticsCmd cmd){
        return this.getMapper().selectErrorSleuthItemList(cmd);
    }


    @Override
    public List<ErrorReasonCountBo> countErrorReason(CheckItemErrorBaseCmd baseCmd){
        return this.getMapper().countAbnormalReason(baseCmd);
    }

    @Override
    public List<CheckItemErrorCountBo> countInstorageItemError(ItemErrorCountCmd countCmd){
        return this.getMapper().countInstorageErrorListByParam(countCmd);
    }


    @Override
    public Page<SleuthCheckItemStatistics> pageQualityItem(ItemDetailCmd itemDetailCmd){
        PageHelper.startPage(itemDetailCmd.getPageNum(),itemDetailCmd.getPageSize());
        return this.getMapper().selectQualityItemList(itemDetailCmd);

    }

    @Override
    public List<ErrorItemInfoBo> selectErrorItemInfo(CheckItemErrorBaseCmd baseCmd) {
        List<Integer> sceneTypes = Lists.newArrayList(SceneTypeEnum.FINISHED_PRODUCT.getCode(),SceneTypeEnum.OPERATION.getCode());
        return this.getMapper().selectErrorItemInfo(baseCmd,sceneTypes, ServiceType.SLEUTH.name());
    }

    @Override
    public List<ErrorItemInfoBo> selectQualityItemInfo(ItemErrorCountCmd baseCmd) {
        List<Integer> sceneTypes = Lists.newArrayList(SceneTypeEnum.WAREHOUSING_INSPECTION.getCode());
        return this.getMapper().selectErrorItemInfo(BeanMapperUtils.copyProperties(baseCmd,CheckItemErrorBaseCmd.class),sceneTypes,ServiceType.CHECK.name());
    }


    @Override
    public Page<SleuthCheckItemStatistics> supplierQualitySearch(SupplierQualitySearchCmd supplierQualitySearchCmd) {
        PageHelper.startPage(supplierQualitySearchCmd.getPageNum(),supplierQualitySearchCmd.getPageSize());

        return this.getMapper().supplierQualitySearch(supplierQualitySearchCmd);
    }

    @Override
    public List<SupplierQualitySearchBo> selectListByEnterpriseIds(SupplierQualitySearchCmd supplierQualitySearchCmd) {
        return this.getMapper().selectListByEnterpriseIds(supplierQualitySearchCmd);
    }

    @Override
    public QualityIndexQueryBo  selectQualityIndex(QualityIndexQueryCmd qualityIndexQueryCmd) {
        return this.getMapper().selectQualityIndex(qualityIndexQueryCmd);
    }

    @Override
    public Long selectBatchNumber(BatchStatisticsCmd param) {
        return this.getMapper().selectBatchNumber(param);
    }

    @Override
    public List<SleuthCheckItemStatistics> abnormalModuleQuery(QualityIndexQueryCmd param) {
        return this.getMapper().abnormalModuleQuery(param);
    }

    @Override
    public List<SleuthCheckItemStatistics> queryItemNames(QualityIndexQueryCmd rawCmd) {
        return this.getMapper().queryItemNames(rawCmd);
    }

    @Override
    public List<SleuthCheckItemStatistics> selectItemCategoryList(QualityIndexQueryCmd qualityIndexQueryCmd) {
        return this.getMapper().selectItemCategoryList(qualityIndexQueryCmd);
    }

    @Override
    public SleuthCheckItemStatistics queryCountGroupByScene(QualityIndexQueryCmd rawCmd) {
        return this.getMapper().queryCountGroupByScene(rawCmd);
    }

    @Override
    public void deleteStatistics(Date endTime, int statisticsType) {
        this.getMapper().deleteStatistics(endTime,statisticsType);
    }

    @Override
    public Integer updateDisposeStatistics(UpdateStatisticsDisposeCmd cmd) {
        return this.getMapper().updateStatisticsDisposeInfo(cmd);
    }

    @Override
    public void updateCheckData(String startDate, String endDate) {
        this.getMapper().updateCheckItemForDeleted(startDate, endDate);
    }

    public Date queryMaxStatistics(QueryMaxStatisticsDateCmd cmd) {
        return this.getMapper().maxStatisticsDate(cmd);
    }

    @Override
    public List<SleuthCheckItemStatistics> classifyQuery(Long enterpriseId) {
        return this.getMapper().classifyQuery(enterpriseId);
    }

    @Override
    public List<QualityIndexQueryBo> selectPeStatisticsListVo(QualityIndexQueryCmd rawCmd) {
        return this.getMapper().selectPeStatisticsListVo(rawCmd);
    }

    @Override
    public void updateDisposeDefaultStatistics(Set<Long> itemStatisticsIds) {
        this.getMapper().updateDisposeDefaultStatistics(itemStatisticsIds);
    }

    @Override
    public List<SupplierQualityStatisticBo> peStatistic(QualityIndexQueryCmd rawCmd) {
        return this.getMapper().peStatistic(rawCmd);
    }

    @Override
    public void updateCreateTimeStatisticsIds(Set<Long> updateCreateTimeStatisticsIds) {
         this.getMapper().updateCreateTimeStatisticsIds(updateCreateTimeStatisticsIds);
    }

    @Override
    public Date maxTime(UpdateStatisticsDisposeCmd cmd) {
        return this.getMapper().queryMaxCreateTime(cmd);
    }

    @Override
    public Integer queryRepeatSubmit(UpdateStatisticsDisposeCmd cmd) {
        return this.getMapper().queryDisposeStatusIsTow(cmd);
    }



    @Override
    public List<ScreenDetailBo> checkedDetail(ScreenDetailCmd detailCmd) {
        if (Objects.isNull(detailCmd)) {
            return Lists.newArrayList();
        }
        return this.getMapper().selectByEntIdAndBatchNo(detailCmd);
    }

    @Override
    public List<ScreenSearchBo> queryScreenSearch(Integer classType) {
        return this.getMapper().queryScreenSearch(classType);
    }
    @Override
    public List<String> queryDisposedBatchList(UpdateStatisticsDisposeCmd cmd) {
        return this.getMapper().queryDisposedStatisticsBatch(cmd);
    }

    @Override
    public List<SleuthCheckItemStatistics> findBugDeCrease() {
        return this.getMapper().findBugDeCrease();
    }
}