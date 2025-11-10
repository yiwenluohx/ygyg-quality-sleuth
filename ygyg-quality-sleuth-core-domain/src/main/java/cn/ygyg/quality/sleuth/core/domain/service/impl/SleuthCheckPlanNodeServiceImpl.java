package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeTypeEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNode;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckPlanNodeMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckPlanNodeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_plan_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
@Service("sleuthCheckPlanNodeService")
public class SleuthCheckPlanNodeServiceImpl extends BaseService<SleuthCheckPlanNode, SleuthCheckPlanNodeMapper> implements SleuthCheckPlanNodeService {


    @Override
    public List<SleuthCheckPlanNode> selectByPlanId(Long planId) {
        SleuthCheckPlanNode planNode = new SleuthCheckPlanNode();
        planNode.setPlanId(planId);
        planNode.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectList(planNode);
    }

    @Override
    public List<SleuthCheckPlanNode> queryNodeByLevelAndType(Long planId, PlanNodeLevelEnum level0, PlanNodeTypeEnum realTime) {
        return this.getMapper().queryNodeByLevelAndType(planId, level0.getLevel(), realTime != null ? realTime.getType() : -99);
    }

    @Override
    public void removeByPlanId(Long planId) {
        this.getMapper().removeByPlanId(planId);
    }
}
