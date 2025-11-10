package cn.ygyg.quality.sleuth.application.service.api;

import cn.ygyg.quality.sleuth.application.model.cmd.ScTemplateCreateOrEditCmd;
import cn.ygyg.quality.sleuth.common.enums.TemplateStateEnum;
import cn.ygyg.quality.sleuth.core.domain.model.bo.IndustryTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.PlanTemplateQueryBo;
import cn.ygyg.quality.sleuth.core.domain.model.bo.TemplateDetailBo;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.IndustryTemplateQueryCmd;
import cn.ygyg.quality.sleuth.core.domain.model.cmd.PlanTemplateQueryCmd;
import com.github.pagehelper.Page;

import java.util.List;

/**
 * 模板APPservice
 *
 * @author L·Z
 * @version 1.0.0
 * @date: 2022/11/23 13:41
 * @menu 模板APPservice
 */
public interface TemplateAppService {

    /**
     * 创建或编辑
     *
     * @param cmd   cmd
     * @param state 状态
     * @return {@link Long}
     */
    Long createOrEdit(ScTemplateCreateOrEditCmd cmd, TemplateStateEnum state);

    /**
     * 行业质控模板列表查询
     *
     * @param cmd
     * @return
     */
    Page<IndustryTemplateQueryBo> queryTempWithPage(IndustryTemplateQueryCmd cmd);

    /**
     * 质控模板详情
     *
     * @param templateId
     * @return
     */
    TemplateDetailBo getTemplateDetail(Long templateId);

    /**
     * 删除质控模版
     *
     * @param templateId
     */
    void delete(Long templateId);

    /**
     * 质检方案创建时查询的模板列表
     *
     * @param cmd
     * @param limit
     * @return
     */
    List<PlanTemplateQueryBo> queryTemplateNoPage(PlanTemplateQueryCmd cmd, Integer limit);
}
