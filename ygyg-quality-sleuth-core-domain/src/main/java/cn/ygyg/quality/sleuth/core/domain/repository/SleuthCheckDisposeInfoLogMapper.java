package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckDisposeInfoLog;
import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckDisposeInfoExtBo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * sleuth_check_dispose_info_log
 *
 * @author 86136
 * @version 1.0.0
 * @date 2023/06/07 14:01
 */
public interface SleuthCheckDisposeInfoLogMapper extends Mapper<SleuthCheckDisposeInfoLog> {
    /**
     * 查询更新的条数
     * @param infoIds
     * @return
     */
    List<CheckDisposeInfoExtBo> queryUpdateCount(@Param("infoIds") List<Long> infoIds);
}