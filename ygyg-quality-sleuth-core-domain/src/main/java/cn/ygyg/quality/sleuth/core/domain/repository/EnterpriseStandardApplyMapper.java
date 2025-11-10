package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApply;
import cn.quality.framework.mybatis.mapper.Mapper;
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
public interface EnterpriseStandardApplyMapper extends Mapper<EnterpriseStandardApply> {


    /**
     * 企业申请标准分页列表信息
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
     * 获取申请过的企业ID
     *
     * @return {@link List}<{@link Long}>
     */
    List<Long> applyEidList();
}