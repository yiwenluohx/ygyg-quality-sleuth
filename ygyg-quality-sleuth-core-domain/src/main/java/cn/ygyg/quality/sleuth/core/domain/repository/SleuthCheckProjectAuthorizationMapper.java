package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectAuthorization;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_project_authorization
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/04/04 17:16
 */
public interface SleuthCheckProjectAuthorizationMapper extends Mapper<SleuthCheckProjectAuthorization> {


    List<SleuthCheckProjectAuthorization> selectByEntIds(@Param("list") List<Long> entIds);
}