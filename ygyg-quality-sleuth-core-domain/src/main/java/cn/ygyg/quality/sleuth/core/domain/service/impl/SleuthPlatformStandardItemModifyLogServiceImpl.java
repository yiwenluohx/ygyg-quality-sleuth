package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.ModifyLogTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.common.util.JsonDiffUtil;
import cn.ygyg.quality.sleuth.common.util.JsonUtil;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemModifyLog;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.common.constant.LogDiffField;
import cn.ygyg.quality.sleuth.core.domain.model.ModifyLogInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardInfo;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthPlatformStandardItemModifyLogMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemModifyLogService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * sleuth_platform_standard_item_modify_log
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthPlatformStandardItemModifyLogService")
public class SleuthPlatformStandardItemModifyLogServiceImpl extends BaseService<SleuthPlatformStandardItemModifyLog, SleuthPlatformStandardItemModifyLogMapper> implements SleuthPlatformStandardItemModifyLogService {


    @Autowired
    private SleuthPlatformStandardService standardService;
    @Autowired
    private SleuthPlatformStandardItemService sleuthPlatformStandardItemService;
    @Autowired
    private SnowflakeHandler snowflakeHandler;

    /**
     * @param platformStandardInfo 即将生效版本
     */
    @Override
    @Transactional
    public void log(PlatformStandardInfo platformStandardInfo) {


        //正在版本标准
        SleuthPlatformStandard upVersionPlatformStandard = standardService.selectValidOne(platformStandardInfo.getSleuthPlatformStandard().getPlatformStandardUniqueCode());

        //第一次 不用记录对比
        if (upVersionPlatformStandard == null) {
            return;
        }

        //最新上个版本最新内容
        PlatformStandardInfo upVersionPlatformStandardInfo = sleuthPlatformStandardItemService.queryStandardInfo(upVersionPlatformStandard);

        //新个版本所有的项
        List<String> itemUniqueCodes = platformStandardInfo.getItemDic().values().stream().map(it -> it.getItemUniqueCode()).collect(Collectors.toList());
        //上个版本所有的项
        List<String> upVersionItemUniqueCodes = upVersionPlatformStandardInfo.getItemDic().values().stream().map(it -> it.getItemUniqueCode()).collect(Collectors.toList());

        List<String> insertCodes = Lists.newArrayList();
        List<String> deleteCodes = Lists.newArrayList();
        List<String> diffCodes = Lists.newArrayList();

        for (String code : itemUniqueCodes) {
            if (upVersionItemUniqueCodes.contains(code)) {
                //存在
                diffCodes.add(code);
            } else {
                //新增
                insertCodes.add(code);
            }
        }
        //移除
        upVersionItemUniqueCodes.removeAll(itemUniqueCodes);
        deleteCodes.addAll(upVersionItemUniqueCodes);

        /** 删除  新增  修改 集合**/

        ArrayList<SleuthPlatformStandardItemModifyLog> insetDb = Lists.newArrayList();

        for (String code : insertCodes) {
            insetDb.add(insertOf(platformStandardInfo, code));
        }

        for (String code : deleteCodes) {
            insetDb.add(deleteOf(platformStandardInfo, upVersionPlatformStandardInfo, code));
        }

        for (String code : diffCodes) {
            Pair<SleuthPlatformStandardItem, SleuthPlatformStandardItemSetting> target = findByItemCode(code, platformStandardInfo);
            LogDiffField targetDiffField = buildDiffField(target.getKey(), target.getRight());

            Pair<SleuthPlatformStandardItem, SleuthPlatformStandardItemSetting> source = findByItemCode(code, upVersionPlatformStandardInfo);
            LogDiffField sourceDiffField = buildDiffField(source.getKey(), source.getRight());
            List<String> strings = JsonDiffUtil.compareJson(sourceDiffField, targetDiffField);
            if (!CollectionUtils.isEmpty(strings)) {
                SleuthPlatformStandardItemModifyLog sleuthPlatformStandardItemModifyLog = buildLocalContext(platformStandardInfo);
                sleuthPlatformStandardItemModifyLog.setItemUniqueCode(code);
                sleuthPlatformStandardItemModifyLog.setModifyType(ModifyLogTypeEnum.MODIFY.getCode());
                ModifyLogInfo modifyLogInfo = new ModifyLogInfo();
                modifyLogInfo.setTarget(targetDiffField);
                modifyLogInfo.setSource(sourceDiffField);
                modifyLogInfo.setModifyField(strings);
                sleuthPlatformStandardItemModifyLog.setLogInfo(JsonUtil.toJson(modifyLogInfo));
                insetDb.add(sleuthPlatformStandardItemModifyLog);
            }

        }
        if(insetDb.size()>0){
            this.getMapper().insertList(insetDb);
        }

    }

    @Override
    public void updateLogReadFlag(List<Long> modifyLogIdList) {
        this.getMapper().updateLogReadFlag(modifyLogIdList);
    }


    /**
     * 查询新项数据
     *
     * @param itemCode
     * @param standardInfo
     * @return
     */
    private Pair<SleuthPlatformStandardItem, SleuthPlatformStandardItemSetting> findByItemCode(String itemCode, PlatformStandardInfo standardInfo) {
        SleuthPlatformStandardItem standardItem = standardInfo.getItemDic().values().stream().filter(it -> it.getItemUniqueCode().equals(itemCode)).findFirst().get();
        SleuthPlatformStandardItemSetting standardItemSetting = standardInfo.getItemSettings().get(standardItem.getPlatformStandardItemId());
        return Pair.of(standardItem, standardItemSetting);
    }

    private LogDiffField buildDiffField(SleuthPlatformStandardItem standardItem, SleuthPlatformStandardItemSetting standardItemSetting) {
        LogDiffField logDiffFile = new LogDiffField();
        logDiffFile.setFileNo(standardItem.getFileNo());
        logDiffFile.setItemName(standardItem.getItemName());
        logDiffFile.setStandardItemDetail(standardItemSetting.getStandardItemDetail());
        logDiffFile.setCheckContentType(standardItem.getCheckContentType());
        logDiffFile.setItemGroup(standardItem.getItemGroup());
        logDiffFile.setStandardClassify(standardItem.getStandardClassify());
        logDiffFile.setTargetObjectType(standardItem.getTargetObjectType());
        logDiffFile.setValueSourceType(standardItem.getValueSourceType());
        logDiffFile.setComputeType(standardItemSetting.getComputeType());
        logDiffFile.setStandardType(standardItemSetting.getStandardType());
        return logDiffFile;
    }


    private SleuthPlatformStandardItemModifyLog insertOf(PlatformStandardInfo platformStandardInfo, String itemUniqueCode) {

        SleuthPlatformStandardItemModifyLog sleuthPlatformStandardItemModifyLog = buildLocalContext(platformStandardInfo);
        sleuthPlatformStandardItemModifyLog.setItemUniqueCode(itemUniqueCode);
        sleuthPlatformStandardItemModifyLog.setModifyType(ModifyLogTypeEnum.INSERT.getCode());
        ModifyLogInfo modifyLogInfo = new ModifyLogInfo();
        Pair<SleuthPlatformStandardItem, SleuthPlatformStandardItemSetting> byItemCode = findByItemCode(itemUniqueCode, platformStandardInfo);
        modifyLogInfo.setTarget(buildDiffField(byItemCode.getKey(), byItemCode.getValue()));
        sleuthPlatformStandardItemModifyLog.setLogInfo(JsonUtil.toJson(modifyLogInfo));

        return sleuthPlatformStandardItemModifyLog;
    }


    private SleuthPlatformStandardItemModifyLog deleteOf(PlatformStandardInfo platformStandardInfo, PlatformStandardInfo upVersionPlatformStandardInfo, String itemUniqueCode) {
        SleuthPlatformStandardItemModifyLog sleuthPlatformStandardItemModifyLog = buildLocalContext(platformStandardInfo);
        sleuthPlatformStandardItemModifyLog.setItemUniqueCode(itemUniqueCode);
        sleuthPlatformStandardItemModifyLog.setModifyType(ModifyLogTypeEnum.DELETE.getCode());
        ModifyLogInfo modifyLogInfo = new ModifyLogInfo();
        Pair<SleuthPlatformStandardItem, SleuthPlatformStandardItemSetting> byItemCode = findByItemCode(itemUniqueCode, upVersionPlatformStandardInfo);
        modifyLogInfo.setTarget(buildDiffField(byItemCode.getKey(), byItemCode.getValue()));
        sleuthPlatformStandardItemModifyLog.setLogInfo(JsonUtil.toJson(modifyLogInfo));
        return sleuthPlatformStandardItemModifyLog;
    }



    private SleuthPlatformStandardItemModifyLog buildLocalContext(PlatformStandardInfo platformStandardInfo) {
        SleuthPlatformStandard sleuthPlatformStandard = platformStandardInfo.getSleuthPlatformStandard();
        SleuthPlatformStandardItemModifyLog sleuthPlatformStandardItemModifyLog = new SleuthPlatformStandardItemModifyLog();
        sleuthPlatformStandardItemModifyLog.setModifyLogId(snowflakeHandler.nextId());
/*        sleuthPlatformStandardItemModifyLog.setItemUniqueCode();
        sleuthPlatformStandardItemModifyLog.setModifyType();
        sleuthPlatformStandardItemModifyLog.setLogInfo();*/
        sleuthPlatformStandardItemModifyLog.setPlatformStandardId(sleuthPlatformStandard.getPlatformStandardId());
        sleuthPlatformStandardItemModifyLog.setPlatformStandardUniqueCode(sleuthPlatformStandard.getPlatformStandardUniqueCode());

        sleuthPlatformStandardItemModifyLog.setReadFlag(0);

        sleuthPlatformStandardItemModifyLog.setCreateByEnterpriseId(LocalContext.getEid());
        sleuthPlatformStandardItemModifyLog.setCreateByUserId(LocalContext.getUserId());
        sleuthPlatformStandardItemModifyLog.setUpdateByEnterpriseId(LocalContext.getEid());
        sleuthPlatformStandardItemModifyLog.setUpdateByUserId(LocalContext.getUserId());
        sleuthPlatformStandardItemModifyLog.setDeleteFlag(YesOrNo._0.getCode());

        return sleuthPlatformStandardItemModifyLog;
    }

}