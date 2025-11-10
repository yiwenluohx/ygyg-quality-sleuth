package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlanNode;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_plan_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
public interface SleuthCheckPlanNodeMapper extends Mapper<SleuthCheckPlanNode> {

    /**
     * 根据方案id查询含有实测值的场景
     *
     * @param planId
     * @param level
     * @param nodeType
     * @return
     */
    List<SleuthCheckPlanNode> queryNodeByLevelAndType(@Param("planId") Long planId, @Param("level") int level, @Param("nodeType") int nodeType);

    void removeByPlanId(@Param("planId")  Long planId);
}