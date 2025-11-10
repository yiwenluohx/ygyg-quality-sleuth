package cn.ygyg.quality.sleuth.application.task.rule.adapter;

import cn.quality.framework.beanmapper.utils.BeanMapperUtils;
import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.utils.QlExpressUtil;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.OperatorEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeItemRuleConditionEnum;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ItemRuleConfig;
import cn.ygyg.quality.sleuth.core.domain.model.plannodesetting.ProjectItemRuleConfig;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午7:32
 * @menu
 */
@Service
public class SCvsJHItemRuleAdapter extends AbstractItemRuleAdapter {


    public boolean condition(String code) {
        return PlanNodeItemRuleConditionEnum.SCvsJH.name().equals(code);
    }

    /**
     * 具体执行方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    public ProjectItemRuleConfig build(ItemRuleConfig itemRuleConfig, boolean isStandItemId) {
        ProjectItemRuleConfig config = BeanMapperUtils.copyProperties(itemRuleConfig, ProjectItemRuleConfig.class);
        String ql = "";
        if (OperatorEnum.所有值都在都在计划范围内.name().equals(itemRuleConfig.getOperator())) {
            ql = String.format(QlExpressConstant.Method.setAllIn.name() + "(%s,%s)", QlExpressConstant.Field.scValue.field, QlExpressConstant.Field.jhValue.field);
        } else {
            ql = String.format(QlExpressConstant.Method.setIn.name() + "(%s,%s)", QlExpressConstant.Field.scValue.field, QlExpressConstant.Field.jhValue.field);
        }
        config.setQlExpress(ql);
        return config;
    }

    /**
     * 具体执行方法
     *
     * @author songdic
     * @version 1.0.0
     * @date
     */
    @Override
    ItemResultCodeEnum doCheckRule(DoRuleContext doRuleContext) {
        String ql = getQl(doRuleContext);
        String planValues = getPlanValues(doRuleContext);
        Object scValue = getScValue(doRuleContext);

        if (StringUtils.isEmpty(planValues) || scValue == null || StringUtils.isEmpty(scValue.toString())) {
            return ItemResultCodeEnum.INVALID;
        }

        Map<String, Object> info = Maps.newHashMap();
        info.put(QlExpressConstant.Field.scValue.param, scValue);
        info.put(QlExpressConstant.Field.jhValue.param, planValues);
        return ItemResultCodeEnum.parse(QlExpressUtil.hitBoolean(ql, info, ""));
    }


}
