package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthPlatformStandardItemSettingMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthPlatformStandardItemSettingService;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * sleuth_platform_standard_item_setting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthPlatformStandardItemSettingService")
public class SleuthPlatformStandardItemSettingServiceImpl extends BaseService<SleuthPlatformStandardItemSetting, SleuthPlatformStandardItemSettingMapper> implements SleuthPlatformStandardItemSettingService {


    @Override
    public List<SleuthPlatformStandardItemSetting> selectPlatformItemSettings(List<Long> standardItemIds) {
        return this.getMapper().selectPlatformItemSettings(standardItemIds);
    }

    @Override
    public void deleteBatchByItemIds(List<Long> itemIds) {
        if (CollectionUtils.isEmpty(itemIds)) {
            return;
        }
        this.getMapper().updateBatchByItemIds(itemIds);
    }

    @Override
    public void deleteByStandardId(Long platformStandardId) {
        this.getMapper().deleteByStandardId(platformStandardId);
    }

    @Override
    public List<SleuthPlatformStandardItemSetting> queryErrorInfo() {
        return this.getMapper().queryErrorInfo();
    }
}