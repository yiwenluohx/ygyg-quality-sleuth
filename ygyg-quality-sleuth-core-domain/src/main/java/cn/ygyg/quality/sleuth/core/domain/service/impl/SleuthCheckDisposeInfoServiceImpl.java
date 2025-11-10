package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProcessedSyncListCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckDisposeInfoMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckDisposeInfoService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

/**
 * sleuth_check_dispose_info
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/05/16 10:42
 */
@Service("sleuthCheckDisposeInfoService")
public class SleuthCheckDisposeInfoServiceImpl extends BaseService<SleuthCheckDisposeInfo, SleuthCheckDisposeInfoMapper> implements SleuthCheckDisposeInfoService {

    @Override
    public Page<SleuthCheckDisposeInfo> querySyncOpinionList(ProcessedSyncListCmd cmd) {
        PageHelper.startPage(cmd.getPagerModel().getPageNum(), cmd.getPagerModel().getPageSize());
        return this.getMapper().querySyncOpinions(cmd);
    }

    @Override
    public Integer updateDisposeInfo(SleuthCheckDisposeInfo param) {
        return this.getMapper().updateDisposeInfo(param);
    }
}