package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthFileStandardItemSetting;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthFileStandardItemSettingMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthFileStandardItemSettingService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_file_standard_item_setting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthFileStandardItemSettingService")
public class SleuthFileStandardItemSettingServiceImpl extends BaseService<SleuthFileStandardItemSetting,SleuthFileStandardItemSettingMapper> implements SleuthFileStandardItemSettingService {

    @Override
    public List<SleuthFileStandardItemSetting> selectFileItemSettings(List<Long> fileStandardItemIds) {
        return this.getMapper().selectFileItemSettings(fileStandardItemIds);
    }

    @Override
    public SleuthFileStandardItemSetting findByStandardItemId(Long itemId) {
        SleuthFileStandardItemSetting itemSetting = new SleuthFileStandardItemSetting();
        itemSetting.setFileStandardItemId(itemId);
        itemSetting.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectOne(itemSetting);
    }
}