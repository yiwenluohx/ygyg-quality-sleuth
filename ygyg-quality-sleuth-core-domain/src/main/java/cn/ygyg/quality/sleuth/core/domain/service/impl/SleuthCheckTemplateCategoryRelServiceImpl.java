package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateCategoryRel;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckTemplateCategoryRelMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckTemplateCategoryRelService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_template_category_rel
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
@Service("sleuthCheckTemplateCategoryRelService")
public class SleuthCheckTemplateCategoryRelServiceImpl extends BaseService<SleuthCheckTemplateCategoryRel, SleuthCheckTemplateCategoryRelMapper> implements SleuthCheckTemplateCategoryRelService {

    @Override
    public List<SleuthCheckTemplateCategoryRel> getCategroyRelByTemplateIds(List<Long> ids) {
        return this.getMapper().getCategroyRelByTemplateIds(ids);
    }
}