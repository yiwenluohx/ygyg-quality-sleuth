package cn.ygyg.quality.sleuth.core.domain.repository;

import cn.quality.framework.mybatis.mapper.Mapper;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplate;
import cn.ygyg.quality.sleuth.core.domain.model.bo.IndustryTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndustryTemplateQueryCmd;
import com.github.pagehelper.Page;

/**
 * sleuth_check_template
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
public interface SleuthCheckTemplateMapper extends Mapper<SleuthCheckTemplate> {

    /**
     * 行业质控模板列表查询
     *
     * @param cmd
     * @return
     */
    Page<IndustryTemplateQueryBo> queryTempWithPage(IndustryTemplateQueryCmd cmd);
}