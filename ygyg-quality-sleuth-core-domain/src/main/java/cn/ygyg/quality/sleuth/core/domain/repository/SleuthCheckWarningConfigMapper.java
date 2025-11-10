package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckWarningConfig;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

/**
 * sleuth_check_warning_config
 *
 * @author admin
 * @version 1.0.0
 * @date 2022/11/30 10:02
 */
public interface SleuthCheckWarningConfigMapper extends Mapper<SleuthCheckWarningConfig> {
    Page<SleuthCheckWarningConfig> selectAllOrderByLevel(@Param("planUniqueCode") String planUniqueCode);


    Integer updateByPlanNo(@Param("planUniqueCode") String planUniqueCode);
}
