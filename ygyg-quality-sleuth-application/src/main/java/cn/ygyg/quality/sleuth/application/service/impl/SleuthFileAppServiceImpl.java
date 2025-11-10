package cn.ygyg.quality.sleuth.application.service.impl;

import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.CheckAttrUUID;
import cn.ygyg.quality.sleuth.application.service.api.SleuthFileAppService;
import cn.ygyg.quality.sleuth.application.standarditem.FileStandardItemHandle;
import cn.ygyg.quality.sleuth.application.standarditem.ItemHandleAbstractService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthFileStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckFileStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthFileStandardItemSettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * TODO
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/11 13:52
 */
@Service
public class SleuthFileAppServiceImpl implements SleuthFileAppService {

    @Autowired
    SleuthCheckFileStandardItemService fileStandardItemService;

    @Autowired
    SleuthFileStandardItemSettingService fileStandardItemSettingService;


    @Override
    public Long save(StandardItemCmd itemCmd){
        ItemHandleAbstractService.getService(FileStandardItemHandle.class).execute(itemCmd);
        return itemCmd.getFileStandardItemId();
    }


    @Override
    public void deleteItem(Long itemId){
        SleuthCheckFileStandardItem standardItem = new SleuthCheckFileStandardItem();
        standardItem.setFileStandardItemId(itemId);
        standardItem.setDeleteFlag(YesOrNo._1.getCode());
        fileStandardItemService.update(standardItem);
        SleuthFileStandardItemSetting standardItemSetting = fileStandardItemSettingService.findByStandardItemId(itemId);
        if(Objects.isNull(standardItemSetting)){
            return;
        }

        SleuthFileStandardItemSetting itemSetting = new SleuthFileStandardItemSetting();
        itemSetting.setFileStandardItemSettingId(standardItemSetting.getFileStandardItemSettingId());
        itemSetting.setFileStandardItemId(itemId);
        itemSetting.setDeleteFlag(YesOrNo._1.getCode());
        fileStandardItemSettingService.update(itemSetting);
    }


    @Override
    public CheckAttrUUID attrUUID(List<CategoryAttr> categoryAttrs) {
        CheckAttrUUID checkAttrUUID = new CheckAttrUUID();
        categoryAttrs = categoryAttrs.stream().sorted(Comparator.comparing(CategoryAttr::getAttrItem)).collect(Collectors.toList());
        String names = categoryAttrs.stream().map(it -> it.getAttrItemValue()).collect(Collectors.joining("-"));
        String uuID = categoryAttrs.stream().map(it -> it.getAttrItem() + "_" + it.getAttrItemValue()).collect(Collectors.joining("@"));
        checkAttrUUID.setAttrSetName(names);
        checkAttrUUID.setAttrSetUUID(uuID);
        return checkAttrUUID;
    }
}
