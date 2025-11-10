package cn.ygyg.quality.sleuth.application.standarditem;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.quality.framework.core.exception.ServiceException;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardItemCmd;
import cn.ygyg.quality.sleuth.core.domain.model.itemsetting.StaticStandardSetting;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.common.enums.config.ComputeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.config.StandardTypeEnum;
import cn.ygyg.quality.sleuth.common.threadLocal.LocalContext;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckFileStandardItem;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthFileStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.handler.SnowflakeHandler;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckFileStandardItemService;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthFileStandardItemSettingService;
import com.google.common.collect.Lists;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.PostConstruct;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 文件标准项
 *
 * @author suqingbo
 * @version 1.0.0
 * @date: 2022/11/13 16:56
 */
@Component
public class FileStandardItemHandle extends ItemHandleAbstractService<StandardItemCmd> {


    @Autowired
    SleuthCheckFileStandardItemService fileStandardItemService;

    @Autowired
    SnowflakeHandler snowflakeHandler;

    @Autowired
    SleuthFileStandardItemSettingService standardItemSettingService;


    @PostConstruct
    void init(){
        serviceMap.put(FileStandardItemHandle.class,this);
    }

    /**
     * 在执行逻辑之前对参数的预处理，保证数据的准确性
     * @param param
     */
    @Override
    protected void preHandle(StandardItemCmd param) {
        param.setItemName(param.getItemName().trim());
    }

    @Override
    protected void checkItemBase(StandardItemCmd param) {
        if(!validateFile(Lists.newArrayList(param.getCheckFileId()))){
            throw new ServiceException("指标项关联文件已过期");
        }
        SleuthCheckFileStandardItem standardItem = new SleuthCheckFileStandardItem();
        standardItem.setCheckFileId(param.getCheckFileId());
        standardItem.setItemName(param.getItemName());
        standardItem.setDeleteFlag(YesOrNo._0.getCode());
        List<SleuthCheckFileStandardItem> validByCategoryName = fileStandardItemService.selectList(standardItem);
        boolean add = param.getFileStandardItemId() == null || param.getFileStandardItemId() <= 0L;
        if (!add) {
            validByCategoryName =validByCategoryName.stream().filter(item->item.getFileStandardItemId().compareTo(param.getFileStandardItemId())!=0).collect(Collectors.toList());
        }
        if (!CollectionUtils.isEmpty(validByCategoryName)) {
            throw new ServiceException("项名称重复");
        }
    }

    @Override
    @Transactional
    public void handle(StandardItemCmd param) {
        SleuthCheckFileStandardItem standardItem = BeanMapperUtils.copyProperties(param, SleuthCheckFileStandardItem.class);
        boolean add = param.getFileStandardItemId() == null || param.getFileStandardItemId() <= 0L;
        if (add) {
            standardItem.setFileStandardItemId(snowflakeHandler.nextId());
        }else{
            SleuthCheckFileStandardItem updateItem = fileStandardItemService.selectById(param.getFileStandardItemId());
            if(Objects.isNull(updateItem)||updateItem.getDeleteFlag()==YesOrNo._1.getCode()){
                throw new ServiceException("指标项查询异常");
            }
        }
        standardItem.setDeleteFlag(YesOrNo._0.getCode());
        standardItem.setCreateByEnterpriseId(LocalContext.getEid() == null ? 0L : LocalContext.getEid());
        standardItem.setUpdateByEnterpriseId(LocalContext.getEid() == null ? 0L : LocalContext.getEid());
        standardItem.setCreateByUserId(LocalContext.getUserId() == null ? 0L : LocalContext.getUserId());
        standardItem.setUpdateByUserId(LocalContext.getUserId() == null ? 0L : LocalContext.getUserId());
        //项配置
        StaticStandardSetting staticStandardSetting = param.getStaticStandardSetting();
        SleuthFileStandardItemSetting standardItemSetting = new SleuthFileStandardItemSetting();
        if(!add){
            Long settingId = standardItemSettingService.findByStandardItemId(param.getFileStandardItemId()).getFileStandardItemSettingId();
            standardItemSetting.setFileStandardItemSettingId(settingId);
        }else{
            standardItemSetting.setFileStandardItemSettingId(snowflakeHandler.nextId());
        }
        standardItemSetting.setFileStandardItemId(standardItem.getFileStandardItemId());
        standardItemSetting.setStandardType(param.getStandardType());
        standardItemSetting.setComputeType(staticStandardSetting.getComputeType());
        standardItemSetting.setStandardItemDetail(covertDetail(staticStandardSetting));
        String categoryUniqueCode = "";
        if(param.getStandardType()== StandardTypeEnum.RATION.getType()&&standardItemSetting.getComputeType()== ComputeTypeEnum.ATTR.getCode()){
            categoryUniqueCode = staticStandardSetting.getCategoryUniqueCode();
        }
        standardItemSetting.setCategoryUniqueCode(categoryUniqueCode);
        standardItemSetting.setDeleteFlag(YesOrNo._0.getCode());
        standardItemSetting.setCreateByEnterpriseId(LocalContext.getEid());
        standardItemSetting.setUpdateByEnterpriseId(LocalContext.getEid());
        standardItemSetting.setCreateByUserId(LocalContext.getUserId());
        standardItemSetting.setUpdateByUserId(LocalContext.getUserId());

        if(add){
            fileStandardItemService.insert(standardItem);
            standardItemSettingService.insert(standardItemSetting);
        }else{
            fileStandardItemService.update(standardItem);
            standardItemSettingService.update(standardItemSetting);
        }
    }
}
