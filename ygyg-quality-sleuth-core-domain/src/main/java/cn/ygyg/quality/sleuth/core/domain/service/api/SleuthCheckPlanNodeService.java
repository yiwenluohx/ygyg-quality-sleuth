package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeLevelEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeTypeEnum;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNode;

import java.util.List;

/**
 * sleuth_check_plan_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
public interface SleuthCheckPlanNodeService extends IBaseService<SleuthCheckPlanNode> {

    /**
     * 查询方案下的节点
     *
     * @param planId
     * @return
     */
    List<SleuthCheckPlanNode> selectByPlanId(Long planId);

    /**
     * 根据方案id查询实测场景
     *
     * @param planId
     * @param level0
     * @param realTime
     * @return
     */
    List<SleuthCheckPlanNode> queryNodeByLevelAndType(Long planId, PlanNodeLevelEnum level0, PlanNodeTypeEnum realTime);

    /**
     * 移除草稿相关的配置规则
     * @param planId
     */
    void removeByPlanId(Long planId);
}
