package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectIotNode;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckProjectIotNodeMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectIotNodeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_project_iot_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
@Service("sleuthCheckProjectIotNodeService")
public class SleuthCheckProjectIotNodeServiceImpl extends BaseService<SleuthCheckProjectIotNode, SleuthCheckProjectIotNodeMapper> implements SleuthCheckProjectIotNodeService {

    @Override
    public List<SleuthCheckProjectIotNode> queryIotNodeByProjectId(Long projectId) {
        SleuthCheckProjectIotNode param = new SleuthCheckProjectIotNode();
        param.setProjectId(projectId);
        param.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(param);
    }

    @Override
    public void deleteByProjectId(Long projectId){
        if(projectId==null||projectId<=0){
            return;
        }
        this.getMapper().deleteByProjectId(projectId);
    }

}
