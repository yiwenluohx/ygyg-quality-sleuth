package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateCategoryRel;

import java.util.List;

/**
 * sleuth_check_template_category_rel
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
public interface SleuthCheckTemplateCategoryRelService extends IBaseService<SleuthCheckTemplateCategoryRel> {

    /**
     * 根据模板id集合获取关联类目信息
     *
     * @param ids
     * @return
     */
    List<SleuthCheckTemplateCategoryRel> getCategroyRelByTemplateIds(List<Long> ids);

}