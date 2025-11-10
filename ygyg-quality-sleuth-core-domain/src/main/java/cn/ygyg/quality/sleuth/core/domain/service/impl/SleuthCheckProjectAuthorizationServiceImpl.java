package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectAuthorization;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckProjectAuthorizationMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckProjectAuthorizationService;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_project_authorization
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/04/04 17:16
 */
@Service("sleuthCheckProjectAuthorizationService")
public class SleuthCheckProjectAuthorizationServiceImpl extends BaseService<SleuthCheckProjectAuthorization, SleuthCheckProjectAuthorizationMapper> implements SleuthCheckProjectAuthorizationService {


    @Override
    public List<SleuthCheckProjectAuthorization> selectByEntIds(List<Long> entIds) {
        if (CollectionUtils.isEmpty(entIds)) {
            return Lists.newArrayList();
        }
        return this.getMapper().selectByEntIds(entIds);
    }

    @Override
    public SleuthCheckProjectAuthorization selectAuthByEid(Long enterpriseId) {
        SleuthCheckProjectAuthorization param = new SleuthCheckProjectAuthorization();
        param.setDeleteFlag(YesOrNo._0.getCode());
        param.setEnterpriseId(enterpriseId);
        SleuthCheckProjectAuthorization authorization = this.getMapper().selectOne(param);
        return authorization;
    }
}