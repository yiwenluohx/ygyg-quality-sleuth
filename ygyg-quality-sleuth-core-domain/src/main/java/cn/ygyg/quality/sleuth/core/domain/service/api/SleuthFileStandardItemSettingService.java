package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthFileStandardItemSetting;

import java.util.List;

/**
 * sleuth_file_standard_item_setting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthFileStandardItemSettingService extends IBaseService<SleuthFileStandardItemSetting> {

    /**
     * 根据文件指标项ids获取配置信息
     * @param fileStandardItemIds
     * @return
     */
    List<SleuthFileStandardItemSetting> selectFileItemSettings(List<Long> fileStandardItemIds);

    /**
     * 根据指标项id查询
     * @param itemId
     * @return
     */
    SleuthFileStandardItemSetting findByStandardItemId(Long itemId);
}