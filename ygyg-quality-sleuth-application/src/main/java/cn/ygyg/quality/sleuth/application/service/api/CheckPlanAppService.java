package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.bo.*;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanEditSaveOrCommitCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanSaveOrCommitCmd;
import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.cmd.CheckPlanSearchCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.StandardChangeHintCmd;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckPlan;

import java.util.List;

/**
 * 质检方案APP Service
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/29 15:24
 * @menu 质检方案APP Service
 */
public interface CheckPlanAppService {


    /**
     * 方案保存或提交
     *
     * @param cmd      cmd
     * @param isCommit 是否是提交
     * @return long
     */
    SleuthCheckPlan saveOrCommit(CheckPlanSaveOrCommitCmd cmd, boolean isCommit);


    /**
     * 方案编辑保存或提交
     *
     * @param cmd      入参
     * @param isCommit 是否是提交
     * @return long
     */
    SleuthCheckPlan editSaveOrCommit(CheckPlanEditSaveOrCommitCmd cmd, boolean isCommit);

    /**
     * 检查编辑
     *
     * @param planUniqueCode 计划独特代码
     * @return {@link PlanCheckEditBo}
     */
    PlanCheckEditBo checkEdit(String planUniqueCode);

    /**
     * 方案列表
     *
     * @param checkPlanSearchCmd
     * @return
     */
    PagedResultVo<CheckPlanSearchBo> searchCheckPlanList(CheckPlanSearchCmd checkPlanSearchCmd);

    /**
     * 查询标准下指标项列表
     *
     * @param standardUniqueCode
     * @return
     */
    List<StandardItemGroupBo> queryStandardItemList(String standardUniqueCode);

    /**
     * 删除方案(待发布 状态)
     * @param planId
     */
    void deletePlan(Long planId);

    /**
     * 方案中标准变更弹窗
     * @param standardChangeHintCmd
     * @return
     */

    List<StandardChangeHintBo> standardChangeHint(StandardChangeHintCmd standardChangeHintCmd);

    /**
     *将记录改为已阅
     * @param s
     * @return
     */
    Boolean updateLogReadFlag(String s);
}
