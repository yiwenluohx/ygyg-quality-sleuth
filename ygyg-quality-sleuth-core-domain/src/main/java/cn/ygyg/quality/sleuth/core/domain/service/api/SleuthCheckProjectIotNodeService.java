package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectIotNode;

import java.util.List;

/**
 * sleuth_check_project_iot_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
public interface SleuthCheckProjectIotNodeService extends IBaseService<SleuthCheckProjectIotNode> {
    /**
     * 根据实例id查询物联信息
     *
     * @param projectId
     * @return
     */
    List<SleuthCheckProjectIotNode> queryIotNodeByProjectId(Long projectId);

    void deleteByProjectId(Long projectId);
}
