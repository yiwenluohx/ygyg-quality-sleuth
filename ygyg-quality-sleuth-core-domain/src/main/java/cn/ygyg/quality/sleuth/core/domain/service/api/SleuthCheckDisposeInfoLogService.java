package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfoLog;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckDisposeInfoExtBo;

import java.util.List;

/**
 * sleuth_check_dispose_info_log
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
public interface SleuthCheckDisposeInfoLogService extends IBaseService<SleuthCheckDisposeInfoLog> {
    /**
     * 查询更新记录数量
     * @return
     */
    List<CheckDisposeInfoExtBo> queryUpdateCount(List<Long> infoIds);
}