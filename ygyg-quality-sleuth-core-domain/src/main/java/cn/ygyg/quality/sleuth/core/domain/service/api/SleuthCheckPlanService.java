package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;
import cn.ygyg.quality.sleuth.core.domain.model.bo.CheckPlanBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.CheckPlanCmd;
import com.github.pagehelper.Page;
import io.swagger.models.auth.In;

import java.util.List;

/**
 * sleuth_check_plan
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/29 14:43
 */
public interface SleuthCheckPlanService extends IBaseService<SleuthCheckPlan> {
    /**
     * 方案列表
     *
     * @param checkPlanCmd
     * @return
     */
    Page<CheckPlanBo> searchCheckPlanList(CheckPlanCmd checkPlanCmd);


    List<SleuthCheckPlan> selectByPlanNo(String planNo);

    SleuthCheckPlan oneByPlanId(Long planId);


    int updateGlobalLock(Long planId, Integer globalLock);

    /**
     * 根据方案code查询最新方案
     *
     * @param planUniqueCode
     * @return
     */
    SleuthCheckPlan queryByPlanUniqueCode(String planUniqueCode);

    /**
     * 查询实例可引用方案列表
     * @param checkPlanCmd
     * @return
     */
    Page<CheckPlanBo> searchProjectPlanList(CheckPlanCmd checkPlanCmd);

    /**
     * 查询最新的方案信息
     * @param planUniqueCode
     * @return
     */
    List<SleuthCheckPlan> selectLatestList(String planUniqueCode);
}
