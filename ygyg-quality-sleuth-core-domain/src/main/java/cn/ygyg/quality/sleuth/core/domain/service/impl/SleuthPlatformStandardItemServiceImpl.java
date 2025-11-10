package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlatformStandardItemBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardItemInfoBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.excel.PlatformItemExportBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformItemExportCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthPlatformStandardItemMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import com.google.common.collect.Lists;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * sleuth_platform_standard_item
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthPlatformStandardItemService")
public class SleuthPlatformStandardItemServiceImpl extends BaseService<SleuthPlatformStandardItem, SleuthPlatformStandardItemMapper> implements SleuthPlatformStandardItemService {


    @Autowired
    private SleuthPlatformStandardItemSettingService sleuthPlatformStandardItemSettingService;

    @Autowired
    private SleuthPlatformStandardService platformStandardService;


    @Override
    public PlatformStandardInfo queryStandardInfo(SleuthPlatformStandard sleuthPlatformStandard) {
        PlatformStandardInfo platformStandardInfo = new PlatformStandardInfo();
        if (sleuthPlatformStandard == null) {
            return null;
        }

        SleuthPlatformStandardItem itemParam = new SleuthPlatformStandardItem();
        itemParam.setPlatformStandardId(sleuthPlatformStandard.getPlatformStandardId());
        itemParam.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandardItem> sleuthPlatformStandardItems = this.getMapper().selectList(itemParam);


        SleuthPlatformStandardItemSetting settingParam = new SleuthPlatformStandardItemSetting();
        settingParam.setPlatformStandardId(sleuthPlatformStandard.getPlatformStandardId());
        settingParam.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandardItemSetting> sleuthPlatformStandardItemSettings = sleuthPlatformStandardItemSettingService.selectList(settingParam);


        platformStandardInfo.setSleuthPlatformStandard(sleuthPlatformStandard);
        platformStandardInfo.setItemDic(sleuthPlatformStandardItems.stream().collect(Collectors.toMap(it -> it.getPlatformStandardItemId(), it -> it)));
        platformStandardInfo.setItemSettings(sleuthPlatformStandardItemSettings.stream().collect(Collectors.toMap(it -> it.getPlatformStandardItemId(), it -> it)));
        return platformStandardInfo;
    }


    @Override
    public List<SleuthPlatformStandardItem> selectByPlatformStandardIds(List<Long> standardIds) {
        if (CollectionUtils.isEmpty(standardIds)) {
            return Lists.newArrayList();
        }
        return this.getMapper().selectListByPlatformStandardIds(standardIds);

    }

    @Override
    public void deleteByStandardId(Long platformStandardId) {
        this.getMapper().deleteByStandardId(platformStandardId);
    }


    @Override
    public Page<SleuthPlatformStandardItem> selectList(PlatformStandardItemCmd platformStandardItemCmd) {
        PageHelper.startPage(platformStandardItemCmd.getPageNum(), platformStandardItemCmd.getPageSize());
        return this.getMapper().selectList(platformStandardItemCmd.getSleuthPlatformStandardItem());
    }

    @Override
    public Page<SleuthPlatformStandardItem> queryListByCondition(PlatformStandardItemCmd platformStandardItemCmd) {
        PageHelper.startPage(platformStandardItemCmd.getPageNum(), platformStandardItemCmd.getPageSize());
        return this.getMapper().queryListByCondition(platformStandardItemCmd.getSleuthPlatformStandardItem());
    }


    @Override
    public void updateDeleteBatchByItemIds(List<Long> itemIds) {
        if (CollectionUtils.isEmpty(itemIds)) {
            return;
        }
        this.getMapper().updateDeleteBatchByItemIds(itemIds);
    }

    @Override
    public List<StandardItemInfoBo> queryStandardItemList(SleuthPlatformStandardItem query) {
        return this.getMapper().queryStandardItemList(query);
    }

    @Override
    public PlatformStandardItemBo queryStandardInfo(Long standardItemId) {


        PlatformStandardItemBo itemBo = new PlatformStandardItemBo();
        SleuthPlatformStandardItem itemParam = new SleuthPlatformStandardItem();
        itemParam.setPlatformStandardItemId(standardItemId);
        itemParam.setDeleteFlag(YesOrNo._0.getCode());
        SleuthPlatformStandardItem standardItem = this.getMapper().selectOne(itemParam);
        if (standardItem == null) {
            return itemBo;
        }

        SleuthPlatformStandardItemSetting settingParam = new SleuthPlatformStandardItemSetting();
        settingParam.setPlatformStandardItemId(standardItemId);
        settingParam.setDeleteFlag(YesOrNo._0.getCode());
        SleuthPlatformStandardItemSetting standardItemSetting = sleuthPlatformStandardItemSettingService.selectOne(settingParam);

        itemBo.setStandardItem(standardItem);
        itemBo.setStandardItemSetting(standardItemSetting);
        SleuthPlatformStandard standard = platformStandardService.selectOne(standardItem.getPlatformStandardId());
        itemBo.setPlatformStandard(standard);
        return itemBo;

    }

    @Override
    public PlatformStandardItemBo queryStandardInfo(String itemUniqueCode) {


        SleuthPlatformStandardItem itemParam = new SleuthPlatformStandardItem();
        itemParam.setItemUniqueCode(itemUniqueCode);
        itemParam.setLatestFlag(YesOrNo._1.getCode());
        itemParam.setDeleteFlag(YesOrNo._0.getCode());
        SleuthPlatformStandardItem standardItem = this.getMapper().selectOne(itemParam);


        SleuthPlatformStandardItemSetting settingParam = new SleuthPlatformStandardItemSetting();
        settingParam.setPlatformStandardItemId(standardItem.getPlatformStandardItemId());
        settingParam.setDeleteFlag(YesOrNo._0.getCode());
        SleuthPlatformStandardItemSetting standardItemSetting = sleuthPlatformStandardItemSettingService.selectOne(settingParam);

        SleuthPlatformStandard standard = platformStandardService.selectOne(standardItem.getPlatformStandardId());


        PlatformStandardItemBo itemBo = new PlatformStandardItemBo();
        itemBo.setStandardItem(standardItem);
        itemBo.setStandardItemSetting(standardItemSetting);
        itemBo.setPlatformStandard(standard);
        return itemBo;
    }

    @Override
    public List<PlatformItemExportBo> selectItemExportList(PlatformItemExportCmd exportCmd) {
        return this.getMapper().selectPlatformItemListExport(exportCmd);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer changeLatestFlagByStandardId(Long standardId, YesOrNo latestFlag, long eid, long userId) {
        return getMapper().updateLatestFlag(standardId, latestFlag.getCode(), eid, userId);
    }

    @Override
    public List<SleuthPlatformStandardItem> selectNewItemList(List<String> standardItemUniqueCodeList) {
        return this.getMapper().selectNewItemList(standardItemUniqueCodeList);
    }
}