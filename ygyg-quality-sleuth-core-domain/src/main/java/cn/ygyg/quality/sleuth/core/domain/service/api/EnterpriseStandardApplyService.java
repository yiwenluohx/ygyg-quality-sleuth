package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApply;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardApplyPageBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardApplyQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardApplyPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.StandardApplyQueryCmd;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * enterprise_standard_apply
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/11 10:03
 */
public interface EnterpriseStandardApplyService extends IBaseService<EnterpriseStandardApply> {


    /**
     * 标准申请分页列表搜索
     *
     * @param cmd cmd
     * @return {@link Page}<{@link EnterpriseStandardApplyPageBo}>
     */
    Page<EnterpriseStandardApplyPageBo> pageSearch(EnterpriseStandardApplyPageCmd cmd);

    /**
     * 质量标准申请列表查询
     *
     * @param cmd
     * @return
     */
    Page<StandardApplyQueryBo> queryStandardApply(StandardApplyQueryCmd cmd);

    /**
     * 查询待受理需求
     *
     * @return
     */
    Integer getToBeAcceptedNum();

    /**
     * 获取企业id列表
     *
     * @return {@link List}<{@link Long}>
     */
    List<Long> applyEnterpriseIdList();

    /**
     * 查询待反馈的需求
     *
     * @return
     */
    Integer getToBeFedBackNum();
}