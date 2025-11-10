package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckPlanCmd;
import com.github.pagehelper.Page;
import org.apache.ibatis.annotations.Param;

/**
 * sleuth_check_plan
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
public interface SleuthCheckPlanMapper extends Mapper<SleuthCheckPlan> {
    /**
     * 方案列表
     *
     * @param checkPlanCmd
     * @return
     */
    Page<CheckPlanBo> searchCheckPlanList(CheckPlanCmd checkPlanCmd);

    int updateGlobalLock(@Param("planId") Long planId, @Param("globalLock") Integer globalLock);

    Page<CheckPlanBo> searchProjectPlanList(CheckPlanCmd checkPlanCmd);
}