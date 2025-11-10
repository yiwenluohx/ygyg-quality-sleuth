package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateCategoryRel;

import java.util.List;

/**
 * sleuth_check_template_category_rel
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
public interface SleuthCheckTemplateCategoryRelMapper extends Mapper<SleuthCheckTemplateCategoryRel> {

    /**
     * 根据模板id集合获取关联类目信息
     *
     * @param list
     * @return
     */
    List<SleuthCheckTemplateCategoryRel> getCategroyRelByTemplateIds(List<Long> list);
}