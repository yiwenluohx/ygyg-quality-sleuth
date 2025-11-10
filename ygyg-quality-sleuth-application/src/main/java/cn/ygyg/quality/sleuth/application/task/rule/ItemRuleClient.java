package cn.ygyg.quality.sleuth.application.task.rule;

import cn.ygyg.quality.sleuth.application.task.rule.adapter.ItemRuleAdapter;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午9:12
 * @menu
 */
@Service
public class ItemRuleClient {

    @Autowired
    private List<ItemRuleAdapter> itemRuleAdapterList;


    /**
     * 通过质检项规适配出检测规则对象
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    public ProjectItemRuleConfig adapter(ItemRuleConfig itemRuleConfig) {
        for (ItemRuleAdapter itemRuleAdapter : itemRuleAdapterList) {
            ProjectItemRuleConfig bean = itemRuleAdapter.adapter(itemRuleConfig);
            if (bean != null) {
                return bean;
            }
        }
        return null;
    }

    /**
     * 通过质检项规适配出检测规则对象在通过标准Id过滤
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    public ProjectItemRuleConfig adapterByStandItemId(ItemRuleConfig itemRuleConfig) {
        for (ItemRuleAdapter itemRuleAdapter : itemRuleAdapterList) {
            ProjectItemRuleConfig bean = itemRuleAdapter.adapterByStandItemId(itemRuleConfig);
            if (bean != null) {
                return bean;
            }
        }
        return null;
    }


    /**
     * 执行规则
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    public ItemResultCodeEnum doRule(DoRuleContext doRuleContext) {
        for (ItemRuleAdapter itemRuleAdapter : itemRuleAdapterList) {
            ItemResultCodeEnum resultCodeEnum = itemRuleAdapter.doRule(doRuleContext);
            if (resultCodeEnum != null) {
                doRuleContext.getTraceInfo().setResultCode(resultCodeEnum);
                return resultCodeEnum;
            }
        }
        return null;
    }

}
