package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthPlatformStandardItemModifyLog;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlatformStandardInfo;

import java.util.List;

/**
 * sleuth_platform_standard_item_modify_log
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
public interface SleuthPlatformStandardItemModifyLogService extends IBaseService<SleuthPlatformStandardItemModifyLog> {

    void log(PlatformStandardInfo platformStandardInfo);

    void updateLogReadFlag(List<Long> modifyLogIdList);
}