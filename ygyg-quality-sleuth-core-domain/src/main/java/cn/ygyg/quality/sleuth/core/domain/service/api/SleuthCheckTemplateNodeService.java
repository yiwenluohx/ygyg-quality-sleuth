package cn.ygyg.quality.sleuth.core.domain.service.api;

import cn.quality.framework.mybatis.service.IBaseService;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateNode;

import java.util.List;

/**
 * sleuth_check_template_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
public interface SleuthCheckTemplateNodeService extends IBaseService<SleuthCheckTemplateNode> {

    /**
     * 根据模板id获取模板配置信息
     *
     * @param templateId
     * @return
     */
    List<SleuthCheckTemplateNode> getTemplateNodesByTemplateId(Long templateId);
}