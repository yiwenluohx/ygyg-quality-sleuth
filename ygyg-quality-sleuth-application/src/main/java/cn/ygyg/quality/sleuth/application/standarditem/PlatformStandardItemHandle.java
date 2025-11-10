package cn.ygyg.quality.sleuth.application.standarditem;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.model.cmd.PlatformItemCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.StandardStateEnum;
import cn.ygyg.quality.sleuth.common.enums.config.ValueSourceEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.entity.QasleuthCheckFile;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandard;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.QasleuthCheckFileService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemSettingService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardService;
import com.google.common.collect.Lists;
import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/12 16:44
 */
@Service
public class PlatformStandardItemHandle extends ItemHandleAbstractService<PlatformItemCmd> {

    @Autowired
    SleuthPlatformStandardItemService standardItemService;


    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Autowired
    SleuthPlatformStandardItemSettingService itemSettingService;

    @Autowired
    SleuthPlatformStandardService sleuthPlatformStandardService;

    @PostConstruct
    void init(){
        serviceMap.put(PlatformStandardItemHandle.class,this);
    }

    /**
     * 在执行逻辑之前对参数的预处理，保证数据的准确性
     * @param param
     */
    @Override
    protected void preHandle(PlatformItemCmd param) {
        param.setItemName(param.getItemName().trim());
    }


        @Override
    protected void checkItemBase(PlatformItemCmd param) {
        //校验标准状态
        checkStandard(param.getPlatformStandardId());

        boolean addFlag = param.getPlatformStandardItemId()==null||param.getPlatformStandardItemId()<=0;
        if (param.getValueSourceType() != ValueSourceEnum.DEFINED.getType()) {
            if(param.getCheckFileId() == null || param.getCheckFileId() <= 0){
                throw new ServiceException("非自定义类型依据文件必选");
            }
            if(param.getFileStandardItemId()==null||param.getFileStandardItemId()<=0){
                throw new ServiceException("非自定义类型文件指标项id必传");
            }
            if(!validateFile(Lists.newArrayList(param.getCheckFileId()))){
                throw new ServiceException("指标项关联文件已过期");
            }
        }
        SleuthPlatformStandardItem standardItem = new SleuthPlatformStandardItem();
        standardItem.setItemName(param.getItemName());
        standardItem.setPlatformStandardId(param.getPlatformStandardId());
        standardItem.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthPlatformStandardItem> standardItemList = standardItemService.selectList(standardItem);
        if(!addFlag){
            //校验标准项
            checkItem(param.getPlatformStandardItemId());

            standardItemList = standardItemList.stream().filter(x->x.getPlatformStandardItemId().compareTo(param.getPlatformStandardItemId())!=0).collect(Collectors.toList());
        }
        if (!CollectionUtils.isEmpty(standardItemList)) {
            throw new ServiceException("当前平台标准下已存在相同名称的项");
        }
    }

    private void checkItem(Long itemId){
        SleuthPlatformStandardItem standardItem = standardItemService.selectById(itemId);
        if(Objects.isNull(standardItem)){
            throw new ServiceException("没有查到对应指标项");
        }
        if(standardItem.getDeleteFlag()==YesOrNo._1.getCode()){
            throw new ServiceException("指标项已删除");
        }
    }

    private void checkStandard(Long platformStandardId){
        SleuthPlatformStandard sleuthPlatformStandard = sleuthPlatformStandardService.selectOne(platformStandardId);
        if (Objects.isNull(sleuthPlatformStandard)) {
            throw new ServiceException("平台标准不存在", Level.INFO);
        }
        if(sleuthPlatformStandard.getState()!= StandardStateEnum.DRAFT.getCode()){
            throw new ServiceException("当前状态已变更,不允许编辑");
        }
    }

    @Override
    @Transactional
    public void handle(PlatformItemCmd param) {
        QasleuthCheckFile checkFile = new QasleuthCheckFile();
        if(param.getValueSourceType()!=ValueSourceEnum.DEFINED.getType()){
            List<QasleuthCheckFile> fileList = qasleuthCheckFileService.selectFileLists(Lists.newArrayList(param.getCheckFileId()));
            if (CollectionUtils.isEmpty(fileList)) {
                throw new ServiceException("文件不存在");
            }
            checkFile = fileList.get(0);
        }
        boolean add = param.getPlatformStandardItemId() == null || param.getPlatformStandardItemId()<= 0L;
        SleuthPlatformStandardItem standardItem = BeanMapperUtils.copyProperties(param, SleuthPlatformStandardItem.class);
        standardItem.setPlatformStandardItemId(snowflakeHandler.nextId());
        standardItem.setItemUniqueCode(String.valueOf(snowflakeHandler.nextId()));
        if(!add){
            SleuthPlatformStandardItem updateItem = standardItemService.selectById(param.getPlatformStandardItemId());
            standardItem.setPlatformStandardItemId(updateItem.getPlatformStandardItemId());
            standardItem.setItemUniqueCode(updateItem.getItemUniqueCode());
        }
        standardItem.setFileNo(checkFile.getFileNo());
        standardItem.setFileName(checkFile.getFileName());
        standardItem.setDeleteFlag(YesOrNo._0.getCode());
        standardItem.setCreateByUserId(LocalContext.getUserId());
        standardItem.setUpdateByUserId(LocalContext.getUserId());
        standardItem.setCreateByEnterpriseId(LocalContext.getEid());
        standardItem.setUpdateByEnterpriseId(LocalContext.getEid());
        resetFileInfo(standardItem);

        Long num = add ? standardItemService.insert(standardItem) : standardItemService.update(standardItem);

        SleuthPlatformStandardItemSetting itemSetting = add ? new SleuthPlatformStandardItemSetting() : selectSetting(standardItem.getPlatformStandardItemId());

        itemSetting.setPlatformStandardItemId(standardItem.getPlatformStandardItemId());
        if(add){
            itemSetting.setPlatformStandardItemSettingId(snowflakeHandler.nextId());
        }
        itemSetting.setComputeType(param.getStaticStandardSetting().getComputeType());
        itemSetting.setPlatformStandardId(param.getPlatformStandardId());
        itemSetting.setStandardType(param.getStandardType());
        itemSetting.setStandardItemDetail(covertDetail(param.getStaticStandardSetting()));
        itemSetting.setDeleteFlag(YesOrNo._0.getCode());
        itemSetting.setCreateByUserId(LocalContext.getUserId());
        itemSetting.setUpdateByUserId(LocalContext.getUserId());
        itemSetting.setCreateByEnterpriseId(LocalContext.getEid());
        itemSetting.setUpdateByEnterpriseId(LocalContext.getEid());
        Long settingNum = add ? itemSettingService.insert(itemSetting) : itemSettingService.update(itemSetting);
    }

    private void resetFileInfo(SleuthPlatformStandardItem standardItem){
        if(standardItem.getValueSourceType()==ValueSourceEnum.DEFINED.getType()){
            standardItem.setCheckFileId(0L);
            standardItem.setFileStandardItemId(0L);
            standardItem.setFileNo("");
            standardItem.setFileName("");
        }
    }

    private SleuthPlatformStandardItemSetting selectSetting(Long standardItemId){
        SleuthPlatformStandardItemSetting itemSetting = new SleuthPlatformStandardItemSetting();
        itemSetting.setPlatformStandardItemId(standardItemId);
        itemSetting.setDeleteFlag(YesOrNo._0.getCode());
        return itemSettingService.selectOne(itemSetting);
    }
}
