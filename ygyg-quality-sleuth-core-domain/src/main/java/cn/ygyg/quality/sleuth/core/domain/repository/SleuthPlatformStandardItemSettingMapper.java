package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemSetting;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_platform_standard_item_setting
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardItemSettingMapper extends Mapper<SleuthPlatformStandardItemSetting> {
    /**
     * 根据 平台标准项Id 查询平台标准项配置
     * @param standardItemIds
     * @return
     */
    List<SleuthPlatformStandardItemSetting> selectPlatformItemSettings(@Param("standardItemIds") List<Long> standardItemIds);
    void updateBatchByItemIds(@Param("list") List<Long> itemIds);


    /**
     * 逻辑删除
     * @param platformStandardId
     */
    void deleteByStandardId(@Param("platformStandardId") Long platformStandardId);

    List<SleuthPlatformStandardItemSetting> queryErrorInfo();
}