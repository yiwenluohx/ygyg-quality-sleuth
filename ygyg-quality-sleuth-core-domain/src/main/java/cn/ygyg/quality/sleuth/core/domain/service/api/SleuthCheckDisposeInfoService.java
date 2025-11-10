package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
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
public interface SleuthCheckDisposeInfoService extends IBaseService<SleuthCheckDisposeInfo> {
    /**
     * 分页查询协同意见列表
     * @param cmd
     * @return
     */
    Page<SleuthCheckDisposeInfo> querySyncOpinionList(ProcessedSyncListCmd cmd);

    /**
     * 更新处理信息
     * @param param
     * @return
     */
    Integer updateDisposeInfo(SleuthCheckDisposeInfo param);
}