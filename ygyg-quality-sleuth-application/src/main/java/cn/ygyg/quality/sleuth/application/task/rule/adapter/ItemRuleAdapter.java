package cn.ygyg.quality.sleuth.application.task.rule.adapter;

import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午4:43
 * @menu
 */
public interface ItemRuleAdapter {

    Logger logger = LoggerFactory.getLogger(ItemRuleAdapter.class);

    /**
     * 通过质检项规适配出检测规则对象
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    ProjectItemRuleConfig adapter(ItemRuleConfig itemRuleConfig);

    /**
     * 通过质检项规适配出检测规则对象
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    ProjectItemRuleConfig adapterByStandItemId(ItemRuleConfig itemRuleConfig);

    /**
     * 执行规则
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    ItemResultCodeEnum doRule(DoRuleContext doRuleContext);
}
