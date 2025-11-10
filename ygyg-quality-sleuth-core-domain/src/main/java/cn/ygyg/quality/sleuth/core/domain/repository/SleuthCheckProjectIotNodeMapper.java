package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectIotNode;
import org.apache.ibatis.annotations.Param;

/**
 * sleuth_check_project_iot_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/12/03 17:42
 */
public interface SleuthCheckProjectIotNodeMapper extends Mapper<SleuthCheckProjectIotNode> {


    void deleteByProjectId(@Param("projectId") Long projectId);
}