package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.ygyg.quality.sleuth.common.enums.StandardApplyStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApply;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardApplyPageBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardApplyQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardApplyPageCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.StandardApplyQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.EnterpriseStandardApplyMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.EnterpriseStandardApplyService;
import cn.quality.framework.mybatis.service.impl.BaseService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * enterprise_standard_apply
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/11 10:03
 */
@Service("enterpriseStandardApplyService")
public class EnterpriseStandardApplyServiceImpl extends BaseService<EnterpriseStandardApply, EnterpriseStandardApplyMapper> implements EnterpriseStandardApplyService {

    @Override
    public Page<EnterpriseStandardApplyPageBo> pageSearch(EnterpriseStandardApplyPageCmd cmd) {
        if (cmd.getEndDate() != null) {
            cmd.setEndDate(cmd.getEndDate().plusDays(1L));
        }
        return PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize()).doSelectPage(() -> getMapper().pageSearch(cmd));
    }

    @Override
    public Page<StandardApplyQueryBo> queryStandardApply(StandardApplyQueryCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryStandardApply(cmd);
    }

    @Override
    public Integer getToBeAcceptedNum() {
        EnterpriseStandardApply standardApply = new EnterpriseStandardApply();
        standardApply.setApplyState(StandardApplyStateEnum.SUBMIT.getState());
        standardApply.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().count(standardApply);
    }

    @Override
    public Integer getToBeFedBackNum() {
        EnterpriseStandardApply standardApply = new EnterpriseStandardApply();
        standardApply.setApplyState(StandardApplyStateEnum.FEEDBACK.getState());
        standardApply.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().count(standardApply);
    }

    @Override
    public List<Long> applyEnterpriseIdList() {
        return this.getMapper().applyEidList();
    }
}