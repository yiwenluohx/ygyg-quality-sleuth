package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfoLog;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckDisposeInfoExtBo;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckDisposeInfoLogMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckDisposeInfoLogService;
import cn.quality.framework.mybatis.service.impl.BaseService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_dispose_info_log
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
@Service("sleuthCheckDisposeInfoLogService")
public class SleuthCheckDisposeInfoLogServiceImpl extends BaseService<SleuthCheckDisposeInfoLog,SleuthCheckDisposeInfoLogMapper> implements SleuthCheckDisposeInfoLogService {

    @Override
    public List<CheckDisposeInfoExtBo> queryUpdateCount(List<Long> infoIds) {
        return this.getMapper().queryUpdateCount(infoIds);
    }
}