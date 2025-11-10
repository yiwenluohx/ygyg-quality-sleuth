package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.StandardApplyStateEnum;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.EnterpriseStandardApply;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthEnterpriseStandard;
import cn.ygyg.quality.sleuth.core.domain.model.bo.EnterpriseStandardQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.StandardPoolQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.EnterpriseStandardQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.UsedEnterpriseCmd;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthEnterpriseStandardMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthEnterpriseStandardService;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.springframework.stereotype.Service;

/**
 * sleuth_enterprise_standard
 *
 * @author songdi
 * @version 1.0.0
 * @date 2022/11/11 10:05
 */
@Service("sleuthEnterpriseStandardService")
public class SleuthEnterpriseStandardServiceImpl extends BaseService<SleuthEnterpriseStandard, SleuthEnterpriseStandardMapper> implements SleuthEnterpriseStandardService {

    @Override
    public Page<EnterpriseStandardQueryBo> queryMyStandard(EnterpriseStandardQueryCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryMyStandard(cmd);
    }

    @Override
    public Page<StandardPoolQueryBo> queryStandardPool(EnterpriseStandardQueryCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryStandardPool(cmd);
    }

    @Override
    public Page<SleuthEnterpriseStandard> queryUsedEnterprise(UsedEnterpriseCmd cmd) {
        PageHelper.startPage(cmd.getPageNum(), cmd.getPageSize());
        return this.getMapper().queryUsedEnterprise(cmd);
    }

    @Override
    public SleuthEnterpriseStandard selectOne(Long enterpriseStandardId, Long eid) {
        SleuthEnterpriseStandard param = new SleuthEnterpriseStandard();
        param.setEnterpriseStandardId(enterpriseStandardId);
        param.setEnterpriseId(eid);
        param.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectOne(param);
    }

    @Override
    public Integer selectUsedEnterpriseNum(String platformStandardUniqueCode) {
        return this.getMapper().selectUsedEnterpriseNum(platformStandardUniqueCode);
    }

    @Override
    public SleuthEnterpriseStandard selectOneByCodeAndEid(String platformStandardUniqueCode, Long eid) {
        SleuthEnterpriseStandard param = new SleuthEnterpriseStandard();
        param.setPlatformStandardUniqueCode(platformStandardUniqueCode);
        param.setEnterpriseId(eid);
        param.setDeleteFlag(YesOrNo._0.getCode());
        return this.getMapper().selectOne(param);
    }
}