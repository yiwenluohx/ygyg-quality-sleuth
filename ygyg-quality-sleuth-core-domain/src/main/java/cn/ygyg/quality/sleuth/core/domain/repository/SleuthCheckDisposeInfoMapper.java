package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.ProcessedSyncListCmd;
import com.github.pagehelper.Page;

/**
 * sleuth_check_dispose_info
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/05/16 10:42
 */
public interface SleuthCheckDisposeInfoMapper extends Mapper<SleuthCheckDisposeInfo> {
    Page<SleuthCheckDisposeInfo> querySyncOpinions(ProcessedSyncListCmd cmd);

    Integer updateDisposeInfo(SleuthCheckDisposeInfo param);
}