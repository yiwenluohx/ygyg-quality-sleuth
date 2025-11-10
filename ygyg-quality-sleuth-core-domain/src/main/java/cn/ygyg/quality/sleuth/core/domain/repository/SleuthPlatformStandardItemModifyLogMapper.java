package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemModifyLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_platform_standard_item_modify_log
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardItemModifyLogMapper extends Mapper<SleuthPlatformStandardItemModifyLog> {

    void updateLogReadFlag(@Param("modifyLogIdList") List<Long> modifyLogIdList);
}