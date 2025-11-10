package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckProjectAuthorization;

import java.util.List;

/**
 * sleuth_check_project_authorization
 *
 * @author suqingbo
 * @version 1.0.0
 * @date 2023/04/04 17:16
 */
public interface SleuthCheckProjectAuthorizationService extends IBaseService<SleuthCheckProjectAuthorization> {

    List<SleuthCheckProjectAuthorization> selectByEntIds(List<Long> entIds);

    SleuthCheckProjectAuthorization selectAuthByEid(Long enterpriseId);
}