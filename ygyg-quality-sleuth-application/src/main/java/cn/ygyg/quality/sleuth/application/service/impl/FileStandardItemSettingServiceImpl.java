package cn.ygyg.quality.sleuth.application.service.impl;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.handler.GoodsDataHandler;
import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.AttrSettingExcelCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckFileIdCmd;
import cn.ygyg.quality.sleuth.core.domain.model.CategoryAttr;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.CheckAttrUUID;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.enums.EnumsSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.judge.JudgeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.qualitative.QualitativeSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.AttrSetRationSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.RationRuleSetting;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.ration.StandardRationSetting;
import cn.ygyg.quality.sleuth.application.service.api.FileStandardItemSettingService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthFileStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckFileStandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckFileStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthFileStandardItemSettingService;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import com.github.pagehelper.Page;
import org.springframework.util.ObjectUtils;

/**
 * 标准文件控制标准项 实现类
 *
 * @author zhangjiyuan
 * @version 1.0.0
 * @date 2022/11/11 14:23
 * @menu 标准文件控制标准项 实现类
 */
@Service
public class FileStandardItemSettingServiceImpl implements FileStandardItemSettingService {

    private final static Logger logger = LoggerFactory.getLogger(FileStandardItemSettingServiceImpl.class);

    //文件控制标准项
    @Autowired
    private SleuthCheckFileStandardItemService sleuthCheckFileStandardItemService;
    //质量文件控制标准项配置
    @Autowired
    private SleuthFileStandardItemSettingService sleuthFileStandardItemSettingService;
    //主数据类目信息Handler
    @Autowired
    private GoodsDataHandler goodsDataHandler;


    @Override
    public PagedResultVo<CheckFileStandardItemBo> fileStandardItemService(CheckFileIdCmd checkFileIdCmd) {
        //参数判空
        if (null == checkFileIdCmd) {
            return null;
        }
        CheckFileStandardItemCmd checkFileStandardItemCmd = new CheckFileStandardItemCmd();
        SleuthCheckFileStandardItem checkFileStandardItem = new SleuthCheckFileStandardItem();

        //设置筛选条件
        if (null != checkFileIdCmd.getItemName()) {
            checkFileStandardItem.setItemName(checkFileIdCmd.getItemName());
        }
        if (null != checkFileIdCmd.getStandardClassify()) {
            checkFileStandardItem.setStandardClassify(checkFileIdCmd.getStandardClassify());
        }
        if (null != checkFileIdCmd.getTargetObjectType()) {
            checkFileStandardItem.setTargetObjectType(checkFileIdCmd.getTargetObjectType());
        }
        if (null != checkFileIdCmd.getItemGroup()){
            checkFileStandardItem.setItemGroup(checkFileIdCmd.getItemGroup());
        }
        //入参cmd设置
        checkFileStandardItem.setCheckFileId(checkFileIdCmd.getCheckFileId());
        checkFileStandardItem.setDeleteFlag(0);
        checkFileStandardItemCmd.setPageNum(checkFileIdCmd.getPageNum());
        checkFileStandardItemCmd.setPageSize(checkFileIdCmd.getPageSize());
        checkFileStandardItemCmd.setSleuthCheckFileStandardItem(checkFileStandardItem);
        //查询 文件控制标准项 列表
        Page<SleuthCheckFileStandardItem> sleuthCheckFileStandardItems = sleuthCheckFileStandardItemService.selectList(checkFileStandardItemCmd);
        //判空
        if (CollectionUtils.isEmpty(sleuthCheckFileStandardItems)) {
            return new PagedResultVo<CheckFileStandardItemBo>();
        }
        //将 文件控制标准项 封装到 CheckFileStandardItemBo
        List<CheckFileStandardItemBo> checkFileStandardItemBos = fileInfoConvert(sleuthCheckFileStandardItems);
        //获取 文件控制标准项主键ID列表
        List<Long> fileStandardItemIds = sleuthCheckFileStandardItems.stream().map(SleuthCheckFileStandardItem::getFileStandardItemId).collect(Collectors.toList());
        //获取 质量文件控制标准项配置 列表
        List<SleuthFileStandardItemSetting> sleuthFileStandardItemSettings = sleuthFileStandardItemSettingService.selectFileItemSettings(fileStandardItemIds);

        //查询相关类目信息
        List<String> categoryUniqueCodeList = sleuthFileStandardItemSettings.stream().map(SleuthFileStandardItemSetting::getCategoryUniqueCode).filter(x -> x != " ").distinct().collect(Collectors.toList());
        //删除 空
        categoryUniqueCodeList.remove("");
        List<CategoryBaseBo> categoryBaseBoList = goodsDataHandler.selectCategoryByUniqueCodes(categoryUniqueCodeList);
        //以类目唯一ID为key 的类目信息Map
        Map<String, CategoryBaseBo> categoryBaseBoMap = categoryBaseBoList.stream().collect(Collectors.toMap(CategoryBaseBo::getCategoryUniqueCode, Function.identity()));

        // 以 文件控制标准项主键ID 为key的 质量文件控制标准项配置Map
        Map<Long, SleuthFileStandardItemSetting> settingMap = sleuthFileStandardItemSettings.stream().collect(Collectors.toMap(SleuthFileStandardItemSetting::getFileStandardItemId, Function.identity()));
        //设置标准值
        for (CheckFileStandardItemBo item : checkFileStandardItemBos
        ) {
            item.setItemCount(sleuthCheckFileStandardItems.size());
            SleuthFileStandardItemSetting setting = settingMap.get(item.getFileStandardItemId());
            if (!ObjectUtils.isEmpty(setting)) {
                StandardSettingBo standardSettingBo = new StandardSettingBo();
                standardSettingBo.setFileStandardItemSettingId(setting.getFileStandardItemSettingId());
                standardSettingBo.setFileStandardItemId(setting.getFileStandardItemId());
                standardSettingBo.setStandardType(setting.getStandardType());
                standardSettingBo.setComputeType(setting.getComputeType());
                standardSettingBo.setCategoryUniqueCode(setting.getCategoryUniqueCode());
                //标准项为定量时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.RATION.getType())) {
                    //值域类型为'通用标准'时
                    if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.STANDARD.getCode())) {
                        StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                        standardSettingBo.setStandardRationSetting(standardRationSetting);
                    }
                    //值域类型为'属性'时
                    if (standardSettingBo.getComputeType().equals(ComputeTypeEnum.ATTR.getCode())) {
                        //设置类目路径名称
                        standardSettingBo.setCategoryNamePath(categoryBaseBoMap.get(standardSettingBo.getCategoryUniqueCode()).getCategoryNamePath());
                        AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                        standardSettingBo.setAttrSetRationSetting(attrSetRationSetting);
                    }
                }
                //标准值为定性时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.PROPERTY.getType())) {
                    QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
                    standardSettingBo.setQualitativeSetting(qualitativeSetting);
                }
                //标准值为枚举时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.ENUMS.getType())) {
                    EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
                    standardSettingBo.setEnumsSetting(enumsSetting);
                }
                //标准值为判断时
                if (standardSettingBo.getStandardType().equals(StandardTypeEnum.YES_NO.getType())) {
                    JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
                    standardSettingBo.setJudgeSetting(judgeSetting);
                }
                item.setStandardSetting(standardSettingBo);
            }
        }
        //封装返回
        PagedResultVo<CheckFileStandardItemBo> pagedResultVo = new PagedResultVo<>(sleuthCheckFileStandardItems, checkFileStandardItemBos);
        return pagedResultVo;
    }

    @Override
    public List<FileStandardItemBo> fileItemListQuery(Long fileId) {
        SleuthCheckFileStandardItem sleuthCheckFileStandardItem = new SleuthCheckFileStandardItem();
        sleuthCheckFileStandardItem.setCheckFileId(fileId);
        sleuthCheckFileStandardItem.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckFileStandardItem> sleuthCheckFileStandardItems = sleuthCheckFileStandardItemService.selectList(sleuthCheckFileStandardItem);
        List<FileStandardItemBo> fileStandardItemBos = BeanMapperUtils.copyProperties(sleuthCheckFileStandardItems, FileStandardItemBo.class);
        return fileStandardItemBos;
    }

    @Override
    public CheckFileItemBo getFileStandardItem(Long fileStandardItemId) {
        SleuthCheckFileStandardItem sleuthCheckFileStandardItem = sleuthCheckFileStandardItemService.selectById(fileStandardItemId);
        CheckFileItemBo checkFileItemBo = BeanMapperUtils.copyProperties(sleuthCheckFileStandardItem, CheckFileItemBo.class);
        SleuthFileStandardItemSetting param = new SleuthFileStandardItemSetting();
        param.setFileStandardItemId(fileStandardItemId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        SleuthFileStandardItemSetting setting = sleuthFileStandardItemSettingService.selectOne(param);
        if (ObjectUtils.isEmpty(setting)) {
            return checkFileItemBo;
        }
        checkFileItemBo = BeanMapperUtils.copyProperties(setting, CheckFileItemBo.class);

        if (setting.getStandardType() == StandardTypeEnum.RATION.getType()) {
            if (setting.getComputeType() == ComputeTypeEnum.STANDARD.getCode()) {
                StandardRationSetting standardRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), StandardRationSetting.class);
                checkFileItemBo.setStandardRationSetting(standardRationSetting);
            }
            if (setting.getComputeType() == ComputeTypeEnum.ATTR.getCode()) {
                AttrSetRationSetting attrSetRationSetting = JsonUtil.toBean(setting.getStandardItemDetail(), AttrSetRationSetting.class);
                checkFileItemBo.setAttrSetRationSetting(attrSetRationSetting);
            }
        }
        if (setting.getStandardType() == StandardTypeEnum.PROPERTY.getType()) {
            QualitativeSetting qualitativeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), QualitativeSetting.class);
            checkFileItemBo.setQualitativeSetting(qualitativeSetting);
        }
        if (setting.getStandardType() == StandardTypeEnum.YES_NO.getType()) {
            JudgeSetting judgeSetting = JsonUtil.toBean(setting.getStandardItemDetail(), JudgeSetting.class);
            checkFileItemBo.setJudgeSetting(judgeSetting);
        }
        if (setting.getStandardType() == StandardTypeEnum.ENUMS.getType()) {
            EnumsSetting enumsSetting = JsonUtil.toBean(setting.getStandardItemDetail(), EnumsSetting.class);
            checkFileItemBo.setEnumsSetting(enumsSetting);
        }
        return checkFileItemBo;
    }

    /**
     * 标准文件控制标准项对象封装
     *
     * @param sleuthCheckFileStandardItems
     * @return
     */
    private List<CheckFileStandardItemBo> fileInfoConvert(List<SleuthCheckFileStandardItem> sleuthCheckFileStandardItems) {
        if (CollectionUtils.isEmpty(sleuthCheckFileStandardItems)) {
            return null;
        }

        List<CheckFileStandardItemBo> checkFileStandardItemBoList = new ArrayList<>();
        //对象赋值 后 添加到数组中
        for (SleuthCheckFileStandardItem s : sleuthCheckFileStandardItems
        ) {
            CheckFileStandardItemBo checkFileStandardItemBo = new CheckFileStandardItemBo();
            checkFileStandardItemBo.setFileStandardItemId(s.getFileStandardItemId());
            checkFileStandardItemBo.setCheckFileId(s.getCheckFileId());
            checkFileStandardItemBo.setItemName(s.getItemName());
            checkFileStandardItemBo.setStandardClassify(s.getStandardClassify());
            checkFileStandardItemBo.setTargetObjectType(s.getTargetObjectType());
            checkFileStandardItemBo.setCheckContentType(s.getCheckContentType());
            checkFileStandardItemBo.setItemGroup(s.getItemGroup());
            checkFileStandardItemBoList.add(checkFileStandardItemBo);
        }
        return checkFileStandardItemBoList;
    }

    @Override
    public List<AttrRationSettingBo> doAttrInfo(List<AttrSettingExcelCmd> cmds, String categoryUniqueCode) {
        List<AttrRationSettingBo> attrRationSettingBos = Lists.newArrayList();
        if (CollectionUtils.isEmpty(cmds)) {
            return attrRationSettingBos;
        }
        for (AttrSettingExcelCmd it : cmds) {
            try {
                /*if (it.getMax() != null && it.getMin() != null && it.getMax().equals(it.getMin())) {
                    continue;
                }*/
                Map<String, String> attrSet = it.getAttrSet();
                List<CategoryAttr> categoryAttrs = Lists.newArrayList();
                attrSet.forEach((k, v) -> {
                    categoryAttrs.add(new CategoryAttr(k, v));
                });

                CheckAttrUUID checkAttrUUID = attrUUID(categoryAttrs);
                AttrRationSettingBo bo = new AttrRationSettingBo();
                bo.setAttrs(categoryAttrs);
                AttrRationSetting stting = new AttrRationSetting();

                stting.setAttrSetName(checkAttrUUID.getAttrSetName());
                stting.setAttrSetUUID(checkAttrUUID.getAttrSetUUID());

                RationRuleSetting ruleSetting = new RationRuleSetting();

                ruleSetting.setMax(it.getMax() != null ? new BigDecimal(it.getMax()) : null);
                ruleSetting.setMaxBorder(StringUtils.equals(it.getMaxInclude(), ("是")) ? 1 : 0);
                ruleSetting.setMin(it.getMin() != null ? new BigDecimal(it.getMin()) : null);
                ruleSetting.setMinBorder(StringUtils.equals(it.getMinInclude(), ("是")) ? 1 : 0);

                ruleSetting.check();

                stting.setSetting(ruleSetting);
                //stting.setAttrSetCode(it.getAttrSetCode());
                bo.setAttrRationSetting(stting);
                attrRationSettingBos.add(bo);
            } catch (Exception e) {
                logger.error("doAttrInfo-error", e);
            }
        }
        return attrRationSettingBos;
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
