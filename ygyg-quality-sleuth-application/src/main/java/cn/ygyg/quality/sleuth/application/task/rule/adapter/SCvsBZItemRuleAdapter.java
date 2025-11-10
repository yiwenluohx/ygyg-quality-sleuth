package cn.ygyg.quality.sleuth.application.task.rule.adapter;

import cn.ygyg.quality.sleuth.application.task.rule.DoRuleContext;
import cn.ygyg.quality.sleuth.application.utils.QlExpressUtil;
import cn.ygyg.quality.sleuth.common.constant.QlExpressConstant;
import cn.ygyg.quality.sleuth.common.enums.ItemResultCodeEnum;
import cn.ygyg.quality.sleuth.common.enums.PlanNodeItemRuleConditionEnum;
import com.google.common.collect.Maps;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 实测值对应标准值
 *
 * @author S·D
 * @version 1.0.0
 * @date: 2022/12/4 下午4:46
 * @menu
 */
@Service
public class SCvsBZItemRuleAdapter extends AbstractBZItemRuleAdapter {


    public boolean condition(String code) {
        return PlanNodeItemRuleConditionEnum.SCvsBZ.name().equals(code);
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
        Object scValue = getScValue(doRuleContext);
        if (scValue == null || StringUtils.isEmpty(scValue.toString())) {
            return ItemResultCodeEnum.INVALID;
        }
        Map<String, Object> info = Maps.newHashMap();
        info.put(QlExpressConstant.Field.value.param, scValue);
        return ItemResultCodeEnum.parse(QlExpressUtil.hitBoolean(ql, info, ""));
    }


}
