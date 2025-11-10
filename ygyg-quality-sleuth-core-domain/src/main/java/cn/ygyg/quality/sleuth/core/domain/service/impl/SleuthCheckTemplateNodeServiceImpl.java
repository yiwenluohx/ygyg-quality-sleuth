package cn.ygyg.quality.sleuth.core.domain.service.impl;

import cn.quality.framework.mybatis.service.impl.BaseService;
import cn.ygyg.quality.sleuth.common.enums.YesOrNo;
import cn.ygyg.quality.sleuth.core.domain.entity.SleuthCheckTemplateNode;
import cn.ygyg.quality.sleuth.core.domain.repository.SleuthCheckTemplateNodeMapper;
import cn.ygyg.quality.sleuth.core.domain.service.api.SleuthCheckTemplateNodeService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * sleuth_check_template_node
 *
 * @author lz-mac
 * @version 1.0.0
 * @date 2022/11/23 09:56
 */
@Service("sleuthCheckTemplateNodeService")
public class SleuthCheckTemplateNodeServiceImpl extends BaseService<SleuthCheckTemplateNode, SleuthCheckTemplateNodeMapper> implements SleuthCheckTemplateNodeService {

    @Override
    public List<SleuthCheckTemplateNode> getTemplateNodesByTemplateId(Long templateId) {
        SleuthCheckTemplateNode node = new SleuthCheckTemplateNode();
        node.setDeleteFlag(YesOrNo._0.getCode());
        node.setTemplateId(templateId);
        return this.getMapper().selectList(node);
    }
}