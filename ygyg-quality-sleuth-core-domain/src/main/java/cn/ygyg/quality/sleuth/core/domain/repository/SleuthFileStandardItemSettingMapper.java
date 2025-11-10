package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthFileStandardItemSetting;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_file_standard_item_setting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthFileStandardItemSettingMapper extends Mapper<SleuthFileStandardItemSetting> {
    /**
     * 根据文件指标项ids获取配置信息
     * @param fileStandardItemIds
     * @return
     */
    List<SleuthFileStandardItemSetting> selectFileItemSettings(@Param("fileStandardItemIds") List<Long> fileStandardItemIds);
}