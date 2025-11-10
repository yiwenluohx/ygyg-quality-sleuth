package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;

import java.util.List;

/**
 * sleuth_platform_standard_item_setting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardItemSettingService extends IBaseService<SleuthPlatformStandardItemSetting> {


    List<SleuthPlatformStandardItemSetting> selectPlatformItemSettings(List<Long> standardItemIds);

    void deleteBatchByItemIds(List<Long> itemIds);

    void deleteByStandardId(Long platformStandardId);

    List<SleuthPlatformStandardItemSetting> queryErrorInfo();
}