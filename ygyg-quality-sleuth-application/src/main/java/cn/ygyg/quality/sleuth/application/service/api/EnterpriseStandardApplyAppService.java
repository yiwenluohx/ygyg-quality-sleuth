package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.framework.mybatis.vo.PagedResultVo;
import cn.ygyg.quality.sleuth.application.model.EnterpriseInfoModel;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseStandardApplyAppPageBo;
import cn.ygyg.quality.sleuth.application.model.bo.EnterpriseStandardApplyDetailBo;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseStandardApplyFeedbackCmd;
import cn.ygyg.quality.sleuth.application.model.cmd.EnterpriseStandardApplySubmitCmd;
import cn.ygyg.quality.sleuth.core.domain.model.bo.ApplyStandardListBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardApplyQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardApplyPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.StandardApplyQueryCmd;
import com.github.pagehelper.Page;
import javafx.util.Pair;

import java.util.List;

/**
 * 企业标准申请App Service
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/11 10:25
 * @menu 企业标准申请App Service
 */
public interface EnterpriseStandardApplyAppService {


    /**
     * 企业标准分页列表查询
     *
     * @param cmd cmd
     * @return {@link Page}<{@link EnterpriseStandardApplyAppPageBo}>
     */
    PagedResultVo<EnterpriseStandardApplyAppPageBo> pageSearch(EnterpriseStandardApplyPageCmd cmd);

    /**
     * 企业标准申请提交
     *
     * @param cmd cmd
     */
    void applySubmit(EnterpriseStandardApplySubmitCmd cmd);

    /**
     * 获取申请信息
     *
     * @param applyId 申请ID
     * @param eid     企业ID
     * @return {@link EnterpriseStandardApplyDetailBo}
     */
    EnterpriseStandardApplyDetailBo applyDetail(Long applyId, Long eid);

    /**
     * 批量受理
     *
     * @param esaIds 企业标准申请ID集合
     */
    void batchAccept(List<Long> esaIds);

    /**
     * 申请单据反馈
     *
     * @param cmd cmd
     */
    void feedback(EnterpriseStandardApplyFeedbackCmd cmd);

    /**
     * 质量标准申请列表查询
     *
     * @param cmd
     * @return
     */
    PagedResultVo<StandardApplyQueryBo> queryStandardApply(StandardApplyQueryCmd cmd);
    /**
     * 申请企业名单
     *
     * @return {@link List}<{@link EnterpriseInfoModel}>
     */
    List<EnterpriseInfoModel> applyEnterpriseList();

    /**
     * 获取提交和受理状态数量
     * left -> 提交数量
     * right -> 受理数量
     *
     * @return {@link Pair}<{@link Long},{@link Long}>
     */
    Pair<Integer, Integer> findSubmitAndAcceptStateCount();

    /**
     * 获取反馈页面标准名称列表
     * @param eid
     * @param categoryUniqueCode
     * @return
     */
    List<ApplyStandardListBo> selectApplyStandards(Long eid, String categoryUniqueCode);
}
